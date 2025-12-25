package ru.astondevs.mycare.dto;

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
import ru.astondevs.mycare.model.entity.Address;

/**
 * DTO для {@linkplain Address}
 *
 * @author Filipp Stavcev
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность адреса объекта страхования")
public class AddressDto implements Serializable {

    @NotNull(message = "UUID addressId не может быть пустым")
    @Schema(description = "Уникальный id адреса")
    private UUID addressId;

    @NotBlank(message = "Поле country не может быть пустым")
    @Size(max = 50, message = "Название страны не может превышать 50 символов")
    @Schema(description = "Название страны", example = "Москва")
    private String country;

    @Size(max = 50, message = "Название региона не может превышать 50 символов")
    @Schema(description = "Название региона", example = "Ленинградская область")
    private String region;

    @Size(max = 50, message = "Название района не может превышать 50 символов")
    @Schema(description = "Название района", example = "Всеволожский район")
    private String district;

    @NotBlank(message = "Поле city не может быть пустым")
    @Size(max = 50, message = "Название города не может превышать 50 символов")
    @Schema(description = "Название города", example = "Всеволожск")
    private String city;

    @NotBlank(message = "Поле street не может быть пустым")
    @Size(max = 50, message = "Название улицы не может превышать 50 символов")
    @Schema(description = "Название улицы", example = "Центральная")
    private String street;

    @NotBlank(message = "Поле houseNumber не может быть пустым")
    @Size(max = 10, message = "Номер дома не может превышать 10 символов")
    @Schema(description = "Номер дома", example = "7")
    private String houseNumber;

    @Size(max = 10, message = "Номер корпуса не может быть превышать 10 символа")
    @Schema(description = "Номер корпуса", example = "1")
    private String buildNumber;

    @Size(max = 10, message = "Номер квартиры не может превышать 10 символа")
    @Schema(description = "Номер квартиры", example = "101")
    private String apartmentNumber;
}
