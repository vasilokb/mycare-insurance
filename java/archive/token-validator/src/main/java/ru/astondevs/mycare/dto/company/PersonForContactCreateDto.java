package ru.astondevs.mycare.dto.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO для {@linkplain PersonForContact}
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonForContactCreateDto implements Serializable {

    @NotBlank(message = "имя физ.лица не может быть пустым")
    private String firstName;

    @NotBlank(message = "Фамилия физ.лица не может быть пустым")
    private String lastName;

    @NotBlank(message = "Отчество физ.лица не может быть пустым")
    private String middleName;

    @NotBlank(message = "Должность уполномоченного лица не может быть пустым")
    private String position;

    @NotBlank(message = "Поле series не может быть пустым")
    @Size(min = 10, max = 10, message = "Длина поля series должна быть 10 символов")
    private String series;

    @NotBlank(message = "Поле number не может быть пустым")
    @Size(min = 10, max = 10, message = "Длина поля number должна быть 10 символов")
    private String number;

    @NotBlank(message = "Поле issuedBy не может быть пустым")
    @Size(max = 100, message = "Длина поля number не должна превышать 100 символов")
    private String issuedBy;

    @NotNull(message = "Поле issueDate не может быть пустым")
    private LocalDate issueDate;

    @NotNull(message = "Поле validUntil не может быть пустым")
    private LocalDate validUntil;

    @NotNull(message = "Поле birthday не может быть пустым")
    private LocalDate birthday;

    @NotNull(message = "Дата регистрации уполномоченного лица не может быть пустым")
    private LocalDateTime registrationDate;

    private boolean isSigningAllowed;

    private boolean isBlocked;
}
