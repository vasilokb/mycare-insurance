package ru.astondevs.mycare.service;

import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Сервис для работы с {@linkplain ru.astondevs.mycare.model.entity.Outbox Outbox}-событиями.
 * <p>
 * Outbox используется для гарантированной доставки сообщений в Kafka. Позволяет сохранять события
 * вместе с бизнес-логикой, а затем отправлять их асинхронно.
 *
 * @author Pavel Bakanov
 */
public interface OutboxService {

    /**
     * Сохраняет событие в таблицу Outbox.
     *
     * @param payLoad DTO-сообщение для Kafka, реализующее {@link KafkaMessageDto}
     */
    void saveEvent(KafkaMessageDto payLoad, InsuranceStatus insuranceStatus);
}
