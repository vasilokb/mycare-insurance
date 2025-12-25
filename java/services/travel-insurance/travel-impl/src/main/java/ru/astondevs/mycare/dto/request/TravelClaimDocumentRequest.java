package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * DTO для TravelClaimDocumentRequest
 *
 * @author Nazar Darvesh
 */
@Builder
public record TravelClaimDocumentRequest(

    @NotNull(message = "Поле documentType не может быть пустым")
    @Schema(description = "Тип документа")
    DocumentType documentType,

    @NotBlank(message = "Поле documentUrl не может быть пустым")
    @Schema(description = "URL документа")
    String documentUrl,

    @NotBlank(message = "Поле documentName не может быть пустым")
    @Schema(description = "Название документа")
    String documentName
) {

}
