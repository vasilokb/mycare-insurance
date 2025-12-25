package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.model.enums.Usage
import ru.astondevs.mycare.model.enums.WallMaterial
import ru.astondevs.mycare.model.entity.Property
import java.util.UUID

/**
 * DTO для [Property]
 *
 * @author Vladislav Averin
 */
@Schema(description = "Сущность разновидности недвижимости для квартир")
data class ApartmentPropertyDto(
    @Schema(description = "Уникальный id набора параметров при страховании квартиры")
    @field:NotNull(message = "UUID apartmentPropertyId не может быть пустым")
    var apartmentPropertyId: UUID? = null,

    @field:NotNull(message = "Поле square не может быть null")
    var square: Int? = null,

    @field:NotNull(message = "Поле costOfProperty не может быть null")
    var costOfProperty: Int? = null,

    @field:NotNull(message = "Поле costOfFinishing не может быть null")
    var costOfFinishing: Int? = null,

    @field:NotNull(message = "Поле yearBuild не может быть null")
    var yearBuild: Int? = null,

    @field:NotNull(message = "Поле usage не может быть пустым")
    var usage: Usage? = null,

    @field:NotNull(message = "Поле thirdLiability не может быть пустым")
    var thirdLiability: Boolean? = null,

    @field:NotNull(message = "Поле wallMaterial не может быть пустым")
    var wallMaterial: WallMaterial? = null,

    var propertyType: PropertyType? = null
)
