package ru.astondevs.mycare.dto.claimdocument

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime
import java.util.UUID
import ru.astondevs.mycare.model.enums.DocumentType

/**
 * Dto для предоставления информации о документе, подтверждающие повреждения или потери
 *
 * @author Aleksandr Bratchin
 */
data class ClaimDocumentResponse(

    @Schema(description = "Id документа")
    val documentId: UUID,

    @Schema(description = "Тип документа")
    val documentType: DocumentType,

    @Schema(description = "Название документа")
    val documentName: String,

    @Schema(description = "Дата и время загрузки")
    val uploadDate: LocalDateTime
)
