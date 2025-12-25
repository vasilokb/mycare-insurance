package ru.astondevs.mycare.dto.authority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import ru.astondevs.mycare.enums.AuthorityDocumentType;

/**
 * DTO для обновления Authority
 */
public record AuthorityUpdateDto(

    @NotNull(message = "Тип документа не может быть пустым")
    AuthorityDocumentType type,

    @NotBlank(message = "Номер документа не может быть пустым")
    String number,

    @NotNull(message = "Дата начала действия документа не может быть пустым")
    LocalDate startDate,

    @NotNull(message = "Дата окончания действия документа не может быть пустым")
    LocalDate expirationDate
) {

}
