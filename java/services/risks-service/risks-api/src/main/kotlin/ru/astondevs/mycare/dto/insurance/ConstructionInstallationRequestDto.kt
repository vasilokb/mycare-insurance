package ru.astondevs.mycare.dto.insurance

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal
import ru.astondevs.mycare.dto.validate.enums.ValidEnum
import ru.astondevs.mycare.model.enums.ConstructionRegion
import ru.astondevs.mycare.model.enums.ConstructionType
import ru.astondevs.mycare.model.enums.RiskTypeConstruction

/**
 * Данные страхования строительно-монтажных работ
 *
 * @author Aleksandr Bratchin
 */
data class ConstructionInstallationRequestDto(

    @Schema(description = "Тип объекта", example = "RESIDENTIAL_BUILDINGS")
    @field:NotBlank(message = "Поле 'constructionType' не может быть пустым")
    @field:ValidEnum(
        enumClass = ConstructionType::class,
        message = "Недопустимое значение для ConstructionType"
    )
    val constructionType: String?,

    @Schema(description = "Регион объекта", example = "CITY")
    @field:NotBlank(message = "Поле 'constructionRegion' не может быть пустым")
    @field:ValidEnum(
        enumClass = ConstructionRegion::class,
        message = "Недопустимое значение для ConstructionRegion"
    )
    val constructionRegion: String?,

    @Schema(description = "Стоимость объекта", example = "2342342.32")
    @field:NotNull(message = "Поле 'constructionCost' не может быть пустым")
    val constructionCost: BigDecimal?,

    @Schema(description = "Тип риска", example = "BASIC")
    @field:NotBlank(message = "Поле 'constructionRiskType' не может быть пустым")
    @field:ValidEnum(
        enumClass = RiskTypeConstruction::class,
        message = "Недопустимое значение для RiskTypeConstruction"
    )
    val constructionRiskType: String?,

    @Schema(description = "Площадь объекта", example = "200")
    @field:NotNull(message = "Поле 'square' не может быть пустым")
    val constructionSquare: Int?,
)
