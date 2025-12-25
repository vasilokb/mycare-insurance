package ru.astondevs.mycare.kafka.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO-объект, описывающий сообщение Kafka, связанное с блокировкой пользователя. Используется для
 * передачи информации о блокировке/разблокировке через Kafka.
 *
 * @author Ruslan Radevich
 */
public record KafkaBlockClientDto(
    String key,
    String payload,
    LocalDateTime operationDateTime,
    UUID userId) implements KafkaMessageDto {

    @Override
    public String key() {
        return key;
    }
}
