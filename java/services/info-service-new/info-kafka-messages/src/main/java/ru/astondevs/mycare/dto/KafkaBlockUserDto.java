package ru.astondevs.mycare.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;

@Builder
public record KafkaBlockUserDto(
    String key,
    String payload,
    String blockingPeriod,
    LocalDateTime operationDateTime,
    UUID userId,
    String blockStatus) implements KafkaMessageDto {

    @Override
    public String key() {
        return key;
    }

}
