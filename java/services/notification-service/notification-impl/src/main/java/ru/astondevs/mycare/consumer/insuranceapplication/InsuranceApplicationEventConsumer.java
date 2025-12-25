package ru.astondevs.mycare.consumer.insuranceapplication;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.event.insuranceapplication.InsuranceApplicationCreatedEvent;
import ru.astondevs.mycare.event.insuranceapplication.InsuranceApplicationStatusChangedEvent;
import ru.astondevs.mycare.mapper.InsuranceApplicationEventMapper;
import ru.astondevs.mycare.model.entity.NotificationTask;
import ru.astondevs.mycare.repository.NotificationTaskRepository;
import java.sql.SQLException;
import java.time.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Kafka-консьюмер для обработки событий жизненного цикла заявления на страхование.
 * <p>
 * Реализует паттерн <b>Single Topic Consumer</b>: слушает единый топик
 * (`insurance-application-events`) и выполняет динамическую диспетчеризацию
 * на основе поля `eventType` в JSON-пейлоаде.
 * </p>
 * <p>
 * <b>Архитектурные гарантии:</b>
 * <ul>
 * <li><b>Batch Processing:</b> Обработка происходит пакетами для снижения Network I/O.</li>
 * <li><b>Isolation:</b> Ошибка десериализации одного сообщения ("Poison Pill") не блокирует весь батч.</li>
 * <li><b>Idempotency:</b> Защита от дублей реализована через Unique Constraint БД (Last Resort Defense).</li>
 * <li><b>Ordering:</b> Порядок обработки (Created -> StatusChanged)
 * гарантируется партиционированием Kafka по `aggregateId`.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class InsuranceApplicationEventConsumer {

    /**
     * SQL State код PostgreSQL для ошибки нарушения уникальности (Unique Constraint Violation).
     */
    private static final String POSTGRES_UNIQUE_VIOLATION_CODE = "23505";

    /**
     * Имя поля в JSON, содержащее дискриминатор типа события.
     * Должно соответствовать настройкам `@JsonTypeInfo` в DTO событий.
     */
    private static final String FIELD_EVENT_TYPE = "eventType";

    /**
     * Репозиторий для сохранения новой {@link NotificationTask}.
     */
    private final NotificationTaskRepository taskRepository;

    /**
     * Маппер для преобразования DTO события в сущность {@link NotificationTask}.
     */
    private final InsuranceApplicationEventMapper mapper;

    /**
     * Сериализатор/Десериализатор JSON.
     */
    private final ObjectMapper objectMapper;

    /**
     * Бин системных часов (UTC).
     */
    private final Clock clock;

    /**
     * Реестр маршрутизации событий.
     * <p>
     * Ключ: Значение поля `eventType` из входящего JSON (String).<br>
     * Значение: Целевой Java-класс для десериализации (Class).
     * </p>
     */
    private final Map<String, Class<?>> eventTypeRegistry = new HashMap<>();

    /**
     * Максимальное количество символов пейлоада, попадающее в логи.
     * <p>
     * Необходим для защиты системы логирования от переполнения (Log Flooding)
     * в случае обработки аномально больших сообщений.
     * Обрезает строку до безопасного размера, сохраняя контекст для диагностики (начало JSON).
     */
    private static final int MAX_LOG_PAYLOAD_LENGTH = 200;

    /**
     * Инициализирует реестр поддерживаемых типов событий.
     * <p>
     * <b>Важно:</b> Ключи map должны строго соответствовать значениям `name`
     * в аннотациях `@JsonSubTypes` на стороне Producer'а.
     * </p>
     */
    @PostConstruct
    public void initializeEventRegistry() {
        eventTypeRegistry.put(
            InsuranceApplicationCreatedEvent.class.getSimpleName(),
            InsuranceApplicationCreatedEvent.class
        );
        eventTypeRegistry.put(
            InsuranceApplicationStatusChangedEvent.class.getSimpleName(),
            InsuranceApplicationStatusChangedEvent.class
        );
    }

    /**
     * Основной метод-слушатель Kafka. Принимает пакет сообщений.
     * <p>
     * Итерируется по списку сообщений и делегирует обработку каждого из них
     * в метод {@link #processSingleMessage}, обеспечивая изоляцию ошибок.
     * </p>
     *
     * @param messages Список сообщений Kafka (Payload + Headers), сформированный `BatchMessagingMessageConverter`.
     */
    @KafkaListener(
        topics = "${app.kafka.topics.insurance-application-events}",
        groupId = "${starter.kafka.consumer.group-id}",
        containerFactory = "stringKafkaListenerContainerFactory"
    )
    public void handleInsuranceApplicationEvents(List<Message<String>> messages) {

        for (Message<String> message : messages) {
            processSingleMessage(message);
        }
    }

    /**
     * Обрабатывает одиночное сообщение: определяет тип, десериализует и сохраняет задачу.
     * <p>
     * Метод защищен от исключений: сбои маппинга или парсинга логируются,
     * но не прерывают выполнение метода (чтобы не заблокировать весь батч).
     * </p>
     *
     * @param message Kafka сообщение с JSON-пейлоадом (String).
     */
    private void processSingleMessage(Message<String> message) {

        String payload = message.getPayload();
        MessageHeaders headers = message.getHeaders();

        try {
            JsonNode rootNode = objectMapper.readTree(payload);

            if (!rootNode.has(FIELD_EVENT_TYPE)) {
                log.warn("Event skipped: missing 'eventType' field in payload",
                    keyValue("payload_preview", limitString(payload))
                );
                return;
            }

            String eventType = rootNode.get(FIELD_EVENT_TYPE).asText();
            Class<?> eventClass = eventTypeRegistry.get(eventType);

            if (eventClass == null) {
                log.warn("Event skipped: unsupported event type",
                    keyValue("eventType", eventType)
                );
                return;
            }

            NotificationTask notificationTask = null;

            if (eventClass == InsuranceApplicationCreatedEvent.class) {

                InsuranceApplicationCreatedEvent event =
                    objectMapper.treeToValue(
                        rootNode,
                        InsuranceApplicationCreatedEvent.class
                    );
                notificationTask = mapper.toTask(event, payload, headers, clock);

            } else if (eventClass == InsuranceApplicationStatusChangedEvent.class) {
                InsuranceApplicationStatusChangedEvent event =
                    objectMapper.treeToValue(
                        rootNode,
                        InsuranceApplicationStatusChangedEvent.class
                    );
                notificationTask = mapper.toTask(event, payload, headers, clock);
            }

            if (notificationTask != null) {
                saveAndLogNotificationTask(notificationTask);
            }

        } catch (JsonProcessingException e) {
            log.error("Skipping invalid JSON in batch",
                keyValue("payload_preview", limitString(payload)),
                e
            );
        } catch (Exception e) {
            log.error("Unexpected error processing event",
                keyValue("error", e.getMessage()),
                e
            );
        }
    }

    /**
     * Сохраняет задачу уведомления в БД, обеспечивая идемпотентность.
     * <p>
     * Использует {@code saveAndFlush} для форсирования SQL INSERT и перехвата
     * {@link DataIntegrityViolationException} в случае дублирования ключа.
     * Это необходимо для корректной работы в кластерной среде (Race Conditions).
     * </p>
     *
     * @param notificationTask Сущность задачи для сохранения.
     */
    private void saveAndLogNotificationTask(NotificationTask notificationTask) {
        try {
            taskRepository.saveAndFlush(notificationTask);
        } catch (DataIntegrityViolationException e) {
            if (isUniqueConstraintViolation(e)) {
                log.warn("Idempotent skip: duplicate event detected during save",
                    keyValue("eventId", notificationTask.getOriginalEventId()),
                    keyValue("eventType", notificationTask.getEventType())
                );
            } else {
                throw e;
            }
        }
    }

    /**
     * Проверяет, вызвано ли исключение нарушением уникального ключа (Postgres Code 23505).
     * <p>
     * Анализирует цепочку причин (Root Cause) для поддержки как JDBC, так и Hibernate исключений.
     * </p>
     *
     * @param e Исключение нарушения целостности данных.
     * @return {@code true}, если ошибка вызвана дубликатом.
     */
    private boolean isUniqueConstraintViolation(DataIntegrityViolationException e) {
        Throwable rootCause = e.getRootCause();

        if (rootCause instanceof ConstraintViolationException hibernateEx) {
            return POSTGRES_UNIQUE_VIOLATION_CODE.equals(hibernateEx.getSQLState());
        }
        if (rootCause instanceof SQLException sqlEx) {
            return POSTGRES_UNIQUE_VIOLATION_CODE.equals(sqlEx.getSQLState());
        }
        return false;
    }

    /**
     * Утилитарный метод для безопасного усечения строк при логировании.
     *
     * @param inputString     Входная строка.
     * @return Усеченная строка или "null".
     */
    private String limitString(String inputString) {

        if (inputString == null) {
            return "null";
        }

        return inputString.length() > MAX_LOG_PAYLOAD_LENGTH ?
            inputString.substring(0, MAX_LOG_PAYLOAD_LENGTH) + "..." :
            inputString;
    }
}
