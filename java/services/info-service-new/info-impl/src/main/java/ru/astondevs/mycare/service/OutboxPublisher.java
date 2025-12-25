package ru.astondevs.mycare.service;

import ru.astondevs.mycare.kafka.service.KafkaSender;

public interface OutboxPublisher {

    /**
     * Реализация сервиса {@link OutboxPublisher}, отвечающая за публикацию событий из
     * Outbox-таблицы в Kafka.
     * <p>
     * Использует шаблон Outbox для обеспечения надёжной доставки сообщений в Kafka. События
     * публикуются синхронно через {@link KafkaSender}, после чего помечаются как обработанные.
     * </p>
     *
     * @author Ruslan Radevich
     */
    void publishOutboxEvents();


}
