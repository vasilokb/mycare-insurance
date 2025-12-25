package ru.astondevs.mycare.dto.company;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record UpdateCompanyRequestDto(
    @Schema(maxLength = 255, description = "Наименование компании", example = "ООО \"Рога и Копыта\"")
    @NotBlank(message = "Поле name не равно null, не пустое и не состоит только из пробелов")
    String name,

    @Schema(maxLength = 255, description = "Короткое наименование компании ", example = "Рога и Копыта")
    @NotBlank(message = "Поле shortName не равно null, не пустое и не состоит только из пробелов")
    String shortName,

    @Schema(maxLength = 12, description = "ИНН", example = "123123123123")
    @NotBlank(message = "Поле inn не равна null, не пустое и не состоит только из пробелов")
    String inn,

    @Schema(maxLength = 15, description = "Государственный регистрационный номер", example = "123123123123123")
    @NotBlank(message = "Поле ogrn не равно null, не пустое и не состоит только из пробелов")
    String ogrn,

    @Schema(maxLength = 9, description = "КПП", example = "123123123")
    @NotBlank(message = "Поле kpp не равно null, не пустое и не состоит только из пробелов")
    String kpp,

    @Schema(maxLength = 25, description = "Данные банка", example = "данные")
    @NotBlank(message = "Поле bank не равно null, не пустое и не состоит только из пробелов")
    String bank,

    @Schema(maxLength = 255, description = "Номер счета", example = "123123123")
    @NotBlank(message = "Поле billNumber не равно null, не пустое и не состоит только из пробелов")
    String billNumber
) {

}
