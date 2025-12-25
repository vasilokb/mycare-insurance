package ru.astondevs.mycare.controller;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import ru.astondevs.mycare.controller.impl.AutoClaimDocumentControllerImpl;
import ru.astondevs.mycare.service.AutoClaimDocumentService;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.util.ConstantUtil;

@ExtendWith(SpringExtension.class)
@WebMvcTest(AutoClaimDocumentControllerImpl.class)
class AutoClaimDocumentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutoClaimDocumentService service;

    @MockBean(answer = Answers.CALLS_REAL_METHODS)
    private GlobalServletExceptionHandler globalServletExceptionHandler;

    private UUID documentId;
    private byte[] documentContent;

    @BeforeEach
    void setUp() {
        documentId = UUID.randomUUID();
        documentContent = "PDF content".getBytes();
    }

    @Test
    @DisplayName("Получение документа по ID: успешный сценарий")
    void getDocumentByIdSuccess() throws Exception {
        // ARRANGE
        ResponseEntity<byte[]> expectedResponse = ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_PDF)
            .body(documentContent);
        when(service.getDocumentById(documentId)).thenReturn(expectedResponse);

        // ACT & ASSERT
        mockMvc.perform(get(ConstantUtil.DOCUMENTS_URL + "/{documentId}", documentId))
            .andDo(print())
            // ASSERT
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_PDF))
            .andExpect(content().bytes(documentContent));
    }

    @Test
    @DisplayName("Получение документа по ID: документ не найден")
    void getDocumentByIdNotFound() throws Exception {
        // ARRANGE
        when(service.getDocumentById(documentId)).thenReturn(ResponseEntity.notFound().build());

        // ACT & ASSERT
        mockMvc.perform(get(ConstantUtil.DOCUMENTS_URL + "/{documentId}", documentId))
            .andDo(print())
            // ASSERT
            .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Получение документа по ID: невалидный UUID")
    void getDocumentByIdInvalidUUID() throws Exception {
        // ARRANGE
        String invalidDocumentId = "dfsdfdsfds";
        // ACT & ASSERT
        mockMvc.perform(get(ConstantUtil.DOCUMENTS_URL + "/{documentId}", invalidDocumentId))
            .andDo(print())
            .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
}
