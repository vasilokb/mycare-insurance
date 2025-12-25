package ru.astondevs.mycare.dto.response

import io.swagger.v3.oas.annotations.media.Schema
import java.util.*

/**
 * DTO для ответа на создание заявления
 *
 * @author Karpuk Artyom
 */
data class PropertyInsuranceCreationResponseDto(
    @field:Schema(
        description = "id созданного заявления",
        example = "123e4567-e89b-12d3-a456-426614174430"
    )
    val propertyInsuranceId: UUID?
)
