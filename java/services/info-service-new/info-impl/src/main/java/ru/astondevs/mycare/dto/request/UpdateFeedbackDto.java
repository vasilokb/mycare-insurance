package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

/**
 * ДТО для обновления отзыва по ID
 *
 * @author Zolin Egor
 */
@Builder
public record UpdateFeedbackDto(

    @NotNull(message = "Статус отзыва не может быть null")
    @Schema(description = "Статус отзыва", example = "NEW")
    FeedbackStatus status,

    @Schema(description = "Ответ компании", example = "Круто")
    String insResponse
) {

}
