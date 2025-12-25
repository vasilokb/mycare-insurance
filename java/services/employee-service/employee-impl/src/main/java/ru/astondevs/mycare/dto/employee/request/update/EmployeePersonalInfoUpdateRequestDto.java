package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.OperatingMode;
import ru.astondevs.mycare.util.validation.NotBeforeYear;

/**
 * DTO для обновления персональной информации сотрудника.
 * Содержит базовые персональные данные и режим работы.
 */
public record EmployeePersonalInfoUpdateRequestDto(

    @NotBlank(message = "Имя не может быть пустым")
    @Size(max = 40, message = "Имя не должно превышать 40 символов")
    @Pattern(
        regexp = "^[А-Яа-яёЁ\\-\\s]+$",
        message = "Имя может содержать только кириллические буквы, пробелы и дефис"
    )
    String firstName,

    @NotBlank(message = "Фамилия не может быть пустой")
    @Size(max = 40, message = "Фамилия не должна превышать 40 символов")
    @Pattern(
        regexp = "^[А-Яа-яёЁ\\-\\s]+$",
        message = "Фамилия может содержать только кириллические буквы, пробелы и дефис"
    )
    String lastName,

    @Size(max = 40, message = "Отчество не должно превышать 40 символов")
    @Pattern(
        regexp = "^[А-Яа-яёЁ\\-\\s]*$",
        message = "Отчество может содержать только кириллические буквы, пробелы и дефис"
    )
    String middleName,

    @NotNull(message = "Дата рождения обязательна")
    @Past(message = "Дата рождения должна быть в прошлом")
    @NotBeforeYear(year = 1909, message = "Дата рождения не может быть раньше 1909 года")
    LocalDate birthDate,

    @NotNull(message = "Пол обязателен для заполнения")
    Gender gender,

    @NotNull(message = "Режим работы обязателен для заполнения")
    OperatingMode operatingMode
) {}
