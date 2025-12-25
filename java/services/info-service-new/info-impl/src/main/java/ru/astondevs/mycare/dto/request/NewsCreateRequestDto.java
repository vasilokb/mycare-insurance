package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.NewsStatus;

/**
 * Dto для создания новости.
 *
 * @author Evgeniy Rusakov
 */
@Builder
public record NewsCreateRequestDto(

    @NotNull(message = "ID пользователя или компании обязательно")
    @Schema(description = "ID пользователя или компании",
        example = "10111681-d18f-4830-ac25-c1f3460d6311")
    UUID insuranceSpecialistId,

    @NotNull(message = "Дата публикации новости обязательна")
    @Schema(description = "Дата публикации новости", example = "2025-03-24 00:00:00")
    LocalDateTime publicationDateTime,

    @NotBlank(message = "Заголовок новости обязателен, не может быть пустым или состоять только из пробелов")
    @Schema(description = "Заголовок новости",
        maxLength = 100, example = "Самая лучшая новость")
    String title,

    @NotBlank(message = "Основной текст новости обязателен, не может быть пустым или состоять только из пробелов")
    @Schema(description = "Основной текст новости",
        maxLength = 1000, example = "Текст про самую лучшую новость")
    String text,

    @Schema(description = "Последняя дата изменения новостного статуса", example = "2025-03-05 00:00:00")
    String updateDatetime,

    @NotNull(message = "Статус новости обязательн")
    @Schema(description = "Статус новости", example = "PUBLISHED")
    NewsStatus status,

    @Schema(description = "Файл новости",
        maxLength = 200, example = "file.example.com")
    String file
) {

}
