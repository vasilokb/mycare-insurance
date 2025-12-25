package ru.astondevs.mycare.dto.riskagreement

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Positive
import ru.astondevs.mycare.model.enums.ProgramType
import java.time.LocalDate
import java.util.UUID

/**
 * DTO для получения данных о полисах по companyId
 *
 * @author Valerii Remizov
 */
data class RiskAgreementCompanyResponseDto(
    @Schema(description = "Уникальный идентификатор полиса")
    val riskAgreementId: UUID,

    @Schema(description = "Номер полиса")
    val agreementNumber: String,

    @Schema(description = "Дата начала действия полиса")
    val startDate: LocalDate,

    @Schema(description = "Дата окончания действия полиса")
    val endDate: LocalDate,

    @Schema(description = "Стоимость полиса")
    @field:Positive(message = "Стоимость полиса должна быть положительным числом")
    val cost: Double,

    @Schema(description = "Страховая сумма")
    val sumInsured: Double,

    @Schema(description = "Страховая сумма")
    val programType: ProgramType,
)
