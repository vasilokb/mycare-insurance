package ru.astondevs.mycare.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

/**
 * DTO-объект, описывающий сообщение Kafka, связанное с блокировкой пользователя. Используется для
 * передачи информации о блокировке/разблокировке через Kafka.
 *
 * @author Ruslan Radevich
 */

@Builder
public record KafkaBlockUserDto(
    String key,
    String payload,
    BlockingPeriod blockingPeriod,
    LocalDateTime operationDateTime,
    UUID userId,
    BlockStatus blockStatus) implements KafkaMessageDto {

    @Override
    public String key() {
        return key;
    }
}