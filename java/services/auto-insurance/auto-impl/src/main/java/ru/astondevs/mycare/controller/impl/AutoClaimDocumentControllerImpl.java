package ru.astondevs.mycare.controller.impl;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import ru.astondevs.mycare.controller.AutoClaimDocumentController;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.service.AutoClaimDocumentService;

/**
 * Контроллер для {@linkplain AutoClaimDocument документов}, прикрепленных к заявке на страховую
 * выплату
 *
 * @author Mikhail Snikhovskii
 */
@RestController
@RequiredArgsConstructor
public class AutoClaimDocumentControllerImpl implements AutoClaimDocumentController {

    private final AutoClaimDocumentService service;

    @Override
    public ResponseEntity<byte[]> getDocumentById(UUID documentId) {
        return service.getDocumentById(documentId);
    }
}
