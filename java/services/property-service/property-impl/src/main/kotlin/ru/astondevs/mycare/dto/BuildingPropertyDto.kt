package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import java.util.*

/**
 * Дто для [BuildingPropertyDto]
 *
 * @author Vladislav Averin
 */
@Schema(description = "Сущность здания")
data class BuildingPropertyDto(
    @field:NotNull(message = "UUID buildingPropertyId не может быть пустым")
    @Schema(description = "Id здания")
    val buildingPropertyId: UUID?,

    @field:NotNull(message = "Поле square не может быть пустым")
    @Schema(description = "Площадь здания")
    val square: BigDecimal?,

    @field:NotNull(message = "Поле yearBuild не может быть пустым")
    @Schema(description = "Год постройки здания")
    val yearBuildBuilding: Int?
)
