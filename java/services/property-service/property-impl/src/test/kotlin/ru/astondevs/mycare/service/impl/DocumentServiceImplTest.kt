package ru.astondevs.mycare.service.impl

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.response.DocumentResponse
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import java.time.LocalDateTime
import java.util.Optional
import java.util.UUID

/**
 * Модульные тесты для [ClaimDocument]
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension::class)
class DocumentServiceImplTest {
    @InjectMocks
    private lateinit var documentServiceImpl: DocumentServiceImpl

    @Mock
    private lateinit var claimDocumentRepository: ClaimDocumentRepository

    @Mock
    private lateinit var claimDocumentMapper: ClaimDocumentMapper


    /**
     * Тестирует успешное получение [DocumentResponse] документа по идентификатору UUID
     * Проверяет, что метод возвращает корректный документ, а также что взаимодействие с
     * репозиторием и маппером осуществляется правильно
     */
    @DisplayName("Успешное получение документа по идентификатору")
    @Test
    fun testGetDocumentByIdSuccess() {
        val uuid = UUID.randomUUID()
        val documentResponse = DocumentResponse(
            uuid,
            DocumentType.PHOTOGRAPH.toString(),
            "Document Name",
            LocalDateTime.now()
        )
        val claimDocument = ClaimDocument()

        whenever(claimDocumentRepository.findById(uuid))
            .thenReturn(
                Optional.of(claimDocument)
            )
        whenever(claimDocumentMapper.mapToDocument(claimDocument))
            .thenReturn(documentResponse)

        val result = documentServiceImpl.getDocumentById(uuid)

        Assertions.assertEquals(documentResponse, result)

        verify(claimDocumentRepository).findById(uuid)
        verify(claimDocumentMapper).mapToDocument(claimDocument)
    }

    @Test
    @DisplayName("Если документа нет, должно выбрасываться исключение NotFoundException")
    fun getDocumentById_ShouldThrowNotFoundException_WhenDocumentDoesNotExist() {
        whenever(claimDocumentRepository.findById(any()))
            .thenReturn(
                Optional.empty()
            )

        Assertions.assertThrows(
            NotFoundException::class.java
        ) { documentServiceImpl.getDocumentById(UUID.randomUUID()) }

        verify(claimDocumentRepository).findById(any())
        verifyNoInteractions(claimDocumentMapper)
    }
}
