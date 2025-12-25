package ru.astondevs.mycare.dto.person;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.Company;

/**
 * DTO для PersonForContact
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для контактного лица")
public class PersonForContactDto implements Serializable {

    @NotNull(message = "UUID уполномоченного лица не может быть пустым")
    @Schema(description = "id контактного лица")
    private UUID personForContactId;

    @NotBlank(message = "имя физ.лица не может быть пустым")
    @Schema(description = "Имя контактного лица")
    private String firstName;

    @NotBlank(message = "Фамилия физ.лица не может быть пустым")
    @Schema(description = "Фамилия контактного лица")
    private String lastName;

    @NotBlank(message = "Отчество физ.лица не может быть пустым")
    @Schema(description = "Отчество контактного лица")
    private String middleName;

    @NotBlank(message = "Должность уполномоченного лица не может быть пустым")
    @Schema(description = "Должность контактного лица")
    private String position;

    @NotNull(message = "Дата регистрации уполномоченного лица не может быть пустым")
    @Schema(description = "Дата регистрации контактного лица")
    private LocalDateTime registrationDate;

    @Schema(description = "Статус прав для подписи контактного лица")
    private boolean isSigningAllowed;

    @Schema(description = "Статус блокировки контактного лица")
    private boolean isBlocked;

    @NotBlank(message = "Поле series не может быть пустым")
    @Size(min = 10, max = 10, message = "Длина поля series должна быть 10 символов")
    @Schema(description = "Серия паспорта уполномоченного лица")
    private String series;

    @NotBlank(message = "Поле number не может быть пустым")
    @Size(min = 10, max = 10, message = "Длина поля number должна быть 10 символов")
    @Schema(description = "Номер паспорта уполномоченного лица")
    private String number;

    @NotBlank(message = "Поле issuedBy не может быть пустым")
    @Size(max = 100, message = "Длина поля number не должна превышать 100 символов")
    @Schema(description = "Кем выдан паспорт уполномоченного лица")
    private String issuedBy;

    @NotNull(message = "Поле issueDate не может быть пустым")
    @Schema(description = "Дата выдачи паспорта уполномоченного лица")
    private LocalDate issueDate;

    @NotNull(message = "Поле validUntil не может быть пустым")
    @Schema(description = "Дата окончания срока действия паспорта уполномоченного лица")
    private LocalDate validUntil;

    @NotNull(message = "Поле birthday не может быть пустым")
    @Schema(description = "День рождения уполномоченного лица")
    private LocalDate birthday;

    @NotNull(message = "Компания, с которой связано уполномоченное лицо не может быть пустым")
    @Schema(description = "Компания, связанная с контактным лицом")
    private Company company;
}
