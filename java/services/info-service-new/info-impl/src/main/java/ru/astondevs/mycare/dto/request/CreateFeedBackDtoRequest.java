package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;


/**
 * DTO для создания отзыва
 *
 * @author Ruslan Radevich
 */

@Builder
public record CreateFeedBackDtoRequest(
    @NotNull(message = "Поле news_id не может быть null")
    @Schema(description = "ID пользователя или компании",
        example = "a378b139-5ec4-4684-8e0d-93a800aad558")
    UUID userId,

    @Schema(description = "Имя физ. лица",
        maxLength = 40, example = "Вася")
    String firstName,

    @Schema(description = "Фамилия физ. лица",
        maxLength = 40, example = "Бочаров")
    String lastName,

    @Schema(description = "Короткое название юр. лица", maxLength = 255, example = "ОАО \"Rostic's\"")
    String shortName,

    @NotNull(message = "Поле isIndividual не может быть null")
    @Schema(description = "Принадлежность к физическому лицу", example = "true")
    boolean isIndividual,

    @NotNull(message = "Поле text не может быть null")
    @Schema(name = "text", description = "Текст отзыва", example = "Круто")
    String text,

    @NotNull(message = "Поле rating не может быть null")
    @Schema(name = "rating", description = "Шкала рейтинга отзыва", example = "5")
    String rating
) {

}
