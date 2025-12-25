package ru.astondevs.mycare.dto.client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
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
import ru.astondevs.mycare.enums.GenderType;

/**
 * DTO для Client
 *
 * @author Filipp Stavcev
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для застрахованного клиента")
public class ClientDto implements Serializable {

    @Schema(description = "UUID застрахованного клиента")
    private UUID clientId;

    @NotBlank(message = "Имя не может быть пустым")
    @Size(max = 40, message = "Длина имени не может превышать 40 символов")
    @Schema(description = "Имя клиента")
    private String firstName;

    @NotBlank(message = "Фамилия не может быть пустой")
    @Size(max = 40, message = "Длина фамилии не может превышать 40 символов")
    @Schema(description = "Фамилия клиента")
    private String lastName;

    @Size(max = 40, message = "Длина отчества не может превышать 40 символов")
    @Schema(description = "Отчество клиента")
    private String middleName;

    @NotBlank(message = "Серия пасспорта не может быть пустой")
    @Size(max = 4, message = "Длина серии пасспортра не может превышать 4 символов")
    @Schema(description = "Серия пасспорта")
    private String series;

    @NotBlank(message = "Номер пасспорта не может быть пустой")
    @Size(max = 6, message = "Длина номера пасспортра не может превышать 6 символов")
    @Schema(description = "Номер пасспорта")
    private String number;

    @NotBlank(message = "Орган, выдавший пасспорт не может быть пустой")
    @Size(max = 100, message = "Орган, выдавший пасспорт не может превышать 100 символов")
    @Schema(description = "Кем выдан пасспорт")
    private String issuedBy;

    @NotNull(message = "Дата выдачи пасспорта не может быть пустой")
    @Schema(description = "Дата выдачи пасспорта")
    private LocalDate issueDate;

    @NotNull(message = "Поле gender не может быть пустым")
    @Schema(description = "Пол клиента")
    private GenderType gender;

    @NotNull(message = "Дата рождения не может быть пустой")
    @Schema(description = "Дата рождения клиента")
    private LocalDate birthday;

    @NotBlank(message = "Email не может быть пустой")
    @Size(max = 130, message = "Email не может превышать 130 символов")
    @Email(message = "Введен некорректный Email")
    @Schema(description = "Адрес электронной почты")
    private String email;

    @NotNull(message = "Дата регистрации не может быть пустой")
    @Schema(description = "Дата регистрации клиента")
    private LocalDateTime registrationDate;
}
