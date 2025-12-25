package ru.astondevs.mycare.service.impl;

import java.text.MessageFormat;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.exception.DocumentNotFoundException;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.repository.AutoClaimDocumentRepository;
import ru.astondevs.mycare.service.AutoClaimDocumentService;
import ru.astondevs.mycare.service.client.MongoDbFeignClient;
import ru.astondevs.mycare.util.ExceptionMessage;

/**
 * Реализация интерфейса {@linkplain AutoClaimDocumentService}. Предоставляет методы для работы с
 * документами, прикрепленными к заявке на получение страховой выплаты
 *
 * @author Mikhail Snikhovskii
 */
@Service
@AllArgsConstructor
public class AutoClaimDocumentServiceImpl implements AutoClaimDocumentService {

    private final AutoClaimDocumentRepository repository;
    private final MongoDbFeignClient mongoDbFeignClient;

    /**
     * Предоставляет инфоромацию о запрашиваемом по идентификатору документе, прикрепленном к заявке
     * на получение страховой выплаты
     *
     * @param documentId идентификатор документа {@link ResponseEntity} с содержимым файла
     */
    public ResponseEntity<byte[]> getDocumentById(UUID documentId) {
        AutoClaimDocument document = repository.findById(documentId)
            .orElseThrow(() -> new DocumentNotFoundException(
                    MessageFormat.format(ExceptionMessage.DOCUMENT_NOT_FOUND_BY_ID, documentId)
                )
            );
        return mongoDbFeignClient.downloadFile(document.getDocumentUrl());
    }
}
