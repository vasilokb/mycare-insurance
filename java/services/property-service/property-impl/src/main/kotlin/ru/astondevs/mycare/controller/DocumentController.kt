package ru.astondevs.mycare.controller

import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.astondevs.mycare.dto.response.DocumentResponse
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.service.DocumentService
import java.util.UUID

/**
 * Контроллер для [ClaimDocument]
 *
 * @author Pavel Zhykhar
 */
@RestController
@Validated
@RequestMapping("/api/v1/property-service")
@Tag(name = "DocumentController", description = "Контроллер для просмотра содержимого документа")
class DocumentController(
    private val service: DocumentService
) {

    /**
     * PrSr 8 Получает содержимое документа, прикрепленного к заявке на выплату по указанному идентификатору документа
     *
     *
     * Позволяет пользователям получить данные документа, связанного с заявкой, используя уникальный
     * идентификатор документа. Если документ существует, возвращается его представление
     *
     * @param documentId уникальный идентификатор документа в формате UUID
     * @return [ResponseEntity] содержащий [DocumentResponse] с данными документа, если документ найден
     */
    @GetMapping("/documents/{documentId}")
    fun getDocumentById(@PathVariable("documentId") documentId: UUID):
            DocumentResponse = service.getDocumentById(documentId)
}
