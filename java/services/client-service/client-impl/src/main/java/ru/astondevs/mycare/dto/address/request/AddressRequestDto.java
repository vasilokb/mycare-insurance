package ru.astondevs.mycare.dto.address.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Builder;

@Schema(description = "Информация для адреса")
@Builder
public record AddressRequestDto(
    @Schema(maxLength = 50, description = "Уникальный идентификатор адреса")
    @NotBlank(message = "Поле id не равна null, не пустая и не состоит только из пробелов")
    String id,

    @Schema(maxLength = 50, description = "Страна", example = "Беларусь")
    @NotBlank(message = "Поле country не равна null, не пустая и не состоит только из пробелов")
    String country,

    @Schema(maxLength = 255, description = "Район", example = "Минский")
    String district,

    @Schema(maxLength = 50, description = "Регион")
    String region,

    @Schema(maxLength = 50, description = "Город", example = "Минск")
    @NotBlank(message = "Поле city не равна null, не пустая и не состоит только из пробелов")
    String city,

    @Schema(maxLength = 100, description = "Улица", example = "Ленина")
    @NotBlank(message = "Поле street не равна null, не пустая и не состоит только из пробелов")
    String street,

    @Schema(maxLength = 20, description = "Номер дома", example = "10")
    @NotBlank(message = "Поле house не равна null, не пустая и не состоит только из пробелов")
    String house,

    @Schema(maxLength = 20, description = "Номер корпуса", example = "10")
    String buildingNumber,

    @Schema(maxLength = 20, description = "Подьезд", example = "5")
    String porch,

    @Schema(maxLength = 20, description = "Номер квартиры", example = "5")
    String flatNumber,

    @Schema(maxLength = 20, description = "Номер комнаты", example = "5")
    String roomNumber,

    @Schema(maxLength = 6, description = "Почтовый индекс")
    String postalCode,

    @Schema(description = "Дата добавления адреса")
    @NotBlank(message = "Поле createdAt не равна null, не пустая и не состоит только из пробелов")
    LocalDateTime createdAt,

    @Schema(description = "Дата обеовления адреса")
    @NotBlank(message = "Поле updatedAt не равна null, не пустая и не состоит только из пробелов")
    LocalDateTime updatedAt
) {

}
