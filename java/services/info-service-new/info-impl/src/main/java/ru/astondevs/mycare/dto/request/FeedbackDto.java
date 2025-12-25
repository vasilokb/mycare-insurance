package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

/**
 * DTO для отправки обратной связи
 *
 * @author Valerii Remizov
 */
@Builder
public record FeedbackDto(
        @NotNull(message = "Поле news_id не может быть null")
        @Schema(/*name ="user_id", */description = "ID пользователя или компании",
                example ="a378b139-5ec4-4684-8e0d-93a800aad558")
        UUID userId,

        @Schema(/*name = "first_name", */description = "Имя физ. лица",
                maxLength = 40, example = "Олег")
        String firstName,

        @Schema(/*name = "last_name", */description = "Фамилия физ. лица",
                maxLength = 40, example = "Бочаров")
        String lastName,

        @Schema(/*name = "short_name", */description = "Короткое название юр. лица",
                maxLength = 255, example = "ОАО \"Rostic's\"")
        String shortName,

        @NotNull(message = "Поле is_individual не может быть null")
        @Schema(name = "is_individual", description = "Принадлежность к физическому лицу", example = "true")
        boolean isIndividual,

        @NotNull(message = "Поле text не может быть null")
        @Schema(name="text", description = "Текст отзыва", example = "Круто")
        String text,

        @NotNull(message = "Поле rating не может быть null")
        @Schema(name = "rating", description = "Шкала рейтинга отзыва", example = "5")
        String rating
) {
}
