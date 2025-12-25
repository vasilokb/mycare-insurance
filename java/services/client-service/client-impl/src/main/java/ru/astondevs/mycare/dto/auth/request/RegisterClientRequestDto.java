package ru.astondevs.mycare.dto.auth.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import ru.astondevs.mycare.model.enums.Gender;
import ru.astondevs.mycare.util.ConstantsUtil;
import ru.astondevs.mycare.validation.annotation.MinDate;

@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@Schema(description = "Информация для регистрации")
public class RegisterClientRequestDto implements Serializable {
	
	@Schema(description = "Почта", type = "string", format = "email",
		maxLength = 128, minLength = 5)
	@NotBlank(message = "Почта не может быть пустой")
	@Email(regexp = ConstantsUtil.EMAIL_PATTERN, message = "Неверный формат email")
	private String email;
	
	@Schema(description = "Пароль",
		type = "string",
		pattern = ConstantsUtil.PASSWORD_PATTERN,
		minLength = 8,
		maxLength = 50)
	@NotBlank(message = "Пароль не может быть пустым")
	@Pattern(regexp = ConstantsUtil.PASSWORD_PATTERN, message = "Пароль имеет не верный формат")
	private String password;
	
	@Schema(description = "Снилс",
		type = "string",
		minLength = 8,
		maxLength = 11)
	@NotBlank(message = "Снилс не может быть пустым")
	private String snils;
	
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
	
	@Schema(description = "Номер телефона", pattern = "\\+7\\d{10}")
	@NotBlank(message = "Номер телефона не моет быть пустым")
	@Pattern(regexp = "\\+7\\d{10}", message = "Телефон имеет не верный формат")
	private String phone;
	
	@Schema(description = "Дата рождения", type = "string", format = "date")
	@NotNull(message = "Дата рождения не может быть пустой")
	@Past(message = "Дата рождения должна быть в прошлом")
	@MinDate(minDate = "1900-01-01", message = "Дата рождения не может быть раньше 01.01.1900")
	private LocalDate birthDate;
	
	@Schema(description = "Пол", allowableValues = {"MALE", "FEMALE"})
	@NotNull(message = "Пол не может быть пустой")
	private Gender gender;
}
