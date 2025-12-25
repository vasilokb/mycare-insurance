package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/***
 * DTO для отклонения статуса заявки на выплату.
 * Хранит сообщение с причиной отказа заявки на выплату
 *
 * @author Artsiom Karpuk
 */

public record TravelClaimRejectStatusDto(

        @Schema(description = "Причина отклонения (если статус заявки = REJECTED)", example = "Не верно заполнен договор")
        @NotBlank(message = "Не указана причина отказа")
        String reasonForRejection
) {
}
