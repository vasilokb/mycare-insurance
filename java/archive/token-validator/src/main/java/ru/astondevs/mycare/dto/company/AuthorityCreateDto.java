package ru.astondevs.mycare.dto.company;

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

/**
 * DTO для {@linkplain Authority}
 *
 * @author Egor Chagorov
 */
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthorityCreateDto implements Serializable {

    @NotNull(message = "Тип документа-основания не может быть пустым.")
    private AuthorityDocumentType type;

    @NotNull(message = "Дата начала действия документа не может быть пустым.")
    private LocalDate startDate;

    @NotNull(message = "Дата окончания действия документа не может быть пустым.")
    private LocalDate expirationDate;

    @NotBlank(message = "Номер документа-основания не может быть пустым.")
    private String number;
}
