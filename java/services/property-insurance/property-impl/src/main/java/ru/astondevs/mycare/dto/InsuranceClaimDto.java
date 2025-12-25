package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceClaimDto {

    @NotNull(message = "Поле claimId не может быть пустым")
    @Schema(description = "Уникальный идентификатор требования")
    private UUID claimId;

    @NotNull(message = "Идентификатор страхового договора не может быть null")
    @Schema(description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    private UUID propertyAgreementId;

    @Schema(description = "Сумма требования")
    @NotNull(message = "Поле claimAmount не может быть пустым")
    private BigDecimal claimAmount;

    @Schema(description = "Описание повреждений, связанных с требованием")
    @NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    private String descriptionOfDamage;

    @Schema(description = "Дата инцидента, по которому сделано требование")
    @NotNull(message = "Поле dateOfIncident не может быть пустым")
    private LocalDate dateOfIncident;

    @Schema(description = "Дата инцидента, по которому сделано требование")
    @NotNull(message = "Поле dateOfClaim не может быть пустым")
    private LocalDateTime dateOfClaim;

    @NotNull(message = "Поле paymentStatus не может быть пустым")
    @Schema(description = "Статус платежа, связанный с требованием")
    private InsuranceStatus claimStatus;

    @Schema(description = "Причина отклонения требования")
    private String reasonForRejection;
}
