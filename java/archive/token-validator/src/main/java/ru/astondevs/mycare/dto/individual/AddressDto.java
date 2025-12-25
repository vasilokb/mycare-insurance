package ru.astondevs.mycare.dto.individual;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddressDto {

    private UUID addressId;

    @NotNull(message = "Тип адреса не может быть пустым.")
    private String type;

    @Size(max = 50, message = "Длина названия страны не может превышать 50 символов.")
    private String country;

    @Size(max = 50, message = "Длина названия региона не может превышать 50 символов.")
    private String region;

    @Size(max = 50, message = "Длина названия района не может превышать 50 символов.")
    private String district;

    @Size(max = 50, message = "Длина названия города не может превышать 50 символов.")
    private String city;

    @Size(max = 50, message = "Длина названия улицы не может превышать 50 символов.")
    private String street;

    @Size(max = 50, message = "Длина номера дома не может превышать 50 символов.")
    private String houseNumber;

    @Size(max = 50, message = "Длина номера корпуса не может превышать 50 символов.")
    private String buildNumber;

    @Size(max = 50, message = "Длина номера квартиры не может превышать 50 символов.")
    private String apartNumber;

    @Size(max = 50, message = "Длина номера офиса не может превышать 50 символов.")
    private String office;
}
