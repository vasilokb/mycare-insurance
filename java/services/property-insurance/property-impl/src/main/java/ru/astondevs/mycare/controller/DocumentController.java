package ru.astondevs.mycare.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.service.DocumentService;

/**
 * Контроллер для {@linkplain ClaimDocument}
 *
 * @author Pavel Zhykhar
 */
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/api/v1/property-service")
@Tag(name = "DocumentController", description = "Контроллер для просмотра содержимого документа")
public class DocumentController {

    private final DocumentService service;

    /**
     * PrSr 8 Получает содержимое документа, прикрепленного к заявке на выплату по указанному
     * идентификатору документа
     *
     * <p>Позволяет пользователям получить данные документа, связанного с заявкой, используя
     * уникальный
     * идентификатор документа. Если документ существует, возвращается его представление</p>
     *
     * @param documentId уникальный идентификатор документа в формате UUID
     * @return {@link ResponseEntity} содержащий {@link DocumentResponse} с данными документа, если
     * документ найден
     */
    @GetMapping("/documents/{documentId}")
    public ResponseEntity<DocumentResponse> getDocumentById(
        @PathVariable("documentId") UUID documentId) {
        return ResponseEntity.ok(service.getDocumentById(documentId));
    }
}
