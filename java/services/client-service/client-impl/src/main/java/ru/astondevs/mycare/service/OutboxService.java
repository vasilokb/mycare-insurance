package ru.astondevs.mycare.service;

import ru.astondevs.mycare.event.DomainEvent;
import java.util.UUID;

/**
 * Сервис для сохранения доменных событий в outbox.
 */
public interface OutboxService {

    /**
     * Сериализует событие и сохраняет его в таблицу outbox.
     *
     * @param topic         Kafka-топик, куда должно быть отправлено событие.
     * @param aggregateId   идентификатор бизнес-сущности.
     * @param aggregateType тип бизнес-сущности.
     * @param payload       полезная нагрузка события.
     * @param <T>           тип доменного события.
     */
    <T extends DomainEvent> void createAndSaveEvent(
            String topic,
            UUID aggregateId,
            String aggregateType,
            T payload
    );
}
