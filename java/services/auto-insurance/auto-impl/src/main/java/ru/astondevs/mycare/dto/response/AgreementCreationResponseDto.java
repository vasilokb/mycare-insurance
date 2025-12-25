package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

/**
 * Dto для ответа на запрос создания договора страхования авто
 *
 * @author Mikhail Snikhovskii
 */
public record AgreementCreationResponseDto(

    @Schema(description = "Идентификатор созданного документа",
        example = "6f58a84d-a3c0-4ac2-bca3-4b524fb73d47")
    UUID autoAgreementId
) {}
