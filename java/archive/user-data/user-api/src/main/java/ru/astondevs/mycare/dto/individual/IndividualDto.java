package ru.astondevs.mycare.dto.individual;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import ru.astondevs.mycare.dto.individual.archive.IndividualArchiveDto;
import ru.astondevs.mycare.enums.GenderType;

/**
 * DTO для Individual
 *
 * @author Artem Kondratovich
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для физ.лица")
public class IndividualDto implements Serializable {

    @NotNull(message = "Поле individualId не может быть пустым")
    @Schema(description = "id физ.лица")
    private UUID individualId;

    @Size(min = 1, max = 40, message = "Длина поля firstname должна быть от 1 до 40 символов")
    @Schema(description = "Имя физ.лица")
    private String firstName;

    @Size(min = 1, max = 40, message = "Длина поля lastName должна быть от 1 до 40 символов")
    @Schema(description = "Фамилия физ.лица")
    private String lastName;

    @Size(min = 1, max = 40, message = "Длина поля middleName должна быть от 1 до 40 символов")
    @Schema(description = "Отчество физ.лица")
    private String middleName;

    @Schema(description = "Дата рождения физ.лица")
    private LocalDate birthday;

    @Schema(description = "Пол физ.лица")
    private GenderType gender;

    @NotBlank(message = "Поле email не может быть пустым")
    @Email(message = "Некорректный формат электронной почты")
    @Size(max = 130, message = "Длина поля email должна быть не более 130 символов")
    @Schema(description = "Электронная почта физ.лица")
    private String email;

    @Size(min = 10, max = 10, message = "Длина поля series должна быть 10 символов")
    @Schema(description = "Серия паспорта физ.лица")
    private String series;

    @Size(min = 10, max = 10, message = "Длина поля number должна быть 10 символов")
    @Schema(description = "Номер паспорта физ.лица")
    private String number;

    @Size(max = 100, message = "Длина поля number не должна превышать 100 символов")
    @Schema(description = "Кем выдан паспорт физ.лица")
    private String issuedBy;

    @Schema(description = "Дата выдачи паспорта физ.лица")
    private LocalDate issueDate;

    @Schema(description = "Дата окончания срока действия паспорта физ.лица")
    private LocalDate validUntil;

    @Schema(description = "Дата регистрации физ.лица")
    private LocalDateTime registrationDate;

    @JsonProperty("isFeedbackAllowed")
    @Schema(description = "Возможность отправки отзывов")
    private boolean isFeedbackAllowed;

    @Schema(description = "Архив документов физ. лица")
    private List<IndividualArchiveDto> individualArchives;
}
