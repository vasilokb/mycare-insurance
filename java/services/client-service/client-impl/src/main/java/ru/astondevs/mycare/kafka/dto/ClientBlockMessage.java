package ru.astondevs.mycare.kafka.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ClientBlockMessage(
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
