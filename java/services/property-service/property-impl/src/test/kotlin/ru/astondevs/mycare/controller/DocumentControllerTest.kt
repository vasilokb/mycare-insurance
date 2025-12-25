package ru.astondevs.mycare.controller

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers
import ru.astondevs.mycare.dto.response.DocumentResponse
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.service.impl.DocumentServiceImpl
import java.time.LocalDateTime
import java.util.*

/**
 * Модульные тесты для [DocumentController]
 *
 * @author Pavel Zhykhar
 */
@WebMvcTest(DocumentController::class)
class DocumentControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockBean
    private lateinit var service: DocumentServiceImpl

    /**
     * Проверяет успешное получение документа по уникальному идентификатору
     */
    @DisplayName("Проверяет успешное получение документа по UUID")
    @Test
    @Throws(Exception::class)
    fun testGetDocumentByIdSuccess() {
        val documentId = UUID.randomUUID()

        val documentResponse = DocumentResponse(
            documentId,
            DocumentType.PHOTOGRAPH.toString(),
            "Test Document",
            LocalDateTime.now()
        )

        whenever(service.getDocumentById(documentId))
            .thenReturn(documentResponse)

        mockMvc.perform(
            MockMvcRequestBuilders.get(
                "/api/v1/property-service/documents/{documentId}",
                documentId
            )
                .contentType(MediaType.APPLICATION_JSON)
        )
            .andExpect(MockMvcResultMatchers.status().isOk())
            .andExpect(MockMvcResultMatchers.jsonPath("$.documentId").value(documentId.toString()))
            .andExpect(MockMvcResultMatchers.jsonPath("$.documentType").value("PHOTOGRAPH"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.documentName").value("Test Document"))

        verify(service).getDocumentById(documentId)
    }
}
