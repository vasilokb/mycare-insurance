package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import ru.astondevs.mycare.model.enums.NumberType;

/**
 * DTO-запрос для обновления контактной информации сотрудника. Содержит рабочие и личные контакты, а
 * также предпочтительный способ связи.
 *
 * @param email            Личная электронная почта (обязательное поле)
 * @param workEmail        Рабочая электронная почта (обязательное поле)
 * @param personalPhone    Личный телефон (необязательное поле)
 * @param workPhone        Рабочий телефон (необязательное поле)
 * @param emergencyPhone   Телефон для экстренных случаев (необязательное поле)
 * @param preferredContact Предпочтительный способ связи (обязательное поле)
 * @param officeNumber     Номер офиса (обязательное поле)
 */
public record EmployeeContactInfoUpdateRequestDto(
    @NotBlank @Email String email,
    @NotBlank @Email String workEmail,
    @Pattern(regexp = "^\\+\\d{10,15}$") String personalPhone,
    @Pattern(regexp = "^\\+\\d{10,15}$") String workPhone,
    @Pattern(regexp = "^\\+\\d{10,15}$") String emergencyPhone,
    NumberType preferredContact,
    @NotBlank @Size(max = 10) String officeNumber
) {

}
