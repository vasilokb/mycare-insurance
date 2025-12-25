package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 * Dto для ответа на запрос создания заявления на получение страховой выплаты.
 *
 * @author Mikhail Snikhovskii
 */
public record AutoClaimCreationResponseDto(
    @Schema(description = "Идентификатор заявления", example = "789e4567-e89b-12d3-a456-426614174000")
    UUID claimId
) {

}