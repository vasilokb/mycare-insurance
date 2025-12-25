package ru.astondevs.mycare.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.astondevs.mycare.model.enums.DocumentType;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClaimDocumentDto {

    @NotNull(message = "Поле documentId не может быть пустым")
    @Schema(description = "Уникальный идентификатор документа")
    private UUID documentId;

    @NotNull(message = "Поле insuranceClaims не может быть пустым")
    @Schema(description = "Страховое требование, с которым связан этот документ")
    private UUID insuranceClaimId;

    @NotNull(message = "Поле documentType не может быть пустым")
    @Schema(description = "Тип документа")
    private DocumentType documentType;

    @Schema(description = "Имя документа")
    private String documentName;

    @NotBlank(message = "Поле documentUrl не может быть пустым")
    @Schema(description = "URL документа")
    private String documentUrl;

    @NotNull(message = "Поле uploadDate не может быть пустым")
    @Schema(description = "Дата загрузки документа")
    private LocalDateTime uploadDate;
}
