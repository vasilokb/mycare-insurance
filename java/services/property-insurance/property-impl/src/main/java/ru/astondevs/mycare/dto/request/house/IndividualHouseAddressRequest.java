package ru.astondevs.mycare.dto.request.house;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record IndividualHouseAddressRequest(

    @NotNull(message = "Поле country не может быть null")
    @NotBlank(message = "Поле country не может быть пустым")
    @Size(max = 50, message = "Название страны не может превышать 50 символов")
    @Schema(description = "Название страны")
    String country,

    @NotNull(message = "Поле region не может быть null")
    @NotBlank(message = "Поле region не может быть пустым")
    @Size(max = 50, message = "Название региона не может превышать 50 символов")
    @Schema(description = "Название региона")
    String region,

    @NotNull(message = "Поле district не может быть null")
    @NotBlank(message = "Поле district не может быть пустым")
    @Size(max = 50, message = "Название района не может превышать 50 символов")
    @Schema(description = "Название района")
    String district,

    @NotNull(message = "Поле city не может быть null")
    @NotBlank(message = "Поле city не может быть пустым")
    @Size(max = 50, message = "Название города не может превышать 50 символов")
    @Schema(description = "Название города")
    String city,

    @NotNull(message = "Поле street не может быть null")
    @NotBlank(message = "Поле street не может быть пустым")
    @Size(max = 50, message = "Название улицы не может превышать 50 символов")
    @Schema(description = "Название улицы")
    String street,

    @NotNull(message = "Поле houseNumber не может быть null")
    @NotBlank(message = "Поле houseNumber не может быть пустым")
    @Size(max = 10, message = "Номер дома не может превышать 10 символов")
    @Schema(description = "Номер дома")
    String houseNumber,

    @NotNull(message = "Поле buildNumber не может быть null")
    @NotBlank(message = "Поле buildNumber не может быть пустым")
    @Size(min = 1, max = 10, message = "Номер дома должен содержать 1-10 символов")
    @Pattern(regexp = "^[0-9а-яА-Я]*",
        message = """
            Допустимые символы кириллица (а-яА-я0-9).
            """)
    @Schema(description = "Корпус, строение")
    String buildNumber

) {

}