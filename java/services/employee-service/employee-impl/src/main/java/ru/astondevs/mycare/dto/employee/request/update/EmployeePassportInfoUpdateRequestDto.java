package ru.astondevs.mycare.dto.employee.request.update;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import ru.astondevs.mycare.util.validation.NotBeforeYear;

/**
 * DTO для запроса на обновление информации о паспорте сотрудника. Этот record содержит поля,
 * необходимые для обновления данных паспорта, включая серию, номер, код подразделения, наименование
 * подразделения и дату выдачи.
 */
public record EmployeePassportInfoUpdateRequestDto(

    @NotBlank(message = "Серия паспорта не может быть пустой")
    @Pattern(regexp = "\\d{4}", message = "Серия паспорта должна состоять ровно из 4 цифр")
    String series,

    @NotBlank(message = "Номер паспорта не может быть пустым")
    @Pattern(regexp = "\\d{6}", message = "Номер паспорта должен состоять ровно из 6 цифр")
    String number,

    @NotNull(message = "Код подразделения обязателен для заполнения")
    @Pattern(
        regexp = "\\d{3}-\\d{3}",
        message = "Код подразделения должен быть в формате XXX-XXX (например, 665-777)"
    )
    String departmentCode,

    @NotBlank(message = "Наименование подразделения обязателен для заполнения")
    @Size(min = 3, max = 255)
    String department,

    @NotNull(message = "Дата выдачи паспорта обязательна")
    @PastOrPresent(message = "Дата выдачи паспорта не может быть в будущем")
    @NotBeforeYear(year = 1991, message = "Дата выдачи паспорта не может быть раньше 1991 года")
    LocalDate issueDate
) {

}
