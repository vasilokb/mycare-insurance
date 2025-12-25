package ru.astondevs.mycare.dto.kafka;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;

/**
 * DTO для отправки сообщения через Kafka
 *
 * @author Valerii Remizov
 */
@Builder
public record FeedbackKafkaDto(
        UUID feedbackId,
        UUID userId,
        String shortName,
        String text,
        LocalDateTime startDatetime
) {
}
