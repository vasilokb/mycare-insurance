package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO для получения отзывов
 *
 * @author Zolin Egor
 */
//@Builder
//@Jacksonized
public record FeedbackGetResponseDto(
    @Schema(description = "ID отзыва")
    UUID feedbackId,

    @Schema(description = "Имя физ. или юр. лица")
    String shortName,

    @Schema(description = "Принадлежность к физическому лицу")
    Boolean isIndividual,

    @Schema(description = "Текст отзыва")
    String text,

    @Schema(description = "Шкала рейтинга отзыва")
    String rating,

    @Schema(description = "Дата получения отзыва")
    LocalDateTime startDatetime,

    @Schema(description = "Дата последнего обновления отзыва")
    LocalDateTime updateDatetime,

    @Schema(description = "Ответ компании на отзыв")
    String insResponse
) {
}
