package ru.astondevs.mycare.service.impl

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.AgreementDto
import ru.astondevs.mycare.dto.request.AgreementRequestBody
import ru.astondevs.mycare.dto.request.ClaimDocumentRequest
import ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto.PropertyAgreementResponseDto
import ru.astondevs.mycare.mapper.AgreementMapper
import ru.astondevs.mycare.mapper.ClaimDocumentMapper
import ru.astondevs.mycare.mapper.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.Agreement
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import ru.astondevs.mycare.model.entity.PropertyInsurance
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.repository.AgreementRepository
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.repository.InsuranceClaimRepository
import ru.astondevs.mycare.repository.PropertyInsuranceRepository
import ru.astondevs.mycare.service.impl.chain.claims.InsuranceClaimCreateChainPart
import ru.astondevs.mycare.starterexceptionhandler.exception.NotFoundException
import ru.astondevs.mycare.util.InsuranceClaimUtil
import ru.astondevs.mycare.util.InsuranceClaimUtil.createClaimDocument
import ru.astondevs.mycare.util.InsuranceClaimUtil.documentRequestList
import ru.astondevs.mycare.util.InsuranceClaimUtil.insuranceClaim
import ru.astondevs.mycare.util.InsuranceClaimUtil.insuranceClaimReviewRequestDto
import ru.astondevs.mycare.util.InsuranceClaimUtil.insuranceClaimReviewResponseDto
import ru.astondevs.mycare.util.ObjectMapperUtils
import ru.astondevs.mycare.util.constants.TextConstants
import java.time.LocalDate
import java.util.*

/**
 * Модульные тесты для [AgreementServiceImpl]
 *
 * @author Pavel Zhykhar
 */
@ExtendWith(MockitoExtension::class)
class AgreementServiceImplTest {
    @Mock
    private lateinit var agreementRepository: AgreementRepository

    @Mock
    private lateinit var propertyInsuranceRepository: PropertyInsuranceRepository

    @Mock
    private lateinit var insuranceClaimRepository: InsuranceClaimRepository

    @Mock
    private lateinit var claimDocumentRepository: ClaimDocumentRepository

    @Mock
    private lateinit var agreementMapper: AgreementMapper

    @InjectMocks
    private lateinit var agreementService: AgreementServiceImpl

    @InjectMocks
    private lateinit var insuranceClaimService: InsuranceClaimServiceImpl

    @Mock
    private lateinit var insuranceClaimMapper: InsuranceClaimMapper

    @Mock
    private lateinit var listChainParts: List<InsuranceClaimCreateChainPart>

    @Mock
    private lateinit var claimDocumentMapper: ClaimDocumentMapper

    private var agreementId: UUID = UUID.randomUUID()
    @BeforeEach
    fun setUp() {
        insuranceClaimService = InsuranceClaimServiceImpl(
            insuranceClaimRepository,
            insuranceClaimMapper,
            claimDocumentRepository,
            claimDocumentMapper,
            listChainParts
        )

        agreementService = AgreementServiceImpl(
            propertyInsuranceRepository,
            agreementRepository,
            agreementMapper
        )
    }

    /**
     * Проверяет успешное получение информации о договоре по его ID
     *
     *
     * Настраивает мок-репозиторий и маппер, затем вызывает
     * [AgreementServiceImpl.getAgreementById] и проверяет, что результат соответствует
     * ожидаемому [AgreementDto]
     *
     *
     * @throws AssertionError если результат или вызовы методов не соответствуют ожиданиям
     */
    @Test
    fun testGetAgreementById_Success() {
        val agreementId = UUID.randomUUID()
        val agreement = Agreement()
        val agreementDto = AgreementDto()

        whenever(agreementRepository.findById(agreementId))
            .thenReturn(
                Optional.of(agreement)
            )
        whenever(agreementMapper.mapToDto(agreement))
            .thenReturn(agreementDto)

        val result = agreementService.getAgreementById(agreementId)
        assertEquals(agreementDto, result)

        verify(agreementRepository).findById(agreementId)
        verify(agreementMapper).mapToDto(agreement)
    }

    @Test
    @DisplayName("Если соглашения нет, должно выбрасываться исключение NotFoundException")
    fun getAgreementById_ShouldThrowNotFoundException_WhenAgreementDoesNotExist() {
        whenever(agreementRepository.findById(agreementId))
            .thenReturn(
                Optional.empty()
            )

        assertThrows(NotFoundException::class.java) {
            agreementService.getAgreementById(
                agreementId
            )
        }

        verify(agreementRepository).findById(agreementId)
        verifyNoInteractions(agreementMapper)
    }

    @Test
    @DisplayName(
        ("Тест проверяет, что соглашение корректно создается, обрабатывается,"
                + " сохраняется и возвращается в правильном формате (AgreementDto).")
    )
    fun testCreateAgreement_Success() {
        val insuranceId = UUID.randomUUID()
        val requestBody = AgreementRequestBody()
        requestBody.propertyInsuranceId = insuranceId

        val propertyInsurance = PropertyInsurance()
        propertyInsurance.propertyInsuranceId = insuranceId

        val agreement = Agreement()
        agreement.propertyInsuranceId = propertyInsurance
        agreement.agreementNumber = "AG12345"
        agreement.isActive = false
        agreement.date = LocalDate.now()
        agreement.paymentStatus = PaymentStatus.PENDING

        val savedAgreement = Agreement()
        savedAgreement.agreementNumber = "AG12345"
        savedAgreement.propertyInsuranceId = propertyInsurance
        savedAgreement.isActive = false
        savedAgreement.date = LocalDate.now()
        savedAgreement.paymentStatus = PaymentStatus.PENDING

        val expectedDto = AgreementDto()

        whenever(
            propertyInsuranceRepository.findById(
                insuranceId
            )
        ).thenReturn(
            Optional.of<PropertyInsurance>(propertyInsurance)
        )
        whenever(
            agreementRepository.getAgreementNumberByInsuranceId(
                insuranceId
            )
        ).thenReturn(
            "AG12345"
        )
        whenever(agreementRepository.save<Agreement>(any<Agreement>())).thenReturn(savedAgreement)
        whenever(agreementMapper.mapToDto(savedAgreement))
            .thenReturn(expectedDto)

        val result = agreementService.createAgreement(requestBody)

        assertNotNull(result)
        assertEquals(expectedDto, result)

        verify(
            propertyInsuranceRepository
        ).findById(insuranceId)
        verify(agreementRepository)
            .getAgreementNumberByInsuranceId(insuranceId)
        verify(agreementRepository)
            .save<Agreement>(any<Agreement>())

        verify(
            propertyInsuranceRepository
        ).save<PropertyInsurance>(
            any<PropertyInsurance>()
        )

        verify(agreementMapper).mapToDto(savedAgreement)
    }

    @Test
    @DisplayName(
        ("Этот тест проверяет сценарий, когда PropertyInsurance"
                + " (страховой объект) не найден в базе данных")
    )
    fun testCreateAgreement_PropertyInsuranceNotFound() {
        val insuranceId = UUID.randomUUID()
        val requestBody = AgreementRequestBody()
        requestBody.propertyInsuranceId = insuranceId

        whenever(
            propertyInsuranceRepository.findById(
                insuranceId
            )
        ).thenReturn(
            Optional.empty()
        )

        assertThrows(
            NotFoundException::class.java
        ) { agreementService.createAgreement(requestBody) }

        verify(propertyInsuranceRepository)
            .findById(insuranceId)
        verifyNoInteractions(agreementRepository)
        verifyNoInteractions(agreementMapper)
    }

    /**
     * Тест на метод [AgreementServiceImpl.getPropertyAgreement]
     * Возвращает корректный список полисов PropertyAgreementResponseDto
     */
    @Test
    @DisplayName("Возвращает корректный список полисов")
    fun testGetPropertyAgreement_WhenAgreementsExist() {
        val individualId = UUID.randomUUID()
        val agreement = Agreement()
        val dto = ObjectMapperUtils
            .getObject(
                "propertyAgreementForIndividualId.json",
                PropertyAgreementResponseDto::class.java
            )

        whenever(
            agreementRepository.findByPropertyInsuranceId_IndividualId(
                individualId
            )
        )
            .thenReturn(listOf(agreement))
        whenever(
            agreementMapper.toIndividualIdResponse(
                agreement
            )
        ).thenReturn(dto)

        val result: List<PropertyAgreementResponseDto> =
            agreementService.getPropertyAgreement(
                individualId
            )

        assertNotNull(result)
        assertEquals(1, result.size)
        assertEquals(dto, result[0])

        verify(agreementRepository)
            .findByPropertyInsuranceId_IndividualId(individualId)
        verify(agreementMapper).toIndividualIdResponse(agreement)
    }

    /**
     * Тест на метод [AgreementServiceImpl.getPropertyAgreement]
     * Проверят, что метод getPropertyAgreement выбрасывает корректное исключение NotFoundException
     */
    @Test
    @DisplayName("Выбрасывает корректное исключение NotFoundException")
    fun testGetPropertyAgreement_WhenNoAgreements() {
        val individualId = UUID.randomUUID()

        whenever(
            agreementRepository.findByPropertyInsuranceId_IndividualId(
                individualId
            )
        )
            .thenReturn(mutableListOf<Agreement>())

        val exception = assertThrows(
            NotFoundException::class.java
        ) { agreementService.getPropertyAgreement(individualId) }

        assertEquals(
            TextConstants.AGREEMENT_NOT_FOUND.description.format(individualId),
            exception.message
        )

        verify(agreementRepository)
            .findByPropertyInsuranceId_IndividualId(individualId)
    }

    @Test
    @DisplayName("Рассмотрение страхового случая сотрудником компании происходит успешно")
    fun testReviewInsuranceClaimSucceeds() {
        val requestDto = insuranceClaimReviewRequestDto
        val responseDto = insuranceClaimReviewResponseDto
        val claimDocumentRequests: List<ClaimDocumentRequest> = documentRequestList
        val claim = insuranceClaim
        val claimDocumentList = listOf(
            createClaimDocument(),
            createClaimDocument()
        )
        val claimId = InsuranceClaimUtil.DEFAULT_CLAIM_ID
        requestDto.documents = claimDocumentRequests

        whenever(insuranceClaimRepository.save<InsuranceClaim?>(claim))
            .thenReturn(claim)
        whenever(insuranceClaimRepository.findById(claimId))
            .thenReturn(
                Optional.of(claim)
            )
        whenever(
            claimDocumentRepository.saveAll(
                claimDocumentList
            )
        ).thenReturn(claimDocumentList)
        whenever(
            insuranceClaimMapper.mapToEntity(
                InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
                claimId,
                requestDto
            )
        ).thenReturn(claim)
        whenever(
            insuranceClaimMapper.mapToClaimReviewDto(
                claim
            )
        ).thenReturn(responseDto)
        whenever(
            claimDocumentMapper.toEntity(
                claimDocumentRequests,
                claimId
            )
        )
            .thenReturn(claimDocumentList)

        val result = insuranceClaimService.reviewInsuranceClaim(
            InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
            claimId,
            requestDto
        )

        verify(insuranceClaimRepository).findById(claimId)
        verify(insuranceClaimRepository)
            .save<InsuranceClaim?>(claim)
        verify(claimDocumentRepository)
            .saveAll(claimDocumentList)
        verify(insuranceClaimMapper).mapToEntity(
            InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
            claimId,
            requestDto
        )
        verify(insuranceClaimMapper).mapToClaimReviewDto(claim)
        verify(claimDocumentMapper).toEntity(
            claimDocumentRequests,
            claimId
        )

        assertEquals(claimId, result.claimId)
    }

    @Test
    @DisplayName("Рассмотрение страхового случая завершается с ошибкой, если заявка не найдена")
    fun testReviewInsuranceClaimFailsIfNoClaimFound() {
        val claimId = InsuranceClaimUtil.DEFAULT_CLAIM_ID
        val requestDto = insuranceClaimReviewRequestDto

        whenever(insuranceClaimRepository.findById(claimId))
            .thenReturn(
                Optional.empty()
            )

        assertThrows(
            NotFoundException::class.java
        ) {
            insuranceClaimService.reviewInsuranceClaim(
                InsuranceClaimUtil.DEFAULT_PROPERTY_AGREEMENT_ID,
                claimId,
                requestDto
            )
        }

        verify(
            insuranceClaimRepository
        ).findById(claimId)
        verify(
            insuranceClaimRepository,
            Mockito.never()
        ).save<InsuranceClaim>(
            any<InsuranceClaim>()
        )

        verify(
            claimDocumentRepository,
            Mockito.never()
        ).saveAll<ClaimDocument>(
            any()
        )
    }
}
