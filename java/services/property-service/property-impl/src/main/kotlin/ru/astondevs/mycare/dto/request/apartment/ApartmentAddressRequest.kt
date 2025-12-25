package ru.astondevs.mycare.dto.request.apartment

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class ApartmentAddressRequest(
    @Schema(
        description = "Название страны",
        example = "Россия"
    )
    @field:NotBlank(message = "Поле country не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название страны не может превышать 50 символов"
    )
    val country: String,

    @Schema(
        description = "Название региона",
        example = "Свердловская область"
    )
    @field:NotBlank(message = "Поле region не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название региона не может превышать 50 символов"
    )
    val region: String,

    @Schema(
        description = "Название района",
        example = "Верхнеуслонский"
    )
    @field:Size(
        max = 50,
        message = "Название района не может превышать 50 символов"
    )
    val district: String,

    @Schema(
        description = "Название города",
        example = "Екатеринбург"
    )
    @field:NotBlank(message = "Поле city не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название города не может превышать 50 символов"
    )
    val city: String,

    @Schema(
        description = "Название улицы",
        example = "Блюхера"
    )
    @field:NotBlank(message = "Поле street не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название улицы не может превышать 50 символов"
    )
    val street: String,

    @Schema(
        description = "Номер дома",
        example = "348"
    )
    @field:NotBlank(message = "Поле houseNumber не может быть пустым")
    @field:Size(
        max = 10,
        message = "Номер дома не может превышать 10 символов"
    )
    val houseNumber: String,

    @Schema(
        description = "Номер корпуса",
        example = "1"
    )
    @field:NotBlank(message = "Поле buildNumber не может быть пустым")
    @field:Size(
        max = 10,
        message = "Поле buildNumber не может быть превышать 10 символов"
    )
    val buildNumber: String,

    @Schema(
        description = "Номер квартиры",
        example = "28"
    )
    @field:NotBlank(message = "Поле apartmentNumber не может быть пустым")
    @field:Size(
        max = 10,
        message = "Номер квартиры не может превышать 10 символов"
    )
    val apartmentNumber: String
)
