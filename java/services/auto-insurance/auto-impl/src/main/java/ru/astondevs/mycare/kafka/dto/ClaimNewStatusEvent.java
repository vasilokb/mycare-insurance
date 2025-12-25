package ru.astondevs.mycare.kafka.dto;

import java.util.UUID;
import ru.astondevs.mycare.model.enums.ClaimStatus;

public record ClaimNewStatusEvent (
    UUID claimId,
    ClaimStatus claimStatus,
    String email,
    String rejectionReason
) implements KafkaMessageDto {

        @Override
        public String key() {
            return claimId.toString();
        }
    }

