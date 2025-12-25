package ru.astondevs.mycare.dto.response

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime
import java.util.*

/**
 * DTO для
 * [ClaimDetailsResponse представляет иформацию о документе][ClaimDetailsResponseDTO]
 *
 * @author Nazar Darvesh
 */
data class DocumentResponse(
    @field:Schema(
        description = "Уникальный идентификатор документа",
        example = "456e7890-e12f-34g5-h678-90i123j456kl"
    )
    val documentId: UUID?,

    @field:Schema(
        description = "Тип документа",
        example = "PHOTOGRAPH"
    )
    val documentType: String?,

    @field:Schema(
        description = "Название документа",
        example = "photo1.jpg"
    )
    val documentName: String?,

    @field:Schema(
        description = "Дата и время загрузки документа",
        example = ""
    )
    val uploadDate: LocalDateTime?
)
