package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * DTO для {@linkplain TravelClaim}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO заявления на страховую выплату")
public class TravelClaimDto implements Serializable {

    @NotNull(message = "Поле travelClaimId не может быть пустым")
    @Schema(description = "id заявления")
    private UUID travelClaimId;

    @NotNull(message = "Заявление на страхование не может быть пустым")
    @Schema(description = "id страхового полиса, по которому подано заявление")
    private TravelAgreementDto travelAgreement;

    @NotNull(message = "Поле claimAmount не может быть пустым")
    @Schema(description = "Сумма выплаты")
    private BigDecimal claimAmount;

    @NotBlank(message = "Поле descriptionOfDamage не может быть пустым")
    @Schema(description = "Описание повреждений")
    private String descriptionOfDamage;

    @NotNull(message = "Поле dateOfIncident не может быть пустым")
    @Schema(description = "Дата инцидента")
    private LocalDate dateOfIncident;

    @NotNull(message = "Поле dateOfClaim не может быть пустым")
    @Schema(description = "Дата и время подачи заявки на страховую выплату")
    private LocalDateTime dateOfClaim;

    @NotNull(message = "Поле claimStatus не может быть пустым")
    @Schema(description = "Статус заявки")
    private InsuranceStatus claimStatus;

    @Schema(description = "Причина отклонения (если статус заявки = REJECTED)")
    private String reasonForRejection;
}
