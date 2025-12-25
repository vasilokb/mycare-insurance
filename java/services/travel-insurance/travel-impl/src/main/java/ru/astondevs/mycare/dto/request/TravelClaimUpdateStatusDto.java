package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import ru.astondevs.mycare.model.enums.InsuranceStatus;

/***
 * DTO для обновления статуса заявки.
 * Относится к процессу рассмотрения заявки сотрудником
 *
 * @author Artsiom Karpuk
 */

public record TravelClaimUpdateStatusDto(

        @NotNull(message = "Поле claimStatus не может быть пустым")
        @Schema(description = "Статус заявки", example = "APPROVED")
        InsuranceStatus claimStatus,

        @Schema(description = "Причина отклонения (если статус заявки = REJECTED)", example = "Не верно заполнен договор")
        String reasonForRejection
) {
}
