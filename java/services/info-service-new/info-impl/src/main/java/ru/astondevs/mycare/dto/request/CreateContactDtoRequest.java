package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO для создания контакта
 *
 * @author AlexeyRbnk
 */
public record CreateContactDtoRequest(
    @NotBlank(message = "Имя обязательно")
    @Schema(defaultValue = "Tom", description = "Default firstName")
    String firstName,

    @NotBlank(message = "Фамилия обязательна")
    @Schema(defaultValue = "Cat", description = "Default lastName")
    String lastName,

    @NotBlank(message = "email обязателен")
    @Email(message = "email в формате name@mail.com")
    @Schema(defaultValue = "name@mail.com", description = "Default email")
    String email,

    @NotBlank(message = "номер телефона обязателен")
    @Schema(defaultValue = "+3751231230", description = "Default phoneNumber")
    String phoneNumber,

    @NotBlank(message = "телеграм обязателен (если отсутствует, укажите '-')")
    @Schema(defaultValue = "@telegram", description = "Default telegram")
    String telegram
) {

}
