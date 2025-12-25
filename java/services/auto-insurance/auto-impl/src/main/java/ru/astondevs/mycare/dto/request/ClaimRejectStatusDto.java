package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

/**
 * DTO для отклонения статуса заявки на выплату. Хранит сообщение с причиной отказа заявки на выплату
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record ClaimRejectStatusDto(
    @Schema(description = "Причина отклонения заявки (только для статуса REJECTED)",
        example = "Предоставлены фальшивые документы")
    @NotBlank(message = "Не указана причина отказа")
    String reasonForRejection
) { }
