package ru.astondevs.mycare.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.function.Function;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.model.entity.OutboxEvent;


/**
 * Сервис для публикации событий из Outbox-таблицы в Kafka.
 * <p>
 * Предоставляет универсальный метод {@code publishEvent}, позволяющий обрабатывать события
 * различных типов, десериализовать их payload, формировать Kafka-сообщения и отправлять их в
 * указанный топик.
 * </p>
 *
 * <p>
 * Реализация должна обеспечивать:
 * <ul>
 *     <li>Десериализацию JSON-полезной нагрузки события в DTO</li>
 *     <li>Преобразование DTO в {@link KafkaMessageDto}</li>
 *     <li>Синхронную отправку сообщения в Kafka</li>
 *     <li>Обработку ошибок сериализации и доставки</li>
 * </ul>
 * </p>
 *
 * <p>
 * Используется в рамках Outbox-паттерна для обеспечения надежной доставки событий
 * в распределённые системы.
 * </p>
 *
 * @author Ruslan Radevich
 */

public interface KafkaPublisherService {


    /**
     * Публикует событие в Kafka, преобразуя его payload в DTO и далее в {@link KafkaMessageDto}.
     *
     * @param event          Событие из Outbox-таблицы, содержащее JSON-полезную нагрузку
     * @param dtoClass       Класс DTO, в который нужно десериализовать payload
     * @param messageCreator Функция, преобразующая DTO в KafkaMessageDto
     * @param topic          Название Kafka-топика, в который нужно отправить сообщение
     * @param <T>            Тип DTO, соответствующий payload события
     * @throws JsonProcessingException если десериализация payload завершилась ошибкой
     */

    <T> void publishEvent(
        OutboxEvent event,
        Class<T> dtoClass,
        Function<T, KafkaMessageDto> messageCreator,
        String topic
    ) throws JsonProcessingException;

}
