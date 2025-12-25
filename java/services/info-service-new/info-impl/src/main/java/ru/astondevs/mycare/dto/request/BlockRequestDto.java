package ru.astondevs.mycare.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

/**
 * DTO для создания блокировки
 *
 * @author AlexeyRbnk
 */

public record BlockRequestDto(

    @NotNull
    UUID userId,

    UUID feedbackId,

    @NotNull
    UUID moderatorId,

    @NotNull
    BlockStatus blockStatus,

    @NotBlank
    String blockReason,

    @NotNull
    BlockingPeriod blockingPeriod
) {

}
