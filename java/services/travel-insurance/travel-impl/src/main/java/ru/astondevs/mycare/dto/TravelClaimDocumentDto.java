package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;
import ru.astondevs.mycare.model.enums.DocumentType;

/**
 * DTO для {@linkplain TravelClaimDocument}
 *
 * @author Nazar Darvesh
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO документов, подтверждающих повреждения или потери")
public class TravelClaimDocumentDto implements Serializable {

    @NotNull(message = "Поле travelClaimDocumentId не может быть пустым")
    @Schema(description = "id документа")
    private UUID travelClaimDocumentId;

    @NotNull(message = "Поле documentType не может быть пустым")
    @Schema(description = "Тип документа")
    private DocumentType documentType;

    @NotBlank(message = "Поле documentUrl не может быть пустым")
    @Schema(description = "URL документа")
    private String documentUrl;

    @NotNull(message = "Поле uploadDate не может быть пустым")
    @Schema(description = "Дата и время загрузки")
    private LocalDateTime uploadDate;

    @NotBlank(message = "Поле documentName не может быть пустым")
    @Schema(description = "Название документа")
    private String documentName;
}
