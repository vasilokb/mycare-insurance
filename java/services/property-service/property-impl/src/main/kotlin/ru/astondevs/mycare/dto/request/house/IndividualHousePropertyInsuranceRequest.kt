package ru.astondevs.mycare.dto.request.house

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import ru.astondevs.mycare.model.enums.Geography
import ru.astondevs.mycare.model.enums.Program
import ru.astondevs.mycare.model.enums.PropertyType

data class IndividualHousePropertyInsuranceRequest(
    @field:Schema(description = "Тип строения (стены)")
    @field:NotNull(message = "Поле houseType не может быть пустым")
    val houseType: PropertyType?,

    @field:Schema(description = "Год постройки")
    @field:NotNull(message = "Поле yearBuildHouse не может быть пустым.")
    @field:Size(
        max = 10,
        message = "Поле yearBuildHouse не может превышать 10 символов."
    )
    @field:Min(value = 1950, message = "Минимальное значение года: 1950.")
    val yearBuildHouse: Int?,

    @field:Schema(description = "Географическое положение")
    @field:NotNull(message = "Поле geography не может быть пустым")
    val geography: Geography?,

    @field:Schema(description = "Программа страхования")
    @field:NotNull(message = "Поле program не может быть пустым")
    val program: Program?
) 