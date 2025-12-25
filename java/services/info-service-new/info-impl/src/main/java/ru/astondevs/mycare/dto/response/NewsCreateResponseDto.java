package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

/**
 * Dto для ответа на запрос создания новости.
 *
 * @author Evgeniy Rusakov
 */
@Builder
public record NewsCreateResponseDto(
    @Schema(description = "Статус ответа", example = "created")
    String status,
    @Schema(description = "Код ответа", example = "201")
    String code,
    @Schema(description = "Описание ответа", example = "Новость успешно создана")
    String title
) {

}