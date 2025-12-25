package ru.astondevs.mycare.dto.shared

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import org.hibernate.validator.constraints.URL
import ru.astondevs.mycare.model.enums.DocumentType

/**
 * Данные для отправки информации о документах
 *
 * @author Valerii Remizov
 */
data class ClaimDocumentDto (
    @Schema(
        description = "Тип документа, прикрепленного к заявлению (Фотография, Акт осмотра, Другое).",
        example = "PHOTOGRAPH"
    )
    @field:NotBlank(message = "Поле 'documentType' не может быть пустым")
    val documentType: DocumentType,

    @Schema(
        description = "Название документа, прикрепленного к заявлению",
        example = "damage_photo_1.jpg",
        maxLength = 255
    )
    @field:NotBlank(message = "Поле 'documentName' не может быть пустым")
    val documentName: String,

    @Schema(
        description = "URL документа",
        example = "https://example.com/documents/damage_photo.jpg",
        maxLength = 255
    )
    @field:URL()
    @field:NotBlank(message = "Поле 'documentUrl' не может быть пустым")
    val documentUrl: String,
)