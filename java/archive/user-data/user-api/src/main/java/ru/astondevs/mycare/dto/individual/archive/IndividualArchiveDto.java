package ru.astondevs.mycare.dto.individual.archive;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO для IndividualArchive
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для архивных данных физ.лица")
public class IndividualArchiveDto implements Serializable {

    @NotNull(message = "UUID физ.лица не может быть пустым")
    @Schema(description = "UUID физ.лица")
    private UUID individualId;

    @NotBlank(message = "Имя физ.лица не может быть пустым")
    @Size(max = 40, message = "Длина имени физ.лица не может превышать 40 символов")
    @Schema(description = "Имя физ.лица")
    private String firstName;

    @NotBlank(message = "Фамилия физ.лица не может быть пустым")
    @Size(max = 40, message = "Длина фамилии физ.лица не может превышать 40 символов")
    @Schema(description = "Фамилия физ.лица")
    private String lastName;

    @NotBlank(message = "Отчество физ.лица не может быть пустым")
    @Size(max = 40, message = "Длина отчества физ.лица не может превышать 40 символов")
    @Schema(description = "Отчество физ.лица")
    private String middleName;

    @NotBlank(message = "Серия паспорта физ.лица не может быть пустым")
    @Size(max = 10, message = "Длина серии паспорта физ.лица не может превышать 10 символов")
    @Schema(description = "Серия паспорта физ.лица")
    private String series;

    @NotBlank(message = "Номер паспорта физ.лица не может быть пустым.")
    @Size(max = 10, message = "Длина номера паспорта физ.лица не может превышать 10 символов")
    @Schema(description = "Номер паспорта физ.лица")
    private String number;

    @NotBlank(message = "Кем выдан паспорт физ.лица не может быть пустым")
    @Size(max = 100, message = "Длина кем выдан паспорт физ.лица не может превышать 100 символов")
    @Schema(description = "Кем выдан паспорт физ.лица")
    private String issuedBy;

    @NotNull(message = "Дата выдачи паспорта физ.лица не может быть пустым")
    @Schema(description = "Дата выдачи паспорта физ.лица")
    private LocalDate issueDate;

    @Schema(description = "Дата переноса документа в архив")
    private Instant deactivationDate;

    @NotNull(message = "Срок действия документа не может быть пустым")
    @Schema(description = "Дата окончания срока действия документа")
    private LocalDate validUntil;
}
