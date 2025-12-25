package ru.astondevs.mycare.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.ClaimStatus
import java.math.BigDecimal

/**
 * DTO для рассмотрения сотрудником СК заявки на выплату страхового возмещения в отношении здания
 *
 * @author Valerii Remizov
 */
data class InsuranceClaimReviewRequestDto (
    @Schema(description = "Сумма страховой выплаты", maxLength = 15, defaultValue = "100000.00")
    @field:NotNull(message = "Сумма страховой выплаты не может быть пустой")
    var claimAmount: BigDecimal?,

    @Schema(
        description = "Подробное описание повреждений, полученных в результате инцидента",
        maxLength = 2000,
        defaultValue = "Повреждение потолочного покрытия и покрытия стен в результате затопления"
    )
    @field:NotBlank(message = "Подробное описание повреждений не может быть пустым")
    var descriptionOfDamage: String?,

    @Schema(
        description = "Дата инцидента",
        defaultValue = "15-07-2024",
        type = "string",
        pattern = "DD-MM-YYYY"
    )
    @field:NotNull(message = "Дата инцидента не может быть пустой")
    var dateOfIncident: String?,

    @Schema(
        description = "Дата оформления заявки",
        defaultValue = "15-07-2024T13:30:00.000",
        type = "string",
        pattern = "DD-MM-YYYY"
    )
    @field:NotNull(message = "Дата оформления заявки не может быть пустой")
    var dateOfClaim: String?,

    @Schema(description = "Статус заявки", defaultValue = "APPROVED")
    @field:NotNull(message = "Статус заявки не может быть пустым")
    var claimStatus: ClaimStatus?,

    @Schema(description = "Массив документов, прикрепленных к заявке")
    @field:NotNull(message = "Массив документов, прикрепленных к заявке не может быть пустым")
    var documents: List<ClaimDocumentRequest>,
)