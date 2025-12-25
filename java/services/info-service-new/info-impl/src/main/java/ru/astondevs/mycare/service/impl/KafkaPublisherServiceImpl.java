package ru.astondevs.mycare.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.function.Function;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.KafkaException;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.service.KafkaPublisherService;


/**
 * Реализация сервиса публикации событий в Kafka с поддержкой ретраев.
 * <p>
 * Использует {@link RetryTemplate} для повторных попыток отправки сообщений в Kafka в случае
 * временных ошибок. Событие сериализуется из JSON в DTO, преобразуется в KafkaMessageDto и
 * отправляется синхронно через {@link KafkaSender}.
 * </p>
 *
 * <p>
 * Поддерживает универсальную обработку событий через параметризированный
 * {@code Function<T, KafkaMessageDto>}, что позволяет использовать один метод для разных типов
 * событий.
 * </p>
 *
 * @author Ruslan Radevich
 */

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaPublisherServiceImpl implements KafkaPublisherService {

    private final KafkaSender kafkaSender;
    private final ObjectMapper objectMapper;
    private final RetryTemplate kafkaRetryTemplate;

    /**
     * Публикует событие из Outbox-таблицы в Kafka.
     * <p>
     * Метод выполняет следующие шаги:
     * <ol>
     *     <li>Десериализует JSON-полезную нагрузку события в DTO указанного класса.</li>
     *     <li>Преобразует DTO в {@link KafkaMessageDto} с помощью переданной функции.</li>
     *     <li>Отправляет сообщение в Kafka в указанный топик синхронно.</li>
     *     <li>В случае ошибки (KafkaException или JsonProcessingException) выполняет
     *     повторные попытки согласно {@link RetryTemplate}.</li>
     * </ol>
     * </p>
     *
     * @param event          Событие из Outbox-таблицы, содержащее JSON-полезную нагрузку
     * @param dtoClass       Класс DTO, в который нужно десериализовать payload
     * @param messageCreator Функция, преобразующая DTO в KafkaMessageDto
     * @param topic          Название Kafka-топика, в который нужно отправить сообщение
     * @param <T>            Тип DTO, соответствующий payload события
     * @throws JsonProcessingException если десериализация payload завершилась ошибкой
     * @throws KafkaException          если отправка сообщения в Kafka завершилась ошибкой
     */

    @Override
    public <T> void publishEvent(
        OutboxEvent event,
        Class<T> dtoClass,
        Function<T, KafkaMessageDto> messageCreator,
        String topic
    ) throws JsonProcessingException {
        kafkaRetryTemplate.execute(context -> {
            try {
                T dto = objectMapper.readValue(event.getEventPayload(), dtoClass);
                KafkaMessageDto kafkaMessage = messageCreator.apply(dto);
                kafkaSender.sendSync(topic, kafkaMessage);
                log.info("Kafka-сообщение отправлено в топик {} для события ID {}", topic,
                    event.getId());
            } catch (KafkaException | JsonProcessingException e) {
                log.warn("Ошибка при попытке отправки Kafka-сообщения. Попытка #{}: {}",
                    context.getRetryCount() + 1, e.getMessage());
                throw e;
            }
            return null;
        });
    }

}

