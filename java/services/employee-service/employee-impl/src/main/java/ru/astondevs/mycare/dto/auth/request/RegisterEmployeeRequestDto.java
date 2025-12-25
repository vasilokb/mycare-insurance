package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.model.enums.Component;
import ru.astondevs.mycare.model.enums.EmployeeRole;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.model.enums.OperatingMode;
import ru.astondevs.mycare.model.enums.Status;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.util.annotation.MinAge;
import ru.astondevs.mycare.util.annotation.MinDate;

@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@Schema(description = "Информация для регистрации")
public class RegisterEmployeeRequestDto implements Serializable {

    @Schema(description = "Личная почта", type = "string", format = "email",
        maxLength = 128, minLength = 5)
    @NotBlank(message = "Почта не может быть пустой")
    @Email(regexp = ConstantsUtil.EMAIL_PATTERN, message = "Неверный формат email")
    private String email;

    @Schema(description = "Корпоративная почта", type = "string", format = "email",
        maxLength = 128, minLength = 5)
    @NotBlank(message = "Почта не может быть пустой")
    @Email(regexp = ConstantsUtil.EMAIL_PATTERN, message = "Неверный формат email")
    private String workEmail;

    @Schema(description = "Пароль",
        type = "string",
        pattern = ConstantsUtil.PASSWORD_PATTERN,
        minLength = 8,
        maxLength = 50)
    @NotBlank(message = "Пароль не может быть пустым")
    @Pattern(regexp = ConstantsUtil.PASSWORD_PATTERN, message = "Пароль имеет не верный формат")
    private String password;

    @Schema(description = "Имя", type = "string",
        pattern = "^[А-Я][а-я]{0,29}$", minLength = 1, maxLength = 30, defaultValue = "Иван")
    @NotBlank(message = "Имя не может быть пустым")
    @Pattern(regexp = "^[А-Я][а-я]{0,29}$", message = "Имя должно быть написано кириллицей")
    private String firstName;

    @Schema(description = "Фамилия", type = "string",
        pattern = "^[А-Я][а-я]{0,29}$", minLength = 1, maxLength = 30, defaultValue = "Иванов")
    @NotBlank(message = "Фамилия не может быть пустой")
    @Pattern(regexp = "^[А-Я][а-я]{0,29}$", message = "Фамилия должна быть написана кириллицей")
    private String lastName;

    @Schema(description = "Отчество", type = "string",
        pattern = "^[А-Я][а-я]{0,29}$", minLength = 1, maxLength = 30, defaultValue = "Иванович")
    @Pattern(regexp = "^[А-Я][а-я]{0,29}$", message = "Отчество должно быть написано кириллицей")
    private String middleName;

    @Schema(description = "Дата рождения", type = "string", format = "date")
    @NotNull(message = "Дата рождения не может быть пустой")
    @Past(message = "Дата рождения должна быть в прошлом")
    @MinDate(minDate = "1900-01-01", message = "Дата рождения не может быть раньше 01.01.1900")
    @MinAge(value = 18, message = "Сотрудник должен быть не моложе 18 лет ")
    private LocalDate birthDate;

    @Schema(description = "Пол", allowableValues = {"MALE", "FEMALE"})
    @NotNull(message = "Пол не может быть пустой")
    private Gender gender;

    @Schema(description = "Роль сотрудника")
    @NotNull(message = "Роль не может быть пустой")
    private EmployeeRole employeeRole;

    @Schema(description = "ID менеджера (если есть)")
    private UUID managerId;

    @Schema(description = "Компонент (подсистема)", allowableValues = {"INSURANCE", "BANK"})
    @NotNull(message = "Компонент не может быть пустым")
    private Component component;

    @Schema(description = "Должность", example = "Страховой специалист")
    @NotBlank(message = "Должность не может быть пустой")
    private String position;

    @Schema(description = "ID отдела")
    @NotNull(message = "Отдел не может быть пустым")
    private UUID departmentId;

    @Schema(description = "Статус сотрудника", defaultValue = "ACTIVE")
    private Status status = Status.ACTIVE;

    @Schema(description = "Режим работы")
    @NotNull(message = "Режим работы не может быть пустым")
    private OperatingMode operatingMode;

    @Schema(description = "Номер телефона", type = "string", example = "+79001234567")
    @NotBlank(message = "Номер телефона не может быть пустым")
    @Pattern(regexp = "^\\+7\\d{10}$", message = "Неверный формат телефона")
    private String phoneNumber;
}
