package ru.astondevs.mycare.dto.person;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO для обновления PersonForContact
 */
public record PersonForContactUpdateDto(

    @NotBlank(message = "Имя контактного лица не может быть пустым")
    String firstName,

    @NotBlank(message = "Фамилия контактного лица не может быть пустым")
    String lastName,

    @NotBlank(message = "Отчество контактного лица не может быть пустым")
    String middleName,

    @NotBlank(message = "Должность контактного лица не может быть пустым")
    String position,

    @NotNull(message = "Дата регистрации контактного лица не может быть пустым")
    LocalDateTime registrationDate,

    boolean isSigningAllowed,

    boolean isBlocked,

    @NotBlank(message = "Поле series не может быть пустым")
    @Size(min = 10, max = 10, message = "Длина поля series должна быть 10 символов")
    String series,

    @NotBlank(message = "Поле number не может быть пустым")
    @Size(min = 10, max = 10, message = "Длина поля number должна быть 10 символов")
    String number,

    @NotBlank(message = "Поле issuedBy не может быть пустым")
    @Size(max = 100, message = "Длина поля number не должна превышать 100 символов")
    String issuedBy,

    @NotNull(message = "Поле issueDate не может быть пустым")
    LocalDate issueDate,

    @NotNull(message = "Поле validUntil не может быть пустым")
    LocalDate validUntil,

    @NotNull(message = "Поле birthday не может быть пустым")
    LocalDate birthday
) {

}
