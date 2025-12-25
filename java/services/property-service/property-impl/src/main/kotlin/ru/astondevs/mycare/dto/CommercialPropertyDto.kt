package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.PropertyType
import java.math.BigDecimal
import ru.astondevs.mycare.model.entity.Property
import java.util.UUID

/**
 * Дто для [Property]
 *
 * @author Vladislav Averin
 */
@Schema(description = "Сущность коммерческого объекта")
data class CommercialPropertyDto(
    @field:NotNull(message = "UUID commercialPropertyId не может быть пустым")
    @Schema(description = "Id коммерческого объекта")
    val commercialPropertyId: UUID?,

    @field:NotNull(message = "Поле propertyType не может быть пустым")
    @Schema(description = "Тип строения")
    val propertyType: PropertyType?,

    @field:NotNull(message = "Поле square не может быть пустым")
    @Schema(description = "Площадь объекта")
    val square: BigDecimal?,

    @Schema(description = "Является ли движимым имуществом")
    val isChattel: Boolean = false,

    @field:NotNull(message = "Поле costChattel не может быть пустым")
    @Schema(description = "Страховая сумма для движимого имущества")
    val costChattel: BigDecimal?
)
