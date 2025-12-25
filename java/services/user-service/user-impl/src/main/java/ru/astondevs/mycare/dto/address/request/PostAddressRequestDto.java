package ru.astondevs.mycare.dto.address.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

@Schema(description = "Информация для адреса")
@Builder
public record PostAddressRequestDto(
    @Schema(minLength = 1, maxLength = 50, description = "Страна", example = "Беларусь")
    @NotBlank(message = "Поле country не равно null, не пустое и не состоит только из пробелов")
    @Pattern(regexp = "^[А-ЯЁ][а-яё\\S]{0,29}$", message = "Название страны должно быть на кириллице")
    String country,

    @Schema(maxLength = 255, description = "Область", example = "Московская область")
    @NotBlank(message = "Поле region не равно null, не пустое и не состоит только из пробелов")
    @Pattern(regexp = "^[А-ЯЁ][а-яё\\s-]{0,29}$", message = "Название области должно быть на кириллице")
    String region,

    @Schema(maxLength = 50, description = "Город", example = "Минск")
    @NotBlank(message = "Поле city не равно null, не пустое и не состоит только из пробелов")
    @Pattern(regexp = "^[А-ЯЁ][а-яё\\S]{0,29}$", message = "Название города должно быть на кириллице")
    String city,

    @Schema(maxLength = 255, description = "Район проживания", example = "Центральный район")
    @NotBlank(message = "Поле district не равно null, не пустое и не состоит только из пробелов")
    @Pattern(regexp = "^[А-ЯЁ][а-яё\\s-]{0,29}$", message = "Название района должно быть на кириллице")
    String district,

    @Schema(maxLength = 100, description = "Улица", example = "Ленина")
    @NotBlank(message = "Поле street не равно null, не пустое и не состоит только из пробелов")
    @Pattern(regexp = "^[А-ЯЁ][а-яё\\S]{0,29}$", message = "Название улицы должно быть на кириллице")
    String street,

    @Schema(maxLength = 20, description = "Номер дома", example = "10")
    @NotBlank(message = "Поле house не равно null, не пустое и не состоит только из пробелов")
    String house,

    @Schema(maxLength = 50, description = "Подьезд", example = "5")
    @NotBlank(message = "Поле porch не равно null, не пустое и не состоит только из пробелов")
    String porch,

    @Schema(description = "Квартира", example = "10")
    @Min(value = 1, message = "Поле apartment не равно null")
    Integer apartment
) {

}
