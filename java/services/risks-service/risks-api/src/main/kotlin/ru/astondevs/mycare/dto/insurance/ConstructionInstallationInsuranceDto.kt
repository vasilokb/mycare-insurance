package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull

/**
 * Dto для оформления заявки на страхование строительно-монтажных работ.
 *
 * @author Aleksandr Bratchin
 */
data class ConstructionInstallationInsuranceDto(

    /**
     * Данные для заявления на страхование [RiskInsuranceRequestDto]
     */
    @Schema(description = "Данные для заявления на страхование")
    @field:Valid
    @field:NotNull(message = "Не введены данные для заявления на страхование")
    val riskInsurance: RiskInsuranceRequestDto?,

    @Schema(description = "Данные страхования строительно-монтажных работ")
    @field:Valid
    @field:NotNull(message = "Не введены данные для страхования строительно-монтажных работ")
    val constructionInstallation: ConstructionInstallationRequestDto?,
)
