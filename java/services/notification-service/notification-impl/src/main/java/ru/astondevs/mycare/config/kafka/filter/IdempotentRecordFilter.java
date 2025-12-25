package ru.astondevs.mycare.config.kafka.filter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.listener.adapter.RecordFilterStrategy;
import ru.astondevs.mycare.repository.NotificationTaskRepository;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Фильтр идемпотентности для входящих событий Kafka.
 *
 * <p>Назначение этого фильтра — предотвратить повторную обработку
 * одного и того же события. Он работает на входе (до вызова
 * {@code @KafkaListener}) и "подглядывает" в payload сообщения,
 * извлекая {@code eventId}.
 *
 * <p><b>Логика работы:</b>
 * <ol>
 * <li>Извлекает {@code eventId} из JSON-payload.</li>
 * <li>Проверяет наличие этого {@code eventId} в
 * {@link NotificationTaskRepository}.</li>
 * <li>Если {@code eventId} уже существует, фильтр возвращает
 * {@code true} (сообщение отбрасывается).</li>
 * <li>Если {@code eventId} не найден, фильтр возвращает
 * {@code false} (сообщение допускается к обработке).</li>
 * </ol>
 *
 * <p><b>Контракт {@link RecordFilterStrategy}:</b>
 * <ul>
 * <li>{@code return true;} — "ФИЛЬТРОВАТЬ". Сообщение будет
 * <b>ОТБРОШЕНО</b> и не попадет в листенер.
 * В связке с {@code setAckDiscarded(true)} (см. {@link ru.astondevs.mycare.config.kafka.KafkaConsumerConfiguration})
 * offset этого сообщения будет немедленно подтвержден.</li>
 * <li>{@code return false;} — "НЕ ФИЛЬТРОВАТЬ". Сообщение будет
 * <b>ОБРАБОТАНО</b> листером.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@RequiredArgsConstructor
public class IdempotentRecordFilter implements RecordFilterStrategy<Object, Object> {

    /**
     * Репозиторий для проверки существования eventId.
     * Используется для определения дубликатов.
     */
    private final NotificationTaskRepository taskRepository;

    /**
     * JSON-маппер для парсинга "сырого" payload сообщения.
     */
    private final ObjectMapper objectMapper;

    /**
     * Применяет логику фильтрации к входящей записи Kafka.
     *
     * @param consumerRecord Входящая запись из Kafka.
     * @return {@code true}, если сообщение следует <b>отбросить</b>
     * (т.е. оно невалидно или является дубликатом),
     * {@code false}, если сообщение следует <b>обработать</b>.
     */
    @Override
    public boolean filter(ConsumerRecord<Object, Object> consumerRecord) {

        if (!(consumerRecord.value() instanceof String payload)) {
            String payloadType = consumerRecord.value() != null ?
                consumerRecord.value().getClass().getName() : "null";

            log.warn("Неожиданный тип payload. Отбрасываем.",
                keyValue("payloadType", payloadType),
                keyValue("topic", consumerRecord.topic()),
                keyValue("partition", consumerRecord.partition()),
                keyValue("offset", consumerRecord.offset())
            );
            return true;
        }

        try {
            JsonNode rootNode = objectMapper.readTree(payload);
            JsonNode eventIdNode = rootNode.get("eventId");

            if (eventIdNode == null || !eventIdNode.isTextual()) {
                log.warn("Не удалось извлечь 'eventId' из JSON. Отбрасываем.",
                    keyValue("reason", "Не можем гарантировать идемпотентность"),
                    keyValue("payloadPreview", payload.substring(0, Math.min(payload.length(), 100))),
                    keyValue("topic", consumerRecord.topic()),
                    keyValue("partition", consumerRecord.partition()),
                    keyValue("offset", consumerRecord.offset())
                );
                return true;
            }

            UUID eventId;
            String eventIdText = eventIdNode.asText();
            try {
                eventId = UUID.fromString(eventIdText);
            } catch (IllegalArgumentException e) {
                log.warn("Невалидный формат eventId. Отбрасываем.",
                    keyValue("eventIdText", eventIdText),
                    keyValue("topic", consumerRecord.topic()),
                    keyValue("partition", consumerRecord.partition()),
                    keyValue("offset", consumerRecord.offset()),
                    keyValue("error", e.getMessage())
                );
                return true;
            }

            if (taskRepository.existsByOriginalEventId(eventId)) {
                log.warn("Дублирующее событие. Отбрасываем.",
                    keyValue("eventId", eventId),
                    keyValue("topic", consumerRecord.topic()),
                    keyValue("partition", consumerRecord.partition()),
                    keyValue("offset", consumerRecord.offset())
                );
                return true;
            }

            return false;

        } catch (JsonProcessingException e) {
            log.warn("Ошибка парсинга JSON payload. Отбрасываем.",
                keyValue("payloadPreview", payload.substring(0, Math.min(payload.length(), 100))),
                keyValue("topic", consumerRecord.topic()),
                keyValue("partition", consumerRecord.partition()),
                keyValue("offset", consumerRecord.offset()),
                keyValue("error", e.getMessage()),
                e
            );
            return true;
        }
    }
}
