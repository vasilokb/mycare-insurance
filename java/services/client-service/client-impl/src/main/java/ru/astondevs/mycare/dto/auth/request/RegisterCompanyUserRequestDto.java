package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class RegisterCompanyUserRequestDto extends RegisterClientRequestDto {
    @Schema(description = "ИНН", type = "string",
        pattern = "^[0-9]{10,12}$", minLength = 10, maxLength = 12, defaultValue = "1111111111")
    @Pattern(regexp = "^[0-9]{10,12}$", message = "Не верный формат ИНН")
    @NotBlank(message = "ИНН не может быть пустой")
    private String inn;

    @Schema(description = "Название компании", type = "string",
        pattern = "^[А-Яа-яЁё\\s\"«»()0-9.,-]{2,100}$", minLength = 2, maxLength = 100, defaultValue = "Name")
    @NotBlank(message = "Название компании не может быть пустым")
    @Pattern(
        regexp = "^[А-Яа-яЁё\\s\"«»()0-9.,-]{2,100}$",
        message = "Название компании должно быть написано кириллицей"
    )
    private String companyName;

}
