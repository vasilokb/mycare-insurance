package ru.astondevs.mycare.dto.request.house

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size

data class IndividualHouseAddressRequest(
    @field:Schema(description = "Название страны")
    @field:NotNull(message = "Поле country не может быть null")
    @field:NotBlank(message = "Поле country не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название страны не может превышать 50 символов"
    )
    val country: String?,

    @field:Schema(description = "Название региона")
    @field:NotNull(message = "Поле region не может быть null")
    @field:NotBlank(message = "Поле region не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название региона не может превышать 50 символов"
    )
    val region: String?,

    @field:Schema(description = "Название района")
    @field:NotNull(message = "Поле district не может быть null")
    @field:NotBlank(message = "Поле district не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название района не может превышать 50 символов"
    )
    val district: String?,

    @field:Schema(description = "Название города")
    @field:NotNull(message = "Поле city не может быть null")
    @field:NotBlank(message = "Поле city не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название города не может превышать 50 символов"
    )
    val city: String?,

    @field:Schema(description = "Название улицы")
    @field:NotNull(message = "Поле street не может быть null")
    @field:NotBlank(message = "Поле street не может быть пустым")
    @field:Size(
        max = 50,
        message = "Название улицы не может превышать 50 символов"
    )
    val street: String?,

    @field:Schema(description = "Номер дома")
    @field:NotNull(message = "Поле houseNumber не может быть null")
    @field:NotBlank(message = "Поле houseNumber не может быть пустым")
    @field:Size(
        max = 10,
        message = "Номер дома не может превышать 10 символов"
    )
    val houseNumber: String?,

    @field:Schema(description = "Корпус, строение")
    @field:NotNull(message = "Поле buildNumber не может быть null")
    @field:NotBlank(message = "Поле buildNumber не может быть пустым")
    @field:Size(
        min = 1,
        max = 10,
        message = "Номер дома должен содержать 1-10 символов"
    )
    @field:Pattern(
        regexp = "^[0-9а-яА-Я]*", message = """
            Допустимые символы кириллица (а-яА-я0-9).
            """
    )
    val buildNumber: String?

) 