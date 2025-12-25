package ru.astondevs.mycare.service.impl

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.Mockito.mock
import org.mockito.Mockito.times
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.dto.ClaimDocumentDto
import ru.astondevs.mycare.dto.InsuranceClaimDto
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest
import ru.astondevs.mycare.dto.request.InsuranceClaimRequest
import ru.astondevs.mycare.dto.response.ClaimDetailsResponseDTO
import ru.astondevs.mycare.dto.response.InsuranceClaimResponse
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.model.enums.DocumentType
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.repository.InsuranceClaimRepository
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart
import ru.astondevs.mycare.service.impl.dto.InsuranceClaimCreateProcessDto
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.InsuranceClaimUtil
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Optional
import java.util.UUID

/**
 * Модульные тесты для [InsuranceClaimServiceImpl]
 *
 * @author Nazar Darvesh
 */
@ExtendWith(MockitoExtension::class)
class InsuranceClaimServiceTest {
    @InjectMocks
    private lateinit var insuranceClaimService: InsuranceClaimServiceImpl

    @Mock
    private lateinit var claimsRepository: InsuranceClaimRepository

    @Mock
    private lateinit var claimMapper: InsuranceClaimMapper

    @Mock
    private lateinit var claimDocumentMapper: ClaimDocumentMapper
    @Mock
    private lateinit var documentRepository: ClaimDocumentRepository

    @Mock
    private lateinit var claimCreateChainParts: List<InsuranceClaimCreateChainPart>


    private lateinit var individualId: UUID
    private lateinit var claimId: UUID
    private lateinit var claim: InsuranceClaim
    private lateinit var claimResponse: InsuranceClaimResponse


    /**
     * Подготовка тестовых данных перед каждым тестом.
     */
    @BeforeEach
    fun setUp() {
        insuranceClaimService = InsuranceClaimServiceImpl(
            claimsRepository,
            claimMapper,
            documentRepository,
            claimDocumentMapper,
            claimCreateChainParts,
        )
        individualId = UUID.randomUUID()
        claimId = UUID.randomUUID()

        claim = InsuranceClaim()
        claimResponse = InsuranceClaimResponse()
    }

    /**
     * Тестирует успешный сценарий получения
     * [заявлений на получение страховой выплаты][InsuranceClaim] по individualId. Проверяет,
     * что метод возвращает корректный список заявлений, а также что взаимодействие с репозиторием и
     * маппером осуществляется правильно.
     */
    @Test
    fun testGetClaimsByIndividualId() {
        whenever(
            claimsRepository.findClaimsByIndividualId(
                individualId
            )
        ).thenReturn(
            mutableListOf(claim)
        )
        whenever(claimMapper.toResponse(claim))
            .thenReturn(claimResponse)

        val result: List<InsuranceClaimResponse> =
            insuranceClaimService.getClaimsByIndividualId(
                individualId
            )

        Assertions.assertNotNull(result)
        Assertions.assertEquals(1, result.size)
        Assertions.assertSame(claimResponse, result.get(0))

        verify(claimsRepository).findClaimsByIndividualId(
            individualId
        )
        verify(claimMapper).toResponse(claim)
    }

    @Test
    @DisplayName("Вызов метода create() и проверка возвращаемого результата")
    fun testCreateInsuranceClaim() {
        val request = InsuranceClaimRequest()
        request.propertyAgreementId = UUID.randomUUID()
        request.claimAmount = BigDecimal(1000)
        request.descriptionOfDamage = "Повреждение автомобиля"
        request.dateOfIncident = LocalDate.parse("2025-05-21")

        val claimDocumentRequest = ClaimDocumentRequest(
            documentType = DocumentType.PHOTOGRAPH,
            documentName = "Claim Document",
            documentUrl = "http://example.com/document",
        )

        request.documents = claimDocumentRequest

        val expectedInsuranceClaim = InsuranceClaimDto(
            propertyAgreementId = request.propertyAgreementId,
            claimAmount = request.claimAmount,
            descriptionOfDamage = request.descriptionOfDamage,
            dateOfIncident = request.dateOfIncident
        )

        val expectedClaimDocument = ClaimDocumentDto(
            documentType = claimDocumentRequest.documentType,
            documentName = claimDocumentRequest.documentName,
            documentUrl = claimDocumentRequest.documentUrl
        )

        val dtoForCreateProcess =
            InsuranceClaimCreateProcessDto(
                insuranceClaim = expectedInsuranceClaim,
                claimDocument = expectedClaimDocument
            )

        val chainPartMock = Mockito.mock(
            InsuranceClaimCreateChainPart::class.java
        )

        whenever(chainPartMock.process(any())).thenReturn(dtoForCreateProcess)


        val mockChainParts = listOf(chainPartMock)
        whenever(claimCreateChainParts.iterator())
            .thenReturn(mockChainParts.iterator())

        val result = insuranceClaimService.create(request)

        Assertions.assertNotNull(result)
        Assertions.assertEquals(
            expectedInsuranceClaim.propertyAgreementId,
            result.propertyAgreementId
        )
        Assertions.assertEquals(expectedInsuranceClaim.claimAmount, result.claimAmount)
        Assertions.assertEquals(
            expectedInsuranceClaim.descriptionOfDamage,
            result.descriptionOfDamage
        )
    }

    /**
     * Тестирует сценарий, когда нет [заявлений на получение страховой выплаты][InsuranceClaim]
     * по individualId. Проверяет, что метод возвращает пустой список, и что маппер не вызывается в
     * этом случае.
     */
    @Test
    fun testGetClaimsByIndividualId_NoClaims() {
        whenever(
            claimsRepository.findClaimsByIndividualId(
                individualId
            )
        ).thenReturn(
            listOf()
        )

        val result: List<InsuranceClaimResponse> =
            insuranceClaimService.getClaimsByIndividualId(
                individualId
            )

        Assertions.assertNotNull(result)
        Assertions.assertTrue(result.isEmpty())

        verify(claimsRepository).findClaimsByIndividualId(
            individualId
        )
        verify(claimMapper, Mockito.never()).toResponse(
            any<InsuranceClaim>()
        )
    }

    /**
     * Тестирует успешный сценарий получения подробной информации о
     * [заявлении на получение страховой выплаты][InsuranceClaim]. Проверяет, что метод
     * возвращает корректный ответ и взаимодействует с репозиториями.
     */
    @Test
    fun testGetClaimDetails_Success() {
        val document = ClaimDocument()
        val address = AddressDto()
        val approvedRequest = ClaimDetailsResponseDTO(
            UUID.randomUUID(),
            "APARTMENT_PROPERTY",
            address,
            BigDecimal("100000.00"),
            UUID.randomUUID(),
            UUID.randomUUID(),
            LocalDate.of(2023, 9, 1),
            LocalDateTime.now(),
            "APPROVED",
            null,
            "Потоп",
            mutableListOf(claimMapper.toDocumentResponse(document))
        )

        whenever(claimsRepository.findById(claimId))
            .thenReturn(
                Optional.of(claim)
            )
        whenever(documentRepository.findByInsuranceClaim(claim))
            .thenReturn(
                listOf(
                    document
                )
            )
        whenever(
            claimMapper.toDetailsResponse(
                claim,
                listOf(document)
            )
        ).thenReturn(
            approvedRequest
        )

        val result = insuranceClaimService.getClaimDetails(claimId)

        Assertions.assertNotNull(result)
        Assertions.assertSame(approvedRequest, result)

        Assertions.assertAll(
            "Verify interactions",
            {
                verify(claimsRepository).findById(claimId)
            },
            {
                verify(documentRepository).findByInsuranceClaim(
                    claim
                )
            },
            {
                verify(claimMapper)
                    .toDetailsResponse(claim, listOf(document))
            }
        )
    }

    /**
     * Тестирует сценарий, когда [заявление][InsuranceClaim] не найдено. Проверяет, что
     * выбрасывается исключение NotFoundException.
     */
    @Test
    fun testGetClaimDetails_NotFound() {
        whenever(claimsRepository.findById(claimId))
            .thenReturn(
                Optional.empty()
            )

        val exception: NotFoundException = Assertions.assertThrows(
            NotFoundException::class.java
        ) { insuranceClaimService.getClaimDetails(claimId) }

        Assertions.assertEquals("Claim not found", exception.message)

        Assertions.assertAll(
            "NotFoundException assertions",
            {
                verify(claimsRepository).findById(claimId)
            },
            {
                verify(documentRepository, never()).findByInsuranceClaim(any())
            },
            {
                verify(claimMapper, never()).toDetailsResponse(any(), any())
            }
        )
    }

    @Test
    @DisplayName("Проверяет, что при статусе APPROVED заявка успешно обновляется")
    fun shouldApproveClaimSuccessfully() {
        val propertyAgreementId = UUID.randomUUID()
        val claimId = UUID.randomUUID()

        val requestDto = InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.APPROVED, null)

        val agreementMock = mock(Agreement::class.java)
        whenever(agreementMock.propertyAgreementId).thenReturn(propertyAgreementId)

        val claim = InsuranceClaim()
        claim.claimId = claimId
        claim.propertyAgreement = agreementMock

        whenever(claimsRepository.findById(claimId)).thenReturn(
            Optional.of(claim)
        )

        val response =
            insuranceClaimService.reviewClaim(propertyAgreementId, claimId, requestDto!!)

        Assertions.assertEquals(InsuranceStatus.APPROVED, response.claimStatus)
        Assertions.assertNotNull(response.reviewDate)
        verify(claimsRepository, times(1))
            .save<InsuranceClaim>(claim)
    }

    @Test
    @DisplayName("Проверяет, что при статусе REJECTED заявка получает причину отказа")
    fun shouldRejectClaimWithReason() {
        val propertyAgreementId = UUID.randomUUID()
        val claimId = UUID.randomUUID()
        val rejectedRequestWithReason =
            InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.REJECTED, "Причина отказа")

        val agreementMock = mock(Agreement::class.java)
        whenever(agreementMock.propertyAgreementId).thenReturn(propertyAgreementId)

        val claim = InsuranceClaim()
        claim.claimId = claimId
        claim.propertyAgreement = agreementMock

        whenever(claimsRepository.findById(claimId)).thenReturn(
            Optional.of(claim)
        )

        val response =
            insuranceClaimService.reviewClaim(
                propertyAgreementId, claimId,
                rejectedRequestWithReason!!
            )

        Assertions.assertEquals(InsuranceStatus.REJECTED, response.claimStatus)
        Assertions.assertEquals("Причина отказа", claim.reasonForRejection)
        verify(claimsRepository, times(1))
            .save<InsuranceClaim?>(claim)
    }

    @Test
    @DisplayName("Проверяет выбрасывание IllegalArgumentException при недопустимом статусе ")
    fun shouldThrowExceptionForInvalidStatusAndMissingReason() {
        val propertyAgreementId = UUID.randomUUID()
        val claimId = UUID.randomUUID()

        val invalidStatus = InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.PENDING, "")

        val agreementMock = mock(Agreement::class.java)
        whenever(agreementMock.propertyAgreementId).thenReturn(propertyAgreementId)

        val claim = InsuranceClaim()
        claim.claimId = claimId
        claim.propertyAgreement = agreementMock

        whenever(claimsRepository.findById(claimId)).thenReturn(
            Optional.of(claim)
        )

        val exception = Assertions.assertThrows(
            IllegalArgumentException::class.java
        ) {
            insuranceClaimService.reviewClaim(
                propertyAgreementId,
                claimId,
                invalidStatus!!
            )
        }

        Assertions.assertEquals("Допустимые статусы: REJECTED или APPROVED.", exception.message)
    }

    @Test
    @DisplayName("Проверяет, что выбрасывается исключение, если причина отказа не указана")
    fun shouldThrowExceptionIfRejectionReasonIsMissing() {
        val propertyAgreementId = UUID.randomUUID()
        val claimId = UUID.randomUUID()
        val rejectedApplicationWithoutAReasonWithAZeroField =
            InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.REJECTED, null)

        val agreement = Agreement()
        agreement.propertyAgreementId = propertyAgreementId

        val claim = InsuranceClaim()
        claim.claimId = claimId
        claim.propertyAgreement = agreement

        whenever(claimsRepository.findById(claimId)).thenReturn(
            Optional.of<InsuranceClaim>(claim)
        )

        val exception: java.lang.IllegalArgumentException = Assertions.assertThrows(
            java.lang.IllegalArgumentException::class.java
        ) {
            insuranceClaimService.reviewClaim(
                propertyAgreementId, claimId,
                rejectedApplicationWithoutAReasonWithAZeroField!!
            )
        }

        Assertions.assertEquals("Необходимо указать причину отказа.", exception.message)

        val rejectedRequestWithoutReason = InsuranceClaimUtil.requestDtoFactory.apply(
            InsuranceStatus.REJECTED, ""
        )

        val exceptionBlank: IllegalArgumentException = Assertions.assertThrows(
            IllegalArgumentException::class.java
        ) {
            insuranceClaimService.reviewClaim(
                propertyAgreementId, claimId,
                rejectedRequestWithoutReason!!
            )
        }

        Assertions.assertEquals("Необходимо указать причину отказа.", exceptionBlank.message)
        verify(
            claimsRepository,
            never()
        ).save<InsuranceClaim>(any())
    }

    @Test
    @DisplayName(
        ("Проверяет, что если claimId отсутствует в репозитории,"
                + " выбрасывается NotFoundException")
    )
    fun shouldThrowExceptionIfClaimNotFound() {
        val propertyAgreementId = UUID.randomUUID()
        val claimId = UUID.randomUUID()
        val requestDto =
            InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.APPROVED, "")
        whenever(claimsRepository.findById(claimId)).thenReturn(
            Optional.empty()
        )

        Assertions.assertThrows(
            NotFoundException::class.java
        ) {
            insuranceClaimService.reviewClaim(
                propertyAgreementId,
                claimId,
                requestDto!!
            )
        }
    }

    @Test
    @DisplayName(
        ("Проверяет, что если claimId привязан к Agreement с другим propertyAgreementId,"
                + " метод reviewClaim выбрасывает NotFoundException.")
    )
    fun shouldThrowExceptionIfAgreementDoesNotMatch() {
        val propertyAgreementId = UUID.randomUUID()
        val differentAgreementId = UUID.randomUUID()
        val claimId = UUID.randomUUID()
        val requestDto =
            InsuranceClaimUtil.requestDtoFactory.apply(InsuranceStatus.APPROVED, "")
        val agreementMock = mock(Agreement::class.java)
        whenever(agreementMock.propertyAgreementId).thenReturn(differentAgreementId)

        val claim = InsuranceClaim()
        claim.claimId = claimId
        claim.propertyAgreement = agreementMock

        whenever(claimsRepository.findById(claimId)).thenReturn(
            Optional.of(claim)
        )

        Assertions.assertThrows(
            NotFoundException::class.java
        ) {
            insuranceClaimService.reviewClaim(
                propertyAgreementId,
                claimId,
                requestDto!!
            )
        }
    }


    private fun buildInsuranceClaimDto(request: InsuranceClaimRequest): InsuranceClaimDto {
        return InsuranceClaimDto(
            propertyAgreementId = request.propertyAgreementId,
            claimAmount = request.claimAmount,
            descriptionOfDamage = request.descriptionOfDamage,
            dateOfIncident = request.dateOfIncident,
        )
    }

    @Test
    @DisplayName("Проверяет корректное построение InsuranceClaimDto")
    fun shouldBuildInsuranceClaimDtoCorrectly() {
        val propertyAgreementId = UUID.randomUUID()
        val claimAmount = BigDecimal.valueOf(150000)
        val descriptionOfDamage = "Повреждение крыши"
        val dateOfIncident = LocalDate.of(2024, 7, 15)
        val documents = ClaimDocumentRequest()

        val request = InsuranceClaimRequest(
            propertyAgreementId, claimAmount, descriptionOfDamage, dateOfIncident, documents
        )

        val result = buildInsuranceClaimDto(request)

        Assertions.assertNotNull(result)
        Assertions.assertEquals(propertyAgreementId, result.propertyAgreementId)
        Assertions.assertEquals(claimAmount, result.claimAmount)
        Assertions.assertEquals(descriptionOfDamage, result.descriptionOfDamage)
        Assertions.assertEquals(dateOfIncident, result.dateOfIncident)
    }

    private fun buildClaimDocumentDto(request: InsuranceClaimRequest): ClaimDocumentDto {
        return ClaimDocumentDto(
            documentType = request.documents!!.documentType,
            documentName = request.documents!!.documentName,
            documentUrl = request.documents!!.documentUrl
        )
    }

    @Test
    @DisplayName("Проверяет корректное построение ClaimDocumentDto")
    fun shouldBuildClaimDocumentDtoCorrectly() {
        val documentType = DocumentType.PHOTOGRAPH
        val documentName = "photo1.jpg"
        val documentUrl = "https://example.com/documents/photo1.jpg"
        val claimDocumentRequest = ClaimDocumentRequest(
            documentType,
            documentName, documentUrl
        )

        val request = InsuranceClaimRequest(
            documents = claimDocumentRequest
        )

        val result = buildClaimDocumentDto(request)

        Assertions.assertNotNull(result)
        Assertions.assertEquals(documentType, result.documentType)
        Assertions.assertEquals(documentName, result.documentName)
        Assertions.assertEquals(documentUrl, result.documentUrl)
    }
}
