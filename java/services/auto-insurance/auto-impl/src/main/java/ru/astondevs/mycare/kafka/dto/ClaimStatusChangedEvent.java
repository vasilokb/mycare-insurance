package ru.astondevs.mycare.kafka.dto;

import java.util.UUID;
import ru.astondevs.mycare.model.enums.ClaimStatus;

/**
 * @author Mikhail Snikhovskii
 */

public record ClaimStatusChangedEvent(
    UUID claimId,
    ClaimStatus claimStatus
) implements KafkaMessageDto {

    @Override
    public UUID claimId() {
        return claimId;
    }

    @Override
    public ClaimStatus claimStatus() {
        return claimStatus;
    }

    @Override
    public String key() {
        return claimId.toString();
    }
}
