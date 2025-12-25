package ru.astondevs.mycare.kafka.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.ClaimStatus;


public record NewInsuranceMessage (
    UUID claimId,
    UUID autoAgreementId,
    BigDecimal claimAmount,
    String descriptionOfDamage,
    LocalDate dataOfAccident,
    LocalDateTime dataOfClaim,
    ClaimStatus claimStatus
) implements KafkaMessageDto {

    @Override
    public String key() {return  claimId.toString();
    }
}


