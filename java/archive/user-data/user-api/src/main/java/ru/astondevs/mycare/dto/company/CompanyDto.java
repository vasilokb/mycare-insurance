package ru.astondevs.mycare.dto.company;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import io.swagger.v3.oas.annotations.media.Schema;
import ru.astondevs.mycare.dto.address.AddressCreateDto;
import ru.astondevs.mycare.dto.authority.AuthorityCreateDto;
import ru.astondevs.mycare.dto.phone.PhoneCreateDto;
import ru.astondevs.mycare.model.entity.PersonForContact;

/**
 * DTO for Company
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность компании")
public class CompanyDto implements Serializable {

    @NotNull(message = "Поле companyId не может быть пустым")
    @Schema(description = "id компании")
    private UUID companyId;

    @NotBlank(message = "Поле fullName не может быть пустым")
    @Size(min = 1, max = 255, message = "Длина поля fullName должна быть от 1 до 255 символов")
    @Schema(description = "Полное наименование компании")
    private String fullName;

    @NotBlank(message = "Поле shortName не может быть пустым")
    @Size(min = 1, max = 255, message = "Длина поля shortName должна быть от 1 до 255 символов")
    @Schema(description = "Сокращенное наименование компании")
    private String shortName;

    @NotBlank(message = "Поле inn не может быть пустым")
    @Size(min = 12, max = 12, message = "Длина поля inn должна быть 12 символов")
    @Schema(description = "ИНН")
    private String inn;

    @Size(max = 15, message = "Длина поля ogrn должна быть не более 15 символов")
    @Schema(description = "ОГРН")
    private String ogrn;

    @Size(max = 9, message = "Длина поля kpp должна быть не более 9 символов")
    @Schema(description = "КПП")
    private String kpp;

    @NotBlank(message = "Поле bank не может быть пустым")
    @Size(max = 100, message = "Длина поля bank должна быть не более 100 символов")
    @Schema(description = "Банк")
    private String bank;

    @NotBlank(message = "Поле paymentAccount не может быть пустым")
    @Size(max = 20, message = "Длина поля paymentAccount должна быть не более 20 символов")
    @Schema(description = "Номер счета в банке")
    private String paymentAccount;

    @NotBlank(message = "Поле email не может быть пустым")
    @Email(message = "Некорректный формат электронной почты")
    @Schema(description = "Адрес электронной почты")
    private String email;

    @NotNull(message = "Поле registrationDate не может быть пустым")
    @Schema(description = "Дата регистрации")
    private LocalDateTime registrationDate;

    @NotNull(message = "Поле isFeedbackAllowed не может быть пустым")
    @Schema(description = "Возможность отправки отзывов")
    @JsonProperty("isFeedbackAllowed")
    private boolean isFeedbackAllowed;

    @Valid
    @NotNull(message = "Поле personForContact не может быть пустым.")
    @Schema(description = "Лицо для контакта")
    private PersonForContact personForContact;

    @Valid
    @NotNull(message = "Поле authority не может быть пустым.")
    @Schema(description = "Документ-основание")
    private AuthorityCreateDto authority;

    @Valid
    @NotNull(message = "Поле address не может быть пустым.")
    @Schema(description = "Адрес компании")
    private AddressCreateDto address;

    @Valid
    @NotNull(message = "Поле phone не может быть пустым.")
    @Schema(description = "Телефон компании")
    private PhoneCreateDto phone;
}
