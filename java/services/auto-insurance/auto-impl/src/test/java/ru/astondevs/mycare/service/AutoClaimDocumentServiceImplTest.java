package ru.astondevs.mycare.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.MessageFormat;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import ru.astondevs.mycare.exception.DocumentNotFoundException;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;
import ru.astondevs.mycare.repository.AutoClaimDocumentRepository;
import ru.astondevs.mycare.service.client.MongoDbFeignClient;
import ru.astondevs.mycare.service.impl.AutoClaimDocumentServiceImpl;
import ru.astondevs.mycare.util.ConstantUtil;
import ru.astondevs.mycare.util.ExceptionMessage;
import ru.astondevs.mycare.util.model.AutoClaimDocumentUtil;

@ExtendWith(MockitoExtension.class)
class AutoClaimDocumentServiceImplTest {

    @Mock
    private AutoClaimDocumentRepository repository;

    @Mock
    private MongoDbFeignClient mongoDbFeignClient;

    @InjectMocks
    private AutoClaimDocumentServiceImpl service;

    private UUID documentId;
    private AutoClaimDocument document;
    private ResponseEntity<byte[]> expectedDocument;

    @BeforeEach
    void setUp() {
        documentId = ConstantUtil.DOCUMENT_ID;
        document = AutoClaimDocumentUtil.getFullValid();
        expectedDocument = ResponseEntity.ok(ConstantUtil.DATA_DOCUMENT);
    }

    private void mockDocumentExists() {
        when(repository.findById(documentId)).thenReturn(Optional.of(document));
        when(mongoDbFeignClient.downloadFile(document.getDocumentUrl())).thenReturn(
            expectedDocument);
    }

    private void mockDocumentNotExists() {
        when(repository.findById(documentId)).thenReturn(Optional.empty());
    }

    @Test
    @DisplayName("Возвращает документ, если он существует в БД")
    void getDocumentByIdSuccessfully() {
        // ARRANGE
        mockDocumentExists();

        // ACT
        ResponseEntity<byte[]> result = service.getDocumentById(documentId);

        // ASSERT
        assertEquals(expectedDocument, result);
        verify(repository).findById(documentId);
        verify(mongoDbFeignClient).downloadFile(document.getDocumentUrl());
    }

    @Test
    @DisplayName("Бросает DocumentNotFoundException, если документа с таким Id нет")
    void getDocumentByIdNotFound() {
        // ARRANGE
        mockDocumentNotExists();

        // ACT & ASSERT
        assertThatThrownBy(() -> service.getDocumentById(documentId))
            .isInstanceOf(DocumentNotFoundException.class)
            .hasMessage(
                MessageFormat.format(ExceptionMessage.DOCUMENT_NOT_FOUND_BY_ID, documentId)
            );

        verify(repository).findById(documentId);
    }
}
