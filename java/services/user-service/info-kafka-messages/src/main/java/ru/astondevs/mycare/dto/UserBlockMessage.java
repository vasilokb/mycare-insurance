package ru.astondevs.mycare.dto;

import java.time.LocalDateTime;
import java.util.UUID;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;

public record UserBlockMessage(
    UUID id,
    String email,
    String name,
    LocalDateTime blockTime
) implements KafkaMessageDto {

    @Override
    public String key() {
        return id.toString();
    }
}
