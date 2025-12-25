package ru.astondevs.mycare.mapper

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import ru.astondevs.mycare.dto.ClaimDocumentDto
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest
import ru.astondevs.mycare.dto.response.DocumentResponse
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import java.time.LocalDateTime
import java.util.*

/**
 * Маппер для преобразования [ClaimDocumentDto] и [ClaimDocument]
 *
 * @author Pavel Zhykhar
 */
@Mapper(componentModel = "spring")
abstract class ClaimDocumentMapper {
    /**
     * Преобразует DTO документа заявки в сущность с установкой даты загрузки
     *
     * @param claimDocumentDto DTO документа заявки
     * @return объект сущности [ClaimDocument]
     */
    @Mapping(target = "uploadDate", expression = "java(getCurrentDateTime())")
    abstract fun mapToEntity(claimDocumentDto: ClaimDocumentDto): ClaimDocument


    /**
     * Преобразует сущность документа заявки в DTO
     *
     * @param claimDocument сущность документа заявки
     * @return объект [ClaimDocumentDto]
     */
    abstract fun mapToDto(claimDocument: ClaimDocument): ClaimDocumentDto

    /**
     * Преобразует сущность документа заявки в ответ документа
     *
     * @param claimDocument сущность документа заявки
     * @return объект [DocumentResponse]
     */
    abstract fun mapToDocument(claimDocument: ClaimDocument): DocumentResponse

    /**
     * Преобразует ответ документа в сущность документа заявки
     *
     * @param documentResponse ответ документа
     * @return объект сущности [ClaimDocument]
     */
    abstract fun mapToDocumentClaim(documentResponse: DocumentResponse): ClaimDocument

    fun toEntity(
        claimDocumentRequestList: List<ClaimDocumentRequest>,
        claimId: UUID
    ): List<ClaimDocument> {
        val claimDocuments = toEntity(claimDocumentRequestList)

        for (claimDocument in claimDocuments) {
            claimDocument.insuranceClaim = InsuranceClaim()
            claimDocument.insuranceClaim!!.claimId = claimId
            claimDocument.uploadDate = LocalDateTime.now()
        }

        return claimDocuments
    }

    abstract fun toEntity(claimDocumentRequestList: List<ClaimDocumentRequest>): List<ClaimDocument>

    val currentDateTime: LocalDateTime
        get() = LocalDateTime.now()
}
