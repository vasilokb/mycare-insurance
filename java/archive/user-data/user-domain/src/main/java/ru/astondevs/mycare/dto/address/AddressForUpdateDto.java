package ru.astondevs.mycare.dto.address;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO для обновления Address
 */
public record AddressForUpdateDto(

    @NotBlank(message = "Поле country не может быть пустым.")
    @Size(max = 50, message = "Длина названия страны не может превышать 50 символов.")
    String country,

    @NotBlank(message = "Поле region не может быть пустым.")
    @Size(max = 50, message = "Длина названия региона не может превышать 50 символов.")
    String region,

    @NotBlank(message = "Поле district не может быть пустым.")
    @Size(max = 50, message = "Длина названия района не может превышать 50 символов.")
    String district,

    @NotBlank(message = "Поле city не может быть пустым.")
    @Size(max = 50, message = "Длина названия города не может превышать 50 символов.")
    String city,

    @NotBlank(message = "Поле street не может быть пустым.")
    @Size(max = 50, message = "Длина названия улицы не может превышать 50 символов.")
    String street,

    @NotBlank(message = "Поле houseNumber не может быть пустым.")
    @Size(max = 50, message = "Длина номера дома не может превышать 50 символов.")
    String houseNumber,

    @NotBlank(message = "Поле buildNumber не может быть пустым.")
    @Size(max = 50, message = "Длина номера корпуса не может превышать 50 символов.")
    String buildNumber,

    @NotBlank(message = "Поле office не может быть пустым.")
    @Size(max = 50, message = "Длина номера офиса не может превышать 50 символов.")
    String office
) {

}
