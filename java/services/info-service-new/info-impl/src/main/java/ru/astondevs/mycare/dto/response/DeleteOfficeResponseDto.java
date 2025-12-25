package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;


/**
 * Класс, представляющий ответ на запрос удаления офиса.
 *
 * @param officeId Идентификатор офиса, который был удален.
 * @param message  Сообщение о результате удаления офиса.
 */

public record DeleteOfficeResponseDto(
    @Schema(description = "Идентификатор офиса")
    UUID officeId,
    @Schema(description = "Сообщение о результате удаления офиса"
        , example = "Офис успешно удален"
        , defaultValue = "Офис с указанным идентификатором был успешно удален из системы.")
    String message
) {

}
