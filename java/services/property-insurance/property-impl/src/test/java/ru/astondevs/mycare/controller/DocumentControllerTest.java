package ru.astondevs.mycare.controller;

import static java.lang.String.valueOf;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.time.LocalDateTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.dto.response.DocumentResponse;
import ru.astondevs.mycare.model.enums.DocumentType;
import ru.astondevs.mycare.service.impl.DocumentServiceImpl;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.util.ConstUtil;

@WebMvcTest(DocumentController.class)
public class DocumentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExceptionHandlerDelegate exceptionHandlerDelegate;

    @MockBean
    private DocumentServiceImpl service;

    @DisplayName("Проверяет успешное получение документа по UUID")
    @Test
    public void testGetDocumentByIdSuccess() throws Exception {
        DocumentResponse documentResponse = new DocumentResponse(
            ConstUtil.DOCUMENT_ID,
            valueOf(DocumentType.valueOf(String.valueOf(ConstUtil.TEST_DOCUMENT_TYPE))),
            ConstUtil.TEST_DOCUMENT_RESPONSE_NAME,
            LocalDateTime.now()
        );

        when(service.getDocumentById(ConstUtil.DOCUMENT_ID)).thenReturn(documentResponse);

        mockMvc.perform(get(ConstUtil.DOCUMENTS_BY_ID_URL, ConstUtil.DOCUMENT_ID)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath(ConstUtil.JSON_PATH_DOCUMENT_ID).value(ConstUtil.DOCUMENT_ID.toString()))
            .andExpect(jsonPath(ConstUtil.JSON_PATH_DOCUMENT_TYPE).value("PHOTOGRAPH"))
            .andExpect(jsonPath(ConstUtil.JSON_PATH_DOCUMENT_NAME).value(ConstUtil.TEST_DOCUMENT_RESPONSE_NAME));

        verify(service).getDocumentById(ConstUtil.DOCUMENT_ID);
    }
}
