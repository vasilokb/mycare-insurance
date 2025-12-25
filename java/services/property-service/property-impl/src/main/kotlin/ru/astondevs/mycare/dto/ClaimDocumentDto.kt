package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.enums.DocumentType
import java.time.LocalDateTime
import java.util.UUID


@Schema(description = "DTO документа страхового требования")
data class ClaimDocumentDto(
    @field:NotNull(message = "Поле documentId не может быть пустым")
    @Schema(description = "Уникальный идентификатор документа")
    var documentId: UUID? = null,

    @field:NotNull(message = "Поле insuranceClaims не может быть пустым")
    @Schema(description = "Страховое требование, с которым связан этот документ")
    var insuranceClaimId: UUID? = null,

    @field:NotNull(message = "Поле documentType не может быть пустым")
    @Schema(description = "Тип документа")
    var documentType: DocumentType? = null,

    @Schema(description = "Имя документа")
    var documentName: String? = null,

    @field:NotBlank(message = "Поле documentUrl не может быть пустым")
    @Schema(description = "URL документа")
    var documentUrl: String? = null,

    @field:NotNull(message = "Поле uploadDate не может быть пустым")
    @Schema(description = "Дата загрузки документа")
    var uploadDate: LocalDateTime? = null
)