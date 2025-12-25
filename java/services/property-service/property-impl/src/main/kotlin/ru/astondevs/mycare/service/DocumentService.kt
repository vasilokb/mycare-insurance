package ru.astondevs.mycare.service

import ru.astondevs.mycare.dto.response.DocumentResponse
import java.util.UUID
import ru.astondevs.mycare.model.entity.ClaimDocument

/**
 * Сервис для работы с [ClaimDocument]
 *
 * @author Pavel Zhykhar
 */
interface DocumentService {
    /**
     * Получает документ по его уникальному идентификатору.
     *
     * @param id уникальный идентификатор документа
     * @return [DocumentResponse] объект с данными документа
     */
    fun getDocumentById(id: UUID): DocumentResponse
}
