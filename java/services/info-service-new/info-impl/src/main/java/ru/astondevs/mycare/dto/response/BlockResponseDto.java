package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

/**
 * DTO для предоставления списка всех блокировок пользователей
 *
 * @author Igor Borzenkov
 */
@Builder
public record BlockResponseDto(
    @Schema(description = "ID блокировки")
    UUID blockId,

    @Schema(description = "Статус блокировки")
    BlockStatus blockStatus,

    @Schema(description = "Дата блокировки")
    LocalDateTime operationDateTime,

    @Schema(description = "короткое название юр. лица или имя физ. лица")
    String shortName,

    @Schema(description = "ID модератора")
    UUID insuranceSpecialistId,

    @Schema(description = "причина блокировки")
    String blockReason,

    @Schema(description = "период блокировки - месяц, год или бессрочно")
    BlockingPeriod blockingPeriod,

    @Schema(description = "Id отзыва")
    UUID feedbackId,

    @Schema(description = "Id пользователя")
    UUID userId,

    @Schema(description = "Является ли автор отзыва физ. лицом")
    Boolean isIndividual,

    @Schema(description = "текст отзыва")
    String text,

    @Schema(description = "рейтинг (от 1 до 5)")
    String rating,

    @Schema(description = "дата получения отзыва")
    LocalDateTime startDatetime
) {

}
