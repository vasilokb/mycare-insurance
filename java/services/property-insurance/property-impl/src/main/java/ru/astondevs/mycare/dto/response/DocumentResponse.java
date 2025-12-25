package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO для
 * {@linkplain ClaimDetailsResponseDTO ClaimDetailsResponse представляет иформацию о документе}
 *
 * @author Nazar Darvesh
 */
public record DocumentResponse(

    @Schema(description = "Уникальный идентификатор документа", example = "456e7890-e12f-34g5-h678-90i123j456kl")
    UUID documentId,

    @Schema(description = "Тип документа", example = "PHOTOGRAPH")
    String documentType,

    @Schema(description = "Название документа", example = "photo1.jpg")
    String documentName,

    @Schema(description = "Дата и время загрузки документа", example = "")
    LocalDateTime uploadDate
) {

}
