package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 * Dto для ответа на запрос создания офиса
 *
 * @author Zolin Egor
 */
public record OfficeCreationResponseDto(
    @Schema(description = "ID созданного офиса")
    UUID officeId
) {

}
