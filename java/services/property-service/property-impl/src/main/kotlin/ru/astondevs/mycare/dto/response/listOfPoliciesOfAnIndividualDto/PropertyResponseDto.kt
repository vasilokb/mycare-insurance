package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.model.enums.PropertyType

/**
 * DTO для
 * [PropertyResponseDto представляет иформацию][PropertyAgreementResponseDto]
 *
 * @author Ruslan Radevich
 */
data class PropertyResponseDto(
    @field:Schema(
        description = "Тип помещения",
        example = "APARTMENT_PROPERTY"
    )
    val propertyType: PropertyType?
)
