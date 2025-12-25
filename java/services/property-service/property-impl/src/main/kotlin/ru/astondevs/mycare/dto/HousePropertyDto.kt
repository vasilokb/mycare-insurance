package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.model.entity.Property
import java.math.BigDecimal
import java.util.UUID

/**
 * DTO для [Property]
 *
 * @author Vladislav Averin
 */

@Schema(description = "Сущность разновидности недвижимости для домов")
data class HousePropertyDto(
    @field:NotNull(message = "UUID housePropertyId не может быть пустым")
    @Schema(description = "Уникальный id набора параметров при страховании дома")
    val housePropertyId: UUID?,

    @field:NotNull(message = "Поле houseType не может быть пустым")
    @Schema(description = "Тип строения")
    val houseType: PropertyType?,

    @field:NotNull(message = "Поле square не может быть пустым")
    @Schema(description = "Площадь дома")
    val square: BigDecimal?,

    @field:NotNull(message = "Поле yearBuildHouse не может быть пустым")
    @Schema(description = "Год постройки дома")
    val yearBuildHouse: Int?
)

