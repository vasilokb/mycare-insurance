package ru.astondevs.mycare.service

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.*
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationRequest
import ru.astondevs.mycare.dto.insuranceclaim.ConstructionInstallationResponse
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimCargoCreationRequest
import ru.astondevs.mycare.dto.insuranceclaim.InsuranceClaimResponse
import ru.astondevs.mycare.exception.ClaimNotFoundException
import ru.astondevs.mycare.mapper.insuranceclaim.ClaimDocumentMapper
import ru.astondevs.mycare.mapper.insuranceclaim.ConstructionInstallationMapper
import ru.astondevs.mycare.mapper.insuranceclaim.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim
import ru.astondevs.mycare.repository.ClaimDocumentRepository
import ru.astondevs.mycare.repository.RiskAgreementRepository
import ru.astondevs.mycare.repository.RiskInsuranceClaimRepository
import ru.astondevs.mycare.service.chain.claim.RiskClaimCreationChainPart
import ru.astondevs.mycare.service.chain.claim.impl.RiskAgreementChainPart
import ru.astondevs.mycare.service.chain.claim.impl.RiskClaimChainPart
import ru.astondevs.mycare.service.chain.claim.impl.RiskClaimDocumentChainPart
import ru.astondevs.mycare.service.impl.RiskInsuranceClaimServiceImpl
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.constants.MessageConst
import ru.astondevs.mycare.util.dto.request.ClaimCargoCreationRequestDtoUtil
import ru.astondevs.mycare.util.model.ClaimDocumentUtil
import ru.astondevs.mycare.util.model.RiskAgreementUtil
import ru.astondevs.mycare.util.model.RiskInsuranceClaimUtil
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

/**
 * Модульные тесты для [RiskInsuranceClaimServiceImpl]
 *
 * @author Aleksandr Bratchin
 */
@ExtendWith(MockitoExtension::class)
class RiskInsuranceClaimServiceImplTest {

    @InjectMocks
    private lateinit var riskInsuranceClaimServiceImpl: RiskInsuranceClaimServiceImpl

    @Mock
    private lateinit var riskInsuranceClaimRepository: RiskInsuranceClaimRepository

    @Mock
    private lateinit var riskAgreementRepository: RiskAgreementRepository

    @Mock
    private lateinit var claimDocumentRepository: ClaimDocumentRepository

    @Mock
    private lateinit var insuranceClaimMapper: InsuranceClaimMapper

    @Mock
    private lateinit var claimDocumentMapper: ClaimDocumentMapper

    @Mock
    private lateinit var riskClaimCreationChainParts: List<RiskClaimCreationChainPart>

    @Mock
    private lateinit var constructionInstallationMapper: ConstructionInstallationMapper

    @BeforeEach
    fun setUp() {
        riskInsuranceClaimServiceImpl = RiskInsuranceClaimServiceImpl(
            riskInsuranceClaimRepository,
            insuranceClaimMapper,
            riskClaimCreationChainParts,
            constructionInstallationMapper
        )
    }

    @Test
    @DisplayName("Создание заявления на получение страховой выплаты")
    fun createCargoInsuranceClaim() {
        val chainPart1 =
            spy(
                RiskAgreementChainPart(
                    riskAgreementRepository
                )
            )
        val chainPart2 = spy(
            RiskClaimChainPart(
                riskInsuranceClaimRepository,
                insuranceClaimMapper
            )
        )
        val chainPart3 = spy(
            RiskClaimDocumentChainPart(
                claimDocumentRepository,
                claimDocumentMapper
            )
        )
        riskInsuranceClaimServiceImpl = RiskInsuranceClaimServiceImpl(
            riskInsuranceClaimRepository,
            insuranceClaimMapper,
            listOf(chainPart1, chainPart2, chainPart3),
            constructionInstallationMapper
        )

        val requestDto = ClaimCargoCreationRequestDtoUtil.getInsuranceClaimCargoCreationRequestDto()
        val claim = RiskInsuranceClaimUtil.getInsuranceClaim()
        val riskAgreement = RiskAgreementUtil.getAgreement()
        val expectedDocuments = requestDto.documents!!.map { request ->
            ClaimDocumentUtil.getClaimDocument()
        }

        whenever(riskAgreementRepository.findById(riskAgreement.riskAgreementId!!)).thenReturn(
            Optional.of(riskAgreement)
        )
        whenever(insuranceClaimMapper.toEntity(requestDto)).thenReturn(claim)
        whenever(riskInsuranceClaimRepository.save(claim)).thenReturn(claim)
        whenever(claimDocumentMapper.toEntity(any())).thenAnswer { invocation ->
            invocation.getArgument<InsuranceClaimCargoCreationRequest.ClaimDocumentRequest>(0)
            ClaimDocumentUtil.getClaimDocument()
        }
        whenever(claimDocumentRepository.saveAll(any<List<ClaimDocument>>())).thenReturn(
            expectedDocuments
        )

        val result = riskInsuranceClaimServiceImpl.createCargoInsuranceClaim(requestDto)

        assert(claim.claimId == result.claimId)

        verify(chainPart1).process(any())
        verify(chainPart2).process(any())
        verify(chainPart3).process(any())
        verify(riskAgreementRepository).findById(riskAgreement.riskAgreementId!!)
        verify(insuranceClaimMapper).toEntity(requestDto)
        verify(riskInsuranceClaimRepository).save(claim)
        verify(claimDocumentMapper, times(requestDto.documents!!.size)).toEntity(any())
        verify(claimDocumentRepository).saveAll(any<List<ClaimDocument>>())
    }

    @Nested
    @DisplayName("Тесты на получение информации о заявлении на страховую выплату")
    inner class GetInsuranceClaimResponseTests {

        private lateinit var insuranceClaim: RiskInsuranceClaim
        private lateinit var expectedResponse: InsuranceClaimResponse

        @BeforeEach
        fun setupClaim() {
            val claimId = ConstantUtil.CLAIM_ID

            insuranceClaim = RiskInsuranceClaimUtil.getInsuranceClaim()

            expectedResponse = InsuranceClaimResponse(
                claimId = claimId,
                riskAgreementId = ConstantUtil.AGREEMENT_ID,
                claimAmount = insuranceClaim.claimAmount,
                descriptionOfDamage = insuranceClaim.descriptionOfDamage,
                dateOfIncident = insuranceClaim.dateOfIncident,
                dateOfClaim = insuranceClaim.dateOfClaim!!,
                claimStatus = insuranceClaim.claimStatus,
                reasonForRejection = null,
                documents = emptyList()
            )
        }

        /**
         * Успешное получение информации о заявлении на страховую выплату.
         */
        @Test
        @DisplayName("Должен вернуть информацию о заявлении, когда заявка найдена")
        fun shouldReturnInsuranceClaimResponse() {
            `when`(riskInsuranceClaimRepository.findById(insuranceClaim.claimId!!))
                .thenReturn(Optional.of(insuranceClaim))
            `when`(insuranceClaimMapper.toDto(insuranceClaim)).thenReturn(expectedResponse)

            val actualResponse =
                riskInsuranceClaimServiceImpl.getInsuranceClaimResponse(insuranceClaim.claimId!!)

            assert(actualResponse == expectedResponse)
        }

        /**
         * Исключение [ClaimNotFoundException] при отсутствии заявки.
         */
        @Test
        @DisplayName("Должен выбросить ClaimNotFoundException, когда заявка не найдена")
        fun shouldThrowNoSuchElementExceptionWhenClaimIsNotFound() {
            val claimId = UUID.randomUUID()

            `when`(riskInsuranceClaimRepository.findById(claimId)).thenReturn(Optional.empty())

            assertThrows<ClaimNotFoundException> {
                riskInsuranceClaimServiceImpl.getInsuranceClaimResponse(claimId)
            }
        }

        @Test
        @DisplayName("Должен отправить заявление на получение страховой выплаты (Строительно-монтажные работы)\n")
        fun shouldAddConstructionInstallationInsuranceClaim() {
            val claimId = ConstantUtil.CLAIM_ID
            val claimAmount = BigDecimal("10000.00")
            val descriptionOfDamage = "nope"

            val constructionInstallationRequest = ConstructionInstallationRequest(
                riskAgreementId = claimId,
                claimAmount = claimAmount,
                descriptionOfDamage = descriptionOfDamage,
                dateOfIncident = LocalDate.of(2023, 10, 1),
                documents = emptyList()
            )


            val constructionInstallationResponse = ConstructionInstallationResponse(
                claimId = claimId,
                submissionDate = LocalDateTime.now(),
                message = MessageConst.CONSTRUCTION_INSTALLATION_MESSAGE_SUCCESS
            )

            `when`(constructionInstallationMapper.toEntity(constructionInstallationRequest))
                .thenReturn(insuranceClaim)
            `when`(constructionInstallationMapper.toDto(insuranceClaim)).thenReturn(
                constructionInstallationResponse
            )
            `when`(riskInsuranceClaimRepository.save(insuranceClaim)).thenReturn(insuranceClaim)

            val result =
                riskInsuranceClaimServiceImpl.submitConstructionInstallation(
                    constructionInstallationRequest
                )

            verify(constructionInstallationMapper).toEntity(constructionInstallationRequest)
            verify(riskInsuranceClaimRepository).save(insuranceClaim)

            assertNotNull(result)
            assertEquals(result.claimId, insuranceClaim.claimId)
        }

        @Test
        @DisplayName("Должен получать список заявлений на получение страховой выплаты по ID компании\n")
        fun getByCompanyIdSuccess() {
            val response = mock(InsuranceClaimResponse::class.java)
            `when`(
                riskInsuranceClaimRepository.findAllByRiskAgreementRiskInsuranceCompanyId(
                    ConstantUtil.COMPANY_ID
                )
            ).thenReturn(
                Collections.singletonList(
                    insuranceClaim
                )
            )
            `when`(insuranceClaimMapper.toDto(insuranceClaim)).thenReturn(response)

            val result = riskInsuranceClaimServiceImpl.getByCompanyId(ConstantUtil.COMPANY_ID)

            assertNotNull(result)
            assertEquals(1, result.size)
            assertEquals(response, result[0])
            verify(riskInsuranceClaimRepository).findAllByRiskAgreementRiskInsuranceCompanyId(
                ConstantUtil.COMPANY_ID
            )
            verify(insuranceClaimMapper).toDto(insuranceClaim)
        }

        @Test
        @DisplayName("Должен выбрасывать ClaimNotFoundException, когда заявления по ID компании не найдены\n")
        fun getByCompanyIdThrowNotFoundException() {
            `when`(
                riskInsuranceClaimRepository.findAllByRiskAgreementRiskInsuranceCompanyId(
                    ConstantUtil.COMPANY_ID
                )
            ).thenReturn(
                Collections.emptyList()
            )

            assertThrows<ClaimNotFoundException> {
                riskInsuranceClaimServiceImpl.getByCompanyId(
                    ConstantUtil.COMPANY_ID
                )
            }

            verify(riskInsuranceClaimRepository).findAllByRiskAgreementRiskInsuranceCompanyId(
                ConstantUtil.COMPANY_ID
            )
        }
    }
}
