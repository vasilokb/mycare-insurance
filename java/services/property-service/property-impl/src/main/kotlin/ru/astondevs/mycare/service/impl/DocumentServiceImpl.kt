package ru.astondevs.mycare.service.impl

import org.springframework.stereotype.Service
import ru.astondevs.mycare.dto.response.DocumentResponse
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.service.DocumentService
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import java.util.*

/**
 * Реализация сервиса для работы с [ClaimDocument]
 *
 * @author Pavel Zhykhar
 */
@Service
class DocumentServiceImpl(
    private val repository: ClaimDocumentRepository,
    private val claimDocumentMapper: ClaimDocumentMapper
) : DocumentService {

    /**
     * Возвращает документ по его уникальному идентификатору.
     *
     * @param id уникальный идентификатор документа в формате UUID
     * @return [DocumentResponse] объект с данными найденного документа
     * @throws NotFoundException если документ с указанным идентификатором не найден
     */
    override fun getDocumentById(id: UUID): DocumentResponse {
        return repository.findById(id)
            .map { claimDocument: ClaimDocument ->
                claimDocumentMapper.mapToDocument(claimDocument)
            }
            .orElseThrow { NotFoundException("Document not found") }
    }
}
