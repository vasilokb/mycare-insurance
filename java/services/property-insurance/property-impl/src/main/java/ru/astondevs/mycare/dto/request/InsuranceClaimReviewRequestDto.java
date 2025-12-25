package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import ru.astondevs.mycare.model.enums.ClaimStatus;

/**
 * DTO для рассмотрения сотрудником СК заявки на выплату страхового возмещения в отношении здания
 *
 * @author Valerii Remizov
 */
@Data
@AllArgsConstructor
public class InsuranceClaimReviewRequestDto {
    @Schema(description = "Сумма страховой выплаты", maxLength = 15, defaultValue = "100000.00")
    @NotNull(message = "Сумма страховой выплаты не может быть пустой")
    BigDecimal claimAmount;

    @Schema(
        description = "Подробное описание повреждений, полученных в результате инцидента",
        maxLength = 2000,
        defaultValue = "Повреждение потолочного покрытия и покрытия стен в результате затопления"
    )
    @NotBlank(message = "Подробное описание повреждений не может быть пустым")
    String descriptionOfDamage;

    @Schema(
        description = "Дата инцидента",
        defaultValue = "15-07-2024",
        type = "string",
        pattern = "DD-MM-YYYY"
    )
    @NotNull(message = "Дата инцидента не может быть пустой")
    String dateOfIncident;

    @Schema(
        description = "Дата оформления заявки",
        defaultValue = "15-07-2024T13:30:00.000",
        type = "string",
        pattern = "DD-MM-YYYY"
    )
    @NotNull(message = "Дата оформления заявки не может быть пустой")
    String dateOfClaim;

    @Schema(description = "Статус заявки", defaultValue = "APPROVED")
    @NotNull(message = "Статус заявки не может быть пустым")
    ClaimStatus claimStatus;

    @Schema(description = "Массив документов, прикрепленных к заявке")
    @NotNull(message = "Массив документов, прикрепленных к заявке не может быть пустым")
    List<ClaimDocumentRequest> documents;
}