package ru.astondevs.mycare.dto.individual;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import ru.astondevs.mycare.dto.phone.PhoneToCreateDto;
import ru.astondevs.mycare.dto.address.AddressDto;
import ru.astondevs.mycare.enums.GenderType;
;

/**
 * DTO для Individual
 *
 * @author Dmitrii Baltashov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для физ.лица")
public class IndividualToCreateDto implements Serializable {

        @NotNull(message = "Поле individualId не может быть пустым")
        @Schema(description = "id физ.лица")
        private UUID individualId;

        @NotBlank(message = "Поле firstName не может быть пустым")
        @Size(min = 1, max = 40, message = "Длина поля firstname должна быть от 1 до 40 символов")
        @Schema(description = "Имя физ.лица")
        private String firstName;

        @NotBlank(message = "Поле lastName не может быть пустым")
        @Size(min = 1, max = 40, message = "Длина поля lastName должна быть от 1 до 40 символов")
        @Schema(description = "Фамилия физ.лица")
        private String lastName;

        @NotBlank(message = "Поле middleName не может быть пустым")
        @Size(min = 1, max = 40, message = "Длина поля middleName должна быть от 1 до 40 символов")
        @Schema(description = "Отчество физ.лица")
        private String middleName;

        @NotNull(message = "Поле birthday не может быть пустым")
        @Schema(description = "Дата рождения физ.лица")
        private LocalDate birthday;

        @NotNull(message = "Поле gender не может быть пустым")
        @Schema(description = "Пол физ.лица")
        private GenderType gender;

        @NotBlank(message = "Поле email не может быть пустым")
        @Email(message = "Некорректный формат электронной почты")
        @Size(max = 130, message = "Длина поля email должна быть не более 130 символов")
        @Schema(description = "Электронная почта физ.лица")
        private String email;

        @NotBlank(message = "Поле series не может быть пустым")
        @Size(min = 10, max = 10, message = "Длина поля series должна быть 10 символов")
        @Schema(description = "Серия паспорта физ.лица")
        private String series;

        @NotBlank(message = "Поле number не может быть пустым")
        @Size(min = 10, max = 10, message = "Длина поля number должна быть 10 символов")
        @Schema(description = "Номер паспорта физ.лица")
        private String number;

        @NotBlank(message = "Поле issuedBy не может быть пустым")
        @Size(max = 100, message = "Длина поля number не должна превышать 100 символов")
        @Schema(description = "Кем выдан паспорт физ.лица")
        private String issuedBy;

        @NotNull(message = "Поле issueDate не может быть пустым")
        @Schema(description = "Дата выдачи паспорта физ.лица")
        private LocalDate issueDate;

        @NotNull(message = "Поле validUntil не может быть пустым")
        @Schema(description = "Дата окончания срока действия паспорта физ.лица")
        private LocalDate validUntil;

        @NotNull(message = "Поле registrationDate не может быть пустым")
        @Schema(description = "Дата регистрации физ.лица")
        private LocalDateTime registrationDate;

        @Schema(description = "Возможность отправки отзывов")
        private boolean isFeedbackAllowed;

        @Valid
        @NotNull(message = "Поле address не может быть пустым")
        @Schema(description = "Адрес компании")
        private AddressDto address;

        @Valid
        @NotNull(message = "Поле phone не может быть пустым")
        @Schema(description = "Телефон физ.лица")
        private PhoneToCreateDto phone;
}
