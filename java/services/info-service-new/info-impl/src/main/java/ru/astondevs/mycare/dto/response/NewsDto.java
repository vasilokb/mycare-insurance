package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Builder;

import java.util.UUID;

/**
 * DTO для новостей
 *
 * @author Valerii Remizov
 */

@Builder
public record NewsDto(
    @NotNull(message = "Поле newsId не может быть null")
    @Schema(description = "ID новости")
    UUID newsId,

    @NotNull(message = "Поле title не может быть null")
    @Schema(description = "Заголовок")
    String title,

    @NotNull(message = "Поле text не может быть null")
    @Schema(description = "Текст")
    String text,

    @NotNull(message = "Поле publicationDateTime не может быть null")
    @Schema(description = "Дата и время публикации")
    LocalDateTime publicationDateTime,

    @Schema(description = "Ссылка на файл")
    String file
){
}
