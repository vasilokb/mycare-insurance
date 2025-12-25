package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

@Builder
public record BlockResponseCreatedDto(
    @Schema(description = "ID блокировки")
    UUID blockId,
    @Schema(description = "ID пользователя")
    UUID userId,
    @Schema(description = "Время блокировки")
    LocalDateTime operationDateTime,
    @Schema(description = "Статус блокировки")
    BlockStatus blockStatus,
    @Schema(description = "Период блокировки")
    BlockingPeriod blockingPeriod

) {

}
