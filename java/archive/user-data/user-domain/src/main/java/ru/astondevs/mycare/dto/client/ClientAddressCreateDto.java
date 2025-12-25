package ru.astondevs.mycare.dto.client;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.UUID;
import ru.astondevs.mycare.enums.AddressType;

/**
 * DTO для добавления клиента Client
 */
public record ClientAddressCreateDto(

    @NotNull(message = "Id клиента не может быть пустым")
    UUID clientId,

    @NotNull(message = "Тип адреса не может быть пустым")
    AddressType type,

    @NotBlank(message = "Поле country не может быть пустым")
    @Size(max = 50, message = "Длина названия страны не может превышать 50 символов")
    String country,

    @Size(max = 50, message = "Длина названия региона не может превышать 50 символов")
    String region,

    @Size(max = 50, message = "Длина названия района не может превышать 50 символов")
    String district,

    @NotBlank(message = "Поле city не может быть пустым")
    @Size(max = 50, message = "Длина названия города не может превышать 50 символов")
    String city,

    @Size(max = 50, message = "Длина названия улицы не может превышать 50 символов")
    String street,

    @Size(max = 50, message = "Длина номера дома не может превышать 50 символов")
    String houseNumber,

    @Size(max = 50, message = "Длина номера корпуса не может превышать 50 символов")
    String buildNumber,

    @Size(max = 50, message = "Длина номера квартиры не может превышать 50 символов")
    String apartNumber
) {

}
