package ru.astondevs.mycare.dto.authority;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.enums.AuthorityDocumentType;
import ru.astondevs.mycare.model.entity.PersonForContact;;

/**
 * DTO для Authority
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Сущность для полномочий")
public class AuthorityDto implements Serializable {

    @NotNull(message = "Тип документа-основания не может быть пустым.")
    @Schema(description = "Тип документа-основания")
    private AuthorityDocumentType type;

    @NotNull(message = "Дата начала действия документа не может быть пустым.")
    @Schema(description = "Дата начала действия документа")
    private LocalDate startDate;

    @NotNull(message = "Дата окончания действия документа не может быть пустым.")
    @Schema(description = "Дата окончания действия документа")
    private LocalDate expirationDate;

    @NotBlank(message = "Номер документа-основания не может быть пустым.")
    @Schema(description = "Номер документа-основания")
    private String number;

    @NotNull(message = "Лицо для контакта не может быть пустым.")
    @Schema(description = "Лицо для контакта")
    private PersonForContact personForContact;
}
