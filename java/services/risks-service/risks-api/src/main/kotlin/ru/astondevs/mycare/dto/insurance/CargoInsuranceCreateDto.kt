package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull

/**
 * Dto для оформления заявки на страхование грузов.
 *
 * @author Aleksandr Bratchin
 */
data class CargoInsuranceCreateDto(

    @Schema(description = "Данные заявления на страхование")
    @field:Valid
    @field:NotNull(message = "Не введены данные для заявления на страхование")
    val riskInsurance: RiskInsuranceRequestDto?,

    @Schema(description = "Данные груза")
    @field:Valid
    @field:NotNull(message = "Не введены данные груза")
    val cargoInsurance: CargoInsuranceDto?,
)
