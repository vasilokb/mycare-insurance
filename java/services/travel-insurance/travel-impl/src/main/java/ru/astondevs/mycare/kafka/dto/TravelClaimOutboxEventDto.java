package ru.astondevs.mycare.kafka.dto;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TravelClaimOutboxEventDto implements KafkaMessageDto {

    private UUID claimId;
    private InsuranceStatus status;
    private String reason;

    /**
     * Ключ для Kafka (можно использовать ID заявки)
     */
    @Override
    public String key() {
        return claimId.toString();
    }
}
