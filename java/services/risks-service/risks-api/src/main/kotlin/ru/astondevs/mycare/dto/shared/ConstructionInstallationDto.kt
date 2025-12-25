package ru.astondevs.mycare.dto.shared

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.model.enums.ConstructionRegion
import ru.astondevs.mycare.model.enums.ConstructionType
import java.math.BigDecimal

data class ConstructionInstallationDto(

    @Schema(description = "Тип объекта")
    val constructionType: ConstructionType,

    @Schema(description = "Площадь объекта")
    val constructionSquare: BigDecimal,

    @Schema(description = "Стоимость типа объекта")
    val constructionCost: BigDecimal,

    @Schema(description = "Регион объекта")
    val constructionRegion: ConstructionRegion
) {
}