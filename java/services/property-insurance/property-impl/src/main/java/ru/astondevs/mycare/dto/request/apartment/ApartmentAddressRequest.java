package ru.astondevs.mycare.dto.request.apartment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ApartmentAddressRequest(

    @NotBlank(message = "Поле country не может быть пустым")
    @Size(max = 50, message = "Название страны не может превышать 50 символов")
    @Schema(description = "Название страны", example = "Россия")
    String country,

    @NotBlank(message = "Поле region не может быть пустым")
    @Size(max = 50, message = "Название региона не может превышать 50 символов")
    @Schema(description = "Название региона", example = "Свердловская область")
    String region,

    @Size(max = 50, message = "Название района не может превышать 50 символов")
    @Schema(description = "Название района", example = "Верхнеуслонский")
    String district,

    @NotBlank(message = "Поле city не может быть пустым")
    @Size(max = 50, message = "Название города не может превышать 50 символов")
    @Schema(description = "Название города", example = "Екатеринбург")
    String city,

    @NotBlank(message = "Поле street не может быть пустым")
    @Size(max = 50, message = "Название улицы не может превышать 50 символов")
    @Schema(description = "Название улицы", example = "Блюхера")
    String street,

    @NotBlank(message = "Поле houseNumber не может быть пустым")
    @Size(max = 10, message = "Номер дома не может превышать 10 символов")
    @Schema(description = "Номер дома", example = "348")
    String houseNumber,

    @NotBlank(message = "Поле buildNumber не может быть пустым")
    @Size(max = 10, message = "Поле buildNumber не может быть превышать 10 символов")
    @Schema(description = "Номер корпуса", example = "1")
    String buildNumber,

    @NotBlank(message = "Поле apartmentNumber не может быть пустым")
    @Size(max = 10, message = "Номер квартиры не может превышать 10 символов")
    @Schema(description = "Номер квартиры", example = "28")
    String apartmentNumber
) {}
