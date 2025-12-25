package ru.astondevs.mycare.service.impl;

import static java.lang.String.valueOf;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.exception.notfound.DocumentNotFoundException;
import ru.astondevs.mycare.mapper.ClaimDocumentMapper;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.repository.ClaimDocumentRepository;
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException;

/**
 * Модульные тесты для {@linkplain ClaimDocument}
 *
 * @author Pavel Zhykhar
 */
public class DocumentServiceImplTest {

    @InjectMocks
    private DocumentServiceImpl documentServiceImpl;

    @Mock
    private ClaimDocumentRepository claimDocumentRepository;

    @Mock
    private ClaimDocumentMapper claimDocumentMapper;

    private UUID documentId;


    public DocumentServiceImplTest() {
        MockitoAnnotations.initMocks(this);
    }

    /**
     * Тестирует успешное получение {@link DocumentResponse} документа по идентификатору UUID
     * Проверяет, что метод возвращает корректный документ, а также что взаимодействие с
     * репозиторием и маппером осуществляется правильно
     */
    @DisplayName("Успешное получение документа по идентификатору")
    @Test
    public void testGetDocumentByIdSuccess() {
        UUID uuid = UUID.randomUUID();
        DocumentResponse documentResponse = new DocumentResponse(
            uuid,
            valueOf(DocumentType.PHOTOGRAPH),
            "Document Name",
            LocalDateTime.now()
        );
        ClaimDocument claimDocument = new ClaimDocument();

        when(claimDocumentRepository.findById(uuid)).thenReturn(Optional.of(claimDocument));
        when(claimDocumentMapper.mapToDocument(claimDocument)).thenReturn(documentResponse);

        DocumentResponse result = documentServiceImpl.getDocumentById(uuid);

        assertEquals(documentResponse, result);

        verify(claimDocumentRepository).findById(uuid);
        verify(claimDocumentMapper).mapToDocument(claimDocument);
    }

    @Test
    @DisplayName("Если документа нет, должно выбрасываться исключение NotFoundException")
    void getDocumentById_ShouldThrowNotFoundException_WhenDocumentDoesNotExist() {
        when(claimDocumentRepository.findById(documentId)).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class,
            () -> documentServiceImpl.getDocumentById(documentId));

        verify(claimDocumentRepository).findById(documentId);
        verifyNoInteractions(claimDocumentMapper);
    }
}
