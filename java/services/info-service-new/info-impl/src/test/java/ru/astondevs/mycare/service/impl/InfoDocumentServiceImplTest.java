package ru.astondevs.mycare.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.astondevs.mycare.dto.response.GetInfoDocumentByNameResponseDto;
import ru.astondevs.mycare.exception.DocumentNotFoundException;
import ru.astondevs.mycare.mapper.InfoDocumentMapper;
import ru.astondevs.mycare.model.entity.InfoDocument;
import ru.astondevs.mycare.repository.InfoDocumentRepository;
import ru.astondevs.mycare.util.ExceptionMessage;

class InfoDocumentServiceImplTest {

    @Mock
    private InfoDocumentRepository infoDocumentRepository;

    @Mock
    private InfoDocumentMapper infoDocumentMapper;

    @InjectMocks
    private InfoDocumentServiceImpl infoDocumentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Возвращает документ, если он найден в репозитории")
    void shouldReturnDocumentWhenFound() {
        String documentName = "exampleDoc";
        InfoDocument infoDocument = new InfoDocument();
        infoDocument.setDocumentUrl("http://example.com/doc");

        GetInfoDocumentByNameResponseDto expectedDto =
            new GetInfoDocumentByNameResponseDto("http://example.com/doc");

        when(infoDocumentRepository.findInfoDocumentByName(documentName))
            .thenReturn(Optional.of(infoDocument));
        when(infoDocumentMapper.toResponseDto(infoDocument)).thenReturn(expectedDto);

        GetInfoDocumentByNameResponseDto actual =
            infoDocumentService.findInfoDocumentByName(documentName);

        assertEquals(expectedDto, actual);
    }

    @Test
    @DisplayName("Выбрасывает DocumentNotFoundException, если документ не найден")
    void shouldThrowNotFoundExceptionWhenDocumentNotFound() {
        String documentName = "nonExistentDoc";
        when(infoDocumentRepository.findInfoDocumentByName(documentName)).thenReturn(
            Optional.empty());

        DocumentNotFoundException exception = assertThrows(DocumentNotFoundException.class,
            () -> infoDocumentService.findInfoDocumentByName(documentName));

        assertEquals(ExceptionMessage.DOCUMENT_NOT_FOUND + ": " + documentName,
            exception.getMessage());
    }
}
