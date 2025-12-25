package ru.astondevs.mycare.dto.address;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.enums.AddressType;
import ru.astondevs.mycare.util.annotation.ForCompany;
import ru.astondevs.mycare.util.annotation.ForIndividual;

/**
 * DTO для Address
 *
 * @author Filipp Stavcev
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для адреса")
public class AddressDto implements Serializable {

    @NotNull(message = "UUID addressId не может быть пустым.")
    @Schema(description = "id адреса")
    private UUID addressId;

    @NotNull(message = "Тип адреса не может быть пустым.")
    @Schema(description = "Тип адреса")
    private AddressType type;

    @NotBlank(message = "Поле country не может быть пустым.")
    @Size(max = 50, message = "Длина названия страны не может превышать 50 символов.")
    @Schema(description = "Название страны")
    private String country;

    @Size(max = 50, message = "Длина названия региона не может превышать 50 символов.")
    @Schema(description = "Название региона")
    private String region;

    @Size(max = 50, message = "Длина названия района не может превышать 50 символов.")
    @Schema(description = "Название района")
    private String district;

    @NotBlank(message = "Поле city не может быть пустым.")
    @Size(max = 50, message = "Длина названия города не может превышать 50 символов.")
    @Schema(description = "Название города")
    private String city;

    @Size(max = 50, message = "Длина названия улицы не может превышать 50 символов.")
    @Schema(description = "Название улицы")
    private String street;

    @Size(max = 50, message = "Длина номера дома не может превышать 50 символов.")
    @Schema(description = "Номер дома")
    private String houseNumber;

    @Size(max = 50, message = "Длина номера корпуса не может превышать 50 символов.")
    @Schema(description = "Номер корпуса")
    private String buildNumber;

    @ForIndividual
    @Size(max = 50, message = "Длина номера квартиры не может превышать 50 символов.")
    @Schema(description = "Номер квартиры")
    private String apartNumber;

    @ForCompany
    @Size(max = 50, message = "Длина номера офиса не может превышать 50 символов.")
    @Schema(description = "Номер офиса")
    private String office;
}
