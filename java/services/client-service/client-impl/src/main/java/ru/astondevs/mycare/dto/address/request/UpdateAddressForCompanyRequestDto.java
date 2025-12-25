package ru.astondevs.mycare.dto.address.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import lombok.Builder;

/**
 * DTO для изменения адреса компаний
 *
 * @author Ruslan Radevich
 */
@Builder
public record UpdateAddressForCompanyRequestDto(
    @Schema(maxLength = 50, description = "Id")
    @NotNull(message = "Поле id не равна null")
    UUID id,

    @Schema(maxLength = 50, description = "Страна", example = "Беларусь")
    @NotBlank(message = "Поле country не равна null, не пустая и не состоит только из пробелов")
    String country,

    @Schema(maxLength = 255, description = "Район", example = "Минский")
    @NotBlank(message = "Поле district не равна null, не пустая и не состоит только из пробелов")
    String district,

    @Schema(maxLength = 50, description = "Город", example = "Минск")
    @NotBlank(message = "Поле city не равна null, не пустая и не состоит только из пробелов")
    String city,

    @Schema(maxLength = 100, description = "Улица", example = "Ленина")
    @NotBlank(message = "Поле street не равна null, не пустая и не состоит только из пробелов")
    String street,

    @Schema(maxLength = 20, description = "Номер дома", example = "10")
    @NotBlank(message = "Поле house не равна null, не пустая и не состоит только из пробелов")
    String house,

    @Schema(maxLength = 50, description = "Подьезд", example = "5")
    @NotBlank(message = "Поле houseNumber не равна null, не пустая и не состоит только из пробелов")
    String porch,

    @Schema(description = "Квартира", example = "10")
    @NotNull(message = "Поле apartment не равна null")
    int apartment
) {

}
