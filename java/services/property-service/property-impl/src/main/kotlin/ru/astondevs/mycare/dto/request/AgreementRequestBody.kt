package ru.astondevs.mycare.dto.request

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import java.util.*


data class AgreementRequestBody (
    @Schema(description = "id заявления")
    @field:NotNull(message = "Поле propertyInsuranceId не может быть null")
    var propertyInsuranceId: UUID? = null
)