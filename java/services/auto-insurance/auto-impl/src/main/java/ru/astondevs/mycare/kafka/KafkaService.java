package ru.astondevs.mycare.kafka;

import ru.astondevs.mycare.kafka.dto.ClaimStatusChangedEvent;

/**
 * Интерфейс для сервиса, работающего с кафкой
 *
 * @author Mikhail Snikhovskii
 */
public interface KafkaService {

    void send(ClaimStatusChangedEvent dto);
}
