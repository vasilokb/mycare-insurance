package ru.astondevs.mycare.dto.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.enums.AddressType;

/**
 * DTO для {@linkplain Address}
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressCreateDto implements Serializable {

    @NotNull(message = "Тип адреса не может быть пустым.")
    private AddressType type;

    @NotBlank(message = "Поле country не может быть пустым.")
    @Size(max = 50, message = "Длина названия страны не может превышать 50 символов.")
    private String country;

    @Size(max = 50, message = "Длина названия региона не может превышать 50 символов.")
    private String region;

    @Size(max = 50, message = "Длина названия района не может превышать 50 символов.")
    private String district;

    @NotBlank(message = "Поле city не может быть пустым.")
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
