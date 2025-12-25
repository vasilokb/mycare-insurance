package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.dto.shared.CargoDto
import ru.astondevs.mycare.dto.shared.RiskAgreementDto
import ru.astondevs.mycare.dto.shared.RiskInsuranceDto


/**
 * Дто для подробной информацию по страховому полису груза
 *
 * @author Valerii Remizov
 */
@Schema(description = "Дто для подробной информацию по страховому полису груза")
data class CargoAgreementResponseDto(
    @Schema(description = "Тип полиса", example = "Риски")
    val policyType: String,

    val riskAgreement: RiskAgreementDto,
    val riskInsurance: RiskInsuranceDto,
    val cargo: CargoDto,
)
