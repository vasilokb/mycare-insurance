package ru.astondevs.mycare.dto.auth.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import lombok.Builder;
import ru.astondevs.mycare.validation.annotation.MinAge;
import ru.astondevs.mycare.validation.annotation.MinDate;
import ru.astondevs.mycare.model.enums.UserType;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.validation.annotation.AllowedRoles;

@Builder
@Schema(description = "Информация для регистрации сотрудника")
public record RegisterEmployeeRequestDto(
    @Schema(description = "Почта(Логин)", type = "string", format = "email",
        maxLength = 255, minLength = 5)
    @NotNull(message = "Поле не должно быть пустым")
    @Email(regexp = ConstantsUtil.EMAIL_PATTERN, message = "Неверный формат email")
    String email,

    @Schema(description = "Пароль", type = "string",
        pattern = ConstantsUtil.PASSWORD_PATTERN,
        minLength = 8,
        maxLength = 50)
    @NotNull(message = "Поле пароль не должно быть пустым")
    @Pattern(regexp = ConstantsUtil.PASSWORD_PATTERN, message = "Пароль имеет не верный формат")
    String password,

    @Schema(description = "Номер телефона", pattern = "\\+7\\d{10}")
    @NotBlank(message = "Номер телефона не может быть пустым")
    @Pattern(regexp = "\\+7\\d{10}", message = "Телефон имеет не верный формат")
    String phone,

    @Schema(description = "Роль пользователя", example = "EMPLOYEE")
    @AllowedRoles({
        UserType.MODERATOR, UserType.EMPLOYEE})
    UserType userType,

    @Schema(description = "Имя", type = "string",
        pattern = "^[А-Я][а-я]{0,29}$", minLength = 1, maxLength = 30, defaultValue = "Иван")
    @NotBlank(message = "Имя не может быть пустым")
    @Pattern(regexp = "^[А-Я][а-я]{0,29}$", message = "Имя должно быть написано кириллицей")
    String firstName,

    @Schema(description = "Фамилия", type = "string",
        pattern = "^[А-Я][а-я]{0,29}$", minLength = 1, maxLength = 30, defaultValue = "Иванов")
    @NotBlank(message = "Фамилия не может быть пустой")
    @Pattern(regexp = "^[А-Я][а-я]{0,29}$", message = "Фамилия должна быть написана кириллицей")
    String lastName,

    @Schema(description = "Отчество", type = "string",
        pattern = "^[А-Я][а-я]{0,29}$", minLength = 1, maxLength = 30, defaultValue = "Иванович")
    @Pattern(regexp = "^[А-Я][а-я]{0,29}$", message = "Отчество должно быть написано кириллицей")
    String middleName,

    @Schema(description = "Дата рождения", type = "string", format = "date")
    @NotNull(message = "Дата рождения не может быть пустой")
    @MinAge(value = 18, message = "Сотрудник должен быть не моложе 18 лет")
    @MinDate(minDate = "1900-01-01", message = "Дата рождения не может быть раньше 01.01.1900")
    LocalDate birthDate,

    @Schema(description = "Название отдела, где работает сотрудник")
    @NotNull(message = "поле отдел не может быть пустым")
    String department,

    @Schema(description = "Название должности сотрудника")
    @NotNull(message = "поле должность не может быть пустым")
    String position) {

}
