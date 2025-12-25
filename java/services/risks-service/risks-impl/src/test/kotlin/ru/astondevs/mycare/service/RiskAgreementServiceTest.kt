package ru.astondevs.mycare.service

import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.Mockito.mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verifyNoInteractions
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.spy
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoMoreInteractions
import org.mockito.kotlin.whenever
import org.springframework.test.annotation.DirtiesContext
import ru.astondevs.mycare.dto.insurance.CargoAgreementResponseDto
import ru.astondevs.mycare.dto.shared.ConstructionInstallationDto
import ru.astondevs.mycare.dto.shared.RiskAgreementDto
import ru.astondevs.mycare.dto.shared.RiskInsuranceDto
import ru.astondevs.mycare.exception.AgreementNotFoundException
import ru.astondevs.mycare.exception.CargoNotFoundException
import ru.astondevs.mycare.exception.ClaimNotFoundException
import ru.astondevs.mycare.mapper.agreement.AgreementMapper
import ru.astondevs.mycare.mapper.insurance.ConstructionInstallationDtoMapper
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.mapper.insuranceclaim.ClaimDocumentMapperAbs
import ru.astondevs.mycare.mapper.insuranceclaim.InsuranceClaimMapper
import ru.astondevs.mycare.model.entity.RiskAgreement
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.model.enums.PaymentStatus
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.repository.*
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskCargoRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.RiskConstructionInstallationRenewalChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskCargoInsuranceGetChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskCargoInsuranceSaveChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskConstructionInstallationInsuranceGetChainPart
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskConstructionInstallationInsuranceSaveChainPart
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.MockitoHelper
import ru.astondevs.mycare.util.constants.MessageConst
import ru.astondevs.mycare.util.dto.request.ClaimDocumentDtoUtil
import ru.astondevs.mycare.util.dto.request.InsuranceClaimReviewRequestDtoUtil
import ru.astondevs.mycare.util.dto.request.RiskAgreementCargoRenewDtoUtil
import ru.astondevs.mycare.util.dto.request.RiskAgreementConstructionInstallationRenewDtoUtil
import ru.astondevs.mycare.util.dto.response.InsuranceClaimReviewResponseDtoUtil
import ru.astondevs.mycare.util.model.*
import java.time.LocalDate
import java.util.*


/**
 * Модульные тесты для [RiskAgreementService]
 *
 * @author Aleksandr Bratchin
 */
@ExtendWith(MockitoExtension::class)
class RiskAgreementServiceTest {

    @InjectMocks
    private lateinit var riskAgreementService: RiskAgreementService

    @Mock
    private lateinit var riskAgreementRepository: RiskAgreementRepository

    @Mock
    private lateinit var riskInsuranceRepository: RiskInsuranceRepository

    @Mock
    private lateinit var riskInsuranceClaimRepository: RiskInsuranceClaimRepository

    @Mock
    private lateinit var riskClaimDocumentRepository: ClaimDocumentRepository

    @Mock
    private lateinit var cargoRepository: CargoRepository

    @Mock
    private lateinit var constructionInstallationRepository: ConstructionInstallationRepository

    @Mock
    private lateinit var constructionRepository: ConstructionInstallationRepository

    @Mock
    private lateinit var agreementMapper: AgreementMapper

    @Mock
    private lateinit var insuranceClaimMapper: InsuranceClaimMapper

    @Mock
    private lateinit var claimDocumentMapperAbs: ClaimDocumentMapperAbs

    @Mock
    private lateinit var constructionInstallationDtoMapper: ConstructionInstallationDtoMapper

    @Mock
    private lateinit var riskInsuranceMapper: InsuranceDtoMapper

    @Mock
    private lateinit var riskCargoRenewalChainPart: List<RiskCargoRenewalChainPart>

    @Mock
    private lateinit var riskConstructionInstallationRenewalChainPart:
            List<RiskConstructionInstallationRenewalChainPart>

    @BeforeEach
    fun setUp() {
        riskAgreementService = RiskAgreementService(
            riskAgreementRepository,
            riskInsuranceRepository,
            riskInsuranceClaimRepository,
            riskClaimDocumentRepository,
            cargoRepository,
            constructionInstallationRepository,
            agreementMapper,
            insuranceClaimMapper,
            riskInsuranceMapper,
            claimDocumentMapperAbs,
            constructionInstallationDtoMapper,
            riskCargoRenewalChainPart,
            riskConstructionInstallationRenewalChainPart
        )
    }



    @Test
    @DisplayName("Ошибка: если riskInsurance не найден — бросает AgreementNotFoundException и не сохраняет")
    fun createCargoRiskAgreement_notFound() {

        val riskInsuranceId = UUID.randomUUID()
        whenever(riskInsuranceRepository.findById(riskInsuranceId))
            .thenReturn(Optional.empty())


        val ex = assertThrows<AgreementNotFoundException> {
            riskAgreementService.createCargoRiskAgreement(riskInsuranceId)
        }

        assertTrue(ex.message?.contains(riskInsuranceId.toString()) == true)

        verify(riskInsuranceRepository).findById(riskInsuranceId)
        verifyNoInteractions(riskAgreementRepository)
        verifyNoMoreInteractions(riskInsuranceRepository)
    }


    @Test
    @DisplayName("Успех: создаёт RiskAgreement с корректным номером и riskInsurance")
    fun createCargoRiskAgreement_success() {
        val riskInsuranceId = UUID.randomUUID()
        val riskInsurance = mock(RiskInsurance::class.java)

        whenever(riskInsuranceRepository.findById(riskInsuranceId))
            .thenReturn(Optional.of(riskInsurance))

        whenever(riskAgreementRepository.generateAgreementNumber(ProgramType.CARGO.prefix))
            .thenReturn("CARGO-001")

        val persistedId = UUID.randomUUID()

        whenever(riskAgreementRepository.save(any<RiskAgreement>()))
            .thenAnswer { inv ->
                val arg = inv.getArgument<RiskAgreement>(0)
                arg.apply { riskAgreementId = persistedId } // имитируем сохранение
            }

        val dto = riskAgreementService.createCargoRiskAgreement(riskInsuranceId)

        verify(riskAgreementRepository).generateAgreementNumber(ProgramType.CARGO.prefix)

        assertEquals(persistedId, dto.riskAgreementId)
    }

    @Test
    @DisplayName("Продление заявки на страхование груза")
    fun renewCargoAgreement() {
        val chainPart1 =
            spy(RiskCargoInsuranceGetChainPart(riskAgreementRepository, cargoRepository))
        val chainPart2 = spy(
            RiskCargoInsuranceSaveChainPart(
                riskInsuranceRepository,
                riskInsuranceMapper,
                cargoRepository
            )
        )
        riskAgreementService = RiskAgreementService(
            riskAgreementRepository,
            riskInsuranceRepository,
            riskInsuranceClaimRepository,
            riskClaimDocumentRepository,
            cargoRepository,
            constructionInstallationRepository,
            agreementMapper,
            insuranceClaimMapper,
            riskInsuranceMapper,
            claimDocumentMapperAbs,
            constructionInstallationDtoMapper,
            listOf(chainPart1, chainPart2),
            riskConstructionInstallationRenewalChainPart
        )

        val agreementId = ConstantUtil.AGREEMENT_ID
        val requestDto = RiskAgreementCargoRenewDtoUtil.getRiskAgreementCargoRenewDto()
        val insurance = RiskInsuranceUtil.getInsurance()
        val cargo = CargoUtil.getCargo()

        whenever(
            riskAgreementRepository
                .findRiskInsuranceByRiskAgreementId(agreementId)
        ).thenReturn(
            insurance
        )
        whenever(
            cargoRepository
                .findCargoByRiskInsuranceRiskInsuranceId(insurance.riskInsuranceId!!)
        ).thenReturn(
            cargo
        )
        whenever(riskInsuranceMapper.toEntity(requestDto)).thenReturn(insurance)
        whenever(riskInsuranceRepository.save(insurance)).thenReturn(insurance)
        whenever(cargoRepository.save(cargo)).thenReturn(cargo)


        val result = riskAgreementService.renewCargoAgreement(agreementId, requestDto)

        assert(insurance.riskInsuranceId == result.riskInsuranceId)

        verify(chainPart1).process(any())
        verify(chainPart2).process(any())
        verify(riskAgreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)
        verify(cargoRepository).findCargoByRiskInsuranceRiskInsuranceId(insurance.riskInsuranceId!!)
        verify(riskInsuranceMapper).toEntity(requestDto)
        verify(riskInsuranceRepository).save(insurance)
        verify(cargoRepository).save(cargo)
    }

    @Test
    @DisplayName("Продление заявки на страхование строительно-монтажных работ")
    fun renewConstructionAgreement() {
        val chainPart1 =
            spy(
                RiskConstructionInstallationInsuranceGetChainPart(
                    riskAgreementRepository,
                    constructionRepository
                )
            )
        val chainPart2 = spy(
            RiskConstructionInstallationInsuranceSaveChainPart(
                riskInsuranceRepository,
                riskInsuranceMapper
            )
        )
        riskAgreementService = RiskAgreementService(
            riskAgreementRepository,
            riskInsuranceRepository,
            riskInsuranceClaimRepository,
            riskClaimDocumentRepository,
            cargoRepository,
            constructionInstallationRepository,
            agreementMapper,
            insuranceClaimMapper,
            riskInsuranceMapper,
            claimDocumentMapperAbs,
            constructionInstallationDtoMapper,
            riskCargoRenewalChainPart,
            listOf(chainPart1, chainPart2)
        )

        val agreementId = ConstantUtil.AGREEMENT_ID
        val requestDto = RiskAgreementConstructionInstallationRenewDtoUtil
            .getRiskAgreementConstructionInstallationRenewDto()
        val insurance = RiskInsuranceUtil.getInsurance()
        val construction = ConstructionInstallationUtil.getConstructionInstallation()

        whenever(
            riskAgreementRepository
                .findRiskInsuranceByRiskAgreementId(agreementId)
        ).thenReturn(
            insurance
        )
        whenever(
            constructionRepository
                .findConstructionInstallationByRiskInsuranceRiskInsuranceId(insurance.riskInsuranceId!!)
        ).thenReturn(
            construction
        )
        whenever(riskInsuranceMapper.toEntity(requestDto)).thenReturn(insurance)
        whenever(riskInsuranceRepository.save(insurance)).thenReturn(insurance)


        val result = riskAgreementService
            .renewConstructionInstallationAgreement(agreementId, requestDto)

        assert(insurance.riskInsuranceId == result.riskInsuranceId)

        verify(chainPart1).process(any())
        verify(chainPart2).process(any())
        verify(riskAgreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)
        verify(constructionRepository)
            .findConstructionInstallationByRiskInsuranceRiskInsuranceId(insurance.riskInsuranceId!!)
        verify(riskInsuranceMapper).toEntity(requestDto)
        verify(riskInsuranceRepository).save(insurance)
    }


    @Nested
    @DisplayName("Создание договора страхования")
    inner class CreateRiskAgreementTests {

        @Test
        @DisplayName("Успешное создание договора для страхования строительно-монтажных работ")
        fun shouldCreateRiskAgreement() {
            val riskInsuranceId = UUID.randomUUID()
            val agreementExpectedId = UUID.randomUUID()
            val riskInsurance = mock(RiskInsurance::class.java)
            val expectedAgreementNumber = "RSK-1230010001"
            val mockRiskInsurance = mock(RiskInsurance::class.java)

            Mockito.`when`(riskInsuranceRepository.findById(riskInsuranceId))
                .thenReturn(Optional.of(riskInsurance))
            Mockito.`when`(riskAgreementRepository.generateAgreementNumber(ProgramType.CONSTR.prefix))
                .thenReturn(expectedAgreementNumber)
            val expectedAgreement = RiskAgreement(
                riskAgreementId = agreementExpectedId,
                riskInsurance = mockRiskInsurance,
                date = LocalDate.now(),
                isActive = false,
                paymentStatus = PaymentStatus.PENDING,
                agreementNumber = expectedAgreementNumber,
                insuranceClaims = emptyList()
            )
            Mockito.`when`(riskAgreementRepository.save(any())).thenReturn(expectedAgreement)


            val riskAgreementResult = riskAgreementService.createRiskAgreement(riskInsuranceId)

            assertEquals(agreementExpectedId, riskAgreementResult.riskAgreementId)
        }

        @Test
        @DisplayName("Должен выбросить NoSuchElementException, когда страховка не найдена")
        fun shouldThrowAgreementNotFoundExceptionWhenInsuranceNotFound() {
            val riskInsuranceId = UUID.randomUUID()

            Mockito.`when`(riskInsuranceRepository.findById(riskInsuranceId))
                .thenReturn(Optional.empty())

            assertThrows<AgreementNotFoundException> {
                riskAgreementService.createRiskAgreement(
                    riskInsuranceId
                )
            }
        }

        /**
         * Успешное получение информации о заявлении на страховую выплату.
         */
        @Test
        @DisplayName("Должен вернуть список полисов, если информация найдена")
        fun shouldReturnAgreementByCompany() {
            val companyId = UUID.randomUUID()
            val riskAgreementList = RiskAgreementUtil.getAgreements()

            val riskAgreementCompanyResponseDtoList =
                RiskAgreementUtil.getRiskAgreementCompanyResponseDtoList()

            Mockito.`when`(
                riskAgreementRepository.getRiskAgreementsByRiskInsuranceCompanyId(
                    companyId
                )
            )
                .thenReturn(riskAgreementList)
            Mockito.`when`(agreementMapper.toDto(riskAgreementList))
                .thenReturn(riskAgreementCompanyResponseDtoList)

            val actualResponse = riskAgreementService.getRiskAgreementsByCompanyId(companyId)

            assert(actualResponse.get(0).riskAgreementId.equals(ConstantUtil.AGREEMENT_ID))
        }

        /**
         * Исключение [AgreementNotFoundException] при отсутствии полисов.
         */
        @Test
        @DisplayName("Должен выбросить NoSuchElementException, когда полисы не найдены")
        fun shouldThrowNoSuchElementExceptionWhenAgreementsFound() {
            val companyId = UUID.randomUUID()

            Mockito.`when`(
                riskAgreementRepository.getRiskAgreementsByRiskInsuranceCompanyId(
                    companyId
                )
            )
                .thenReturn(emptyList())

            assertThrows<AgreementNotFoundException> {
                riskAgreementService.getRiskAgreementsByCompanyId(companyId)
            }
        }

        @Test
        @DisplayName("Рассмотрение заявки должно пройти успешно")
        fun shouldSuccessfullyReviewInsuranceClaim() {
            val riskAgreementId = ConstantUtil.AGREEMENT_ID
            val claimId = ConstantUtil.CLAIM_ID
            val requestBody =
                InsuranceClaimReviewRequestDtoUtil.getInsuranceClaimReviewRequestDtoUtil()
            val responseBody =
                InsuranceClaimReviewResponseDtoUtil.getInsuranceClaimReviewResponseDto()
            val insuranceClaim = RiskInsuranceClaimUtil.getInsuranceClaim()
            val claimDocumentList = ClaimDocumentUtil.getClamDocumentList()
            val claimDocumentDtoList = ClaimDocumentDtoUtil.getClaimDocumentDtoList()

            Mockito.`when`(riskInsuranceClaimRepository.findById(claimId))
                .thenReturn(Optional.of(insuranceClaim))
            Mockito.`when`(riskInsuranceClaimRepository.save(insuranceClaim))
                .thenReturn(insuranceClaim)
            Mockito.`when`(riskClaimDocumentRepository.saveAll(claimDocumentList))
                .thenReturn(claimDocumentList)
            Mockito.`when`(insuranceClaimMapper.toEntity(requestBody, riskAgreementId, claimId))
                .thenReturn(insuranceClaim)
            Mockito.`when`(claimDocumentMapperAbs.toEntity(claimDocumentDtoList, insuranceClaim))
                .thenReturn(claimDocumentList)
            Mockito.`when`(insuranceClaimMapper.toClaimReviewResponseDto(insuranceClaim))
                .thenReturn(responseBody)

            riskAgreementService.reviewInsuranceClaim(riskAgreementId, claimId, requestBody)

            Mockito.verify(riskInsuranceClaimRepository).findById(claimId)
            Mockito.verify(riskInsuranceClaimRepository).save(insuranceClaim)
            Mockito.verify(riskClaimDocumentRepository).saveAll(claimDocumentList)
            Mockito.verify(insuranceClaimMapper).toEntity(requestBody, riskAgreementId, claimId)
            Mockito.verify(claimDocumentMapperAbs).toEntity(claimDocumentDtoList, insuranceClaim)
            Mockito.verify(insuranceClaimMapper).toClaimReviewResponseDto(insuranceClaim)

            assertTrue(responseBody.claimId == claimId)
            assertTrue(responseBody.message == MessageConst.CLAIM_APPROVED)
        }

        @Test
        @DisplayName("Рассмотрение заявки должно завершиться с ошибкой, если заявка не найдена")
        fun shouldFailWhenBoClaimIsFoundForReview() {
            val claimId = UUID.randomUUID()
            val riskAgreementId = UUID.randomUUID()
            val requestBody =
                InsuranceClaimReviewRequestDtoUtil.getInsuranceClaimReviewRequestDtoUtil()

            Mockito.`when`(riskInsuranceClaimRepository.findById(claimId))
                .thenReturn(Optional.empty())

            assertThrows<ClaimNotFoundException> {
                riskAgreementService.reviewInsuranceClaim(riskAgreementId, claimId, requestBody)
            }

            Mockito.verify(riskInsuranceClaimRepository).findById(claimId)
            Mockito.verify(riskInsuranceClaimRepository, never()).save(MockitoHelper.anyObject())
            Mockito.verify(riskClaimDocumentRepository, never())
                .saveAll(listOf(MockitoHelper.anyObject()))
        }

        @Test
        @DisplayName("Должен вернуть подробную информацию да страхового полиса (груз) успешно")
        fun shouldGetCargoAgreementSuccessfully() {
            val riskAgreementId = UUID.randomUUID()
            val agreement = RiskAgreementUtil.getAgreement()
            val cargo = CargoUtil.getCargo()
            val riskInsuranceId = agreement.riskInsurance.riskInsuranceId

            val cargoAgreementResponseDto: CargoAgreementResponseDto =
                RiskAgreementUtil.getCargoAgreementResponseDto()

            Mockito.`when`(riskAgreementRepository.findById(riskAgreementId))
                .thenReturn(Optional.of(agreement))
            Mockito.`when`(cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(riskInsuranceId!!))
                .thenReturn(cargo)
            Mockito.`when`(agreementMapper.toDto(agreement, cargo))
                .thenReturn(cargoAgreementResponseDto)

            val actualResponse = riskAgreementService.getCargoAgreement(riskAgreementId)

            Mockito.verify(riskAgreementRepository).findById(riskAgreementId)
            Mockito.verify(cargoRepository).findCargoByRiskInsuranceRiskInsuranceId(riskInsuranceId)
            Mockito.verify(agreementMapper).toDto(agreement, cargo)

            assertEquals(
                actualResponse.riskAgreement.agreementNumber,
                RiskAgreementUtil.DUMMY_AGREEMENT_NUMBER
            )
        }

        @Test
        @DisplayName("Должен выбросить AgreementNotFoundException, когда полис для груза не найден")
        fun shouldThrowAgreementNotFoundExceptionWhenCargoAgreementNotFound() {
            val riskAgreementId = UUID.randomUUID()

            Mockito.`when`(riskAgreementRepository.findById(riskAgreementId))
                .thenReturn(Optional.empty())

            assertThrows<AgreementNotFoundException> {
                riskAgreementService.getCargoAgreement(riskAgreementId)
            }

            Mockito.verify(riskAgreementRepository).findById(riskAgreementId)
            Mockito.verify(cargoRepository, never())
                .findCargoByRiskInsuranceRiskInsuranceId(MockitoHelper.anyObject())
        }

        @Test
        fun getConstructionInstallationAgreementSuccess() {
            val riskAgreementId = UUID.randomUUID()
            val agreement = RiskAgreementUtil.getAgreement()
            val construction = ConstructionInstallationUtil.getConstructionInstallation()
            val riskInsuranceId = agreement.riskInsurance.riskInsuranceId!!
            val agreementDto = RiskAgreementDto(
                agreement.agreementNumber,
                agreement.date,
                agreement.isActive,
                agreement.paymentStatus
            )
            val insuranceDto = RiskInsuranceDto(
                agreement.riskInsurance.startDate,
                agreement.riskInsurance.endDate,
                agreement.riskInsurance.cost,
                agreement.riskInsurance.sumInsured!!,
                agreement.riskInsurance.paymentFrequency,
                agreement.riskInsurance.paymentSum,
                agreement.riskInsurance.programType
            )
            val constructionDto = ConstructionInstallationDto(
                construction.constructionType,
                construction.constructionSquare,
                construction.constructionCost,
                construction.constructionRegion
            )

            Mockito.`when`(riskAgreementRepository.findById(riskAgreementId))
                .thenReturn(Optional.of(agreement))
            Mockito.`when`(
                constructionInstallationRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(
                    riskInsuranceId
                )
            ).thenReturn(construction)
            Mockito.`when`(agreementMapper.toResponseDto(agreement)).thenReturn(agreementDto)
            Mockito.`when`(riskInsuranceMapper.toDto(agreement.riskInsurance))
                .thenReturn(insuranceDto)
            Mockito.`when`(constructionInstallationDtoMapper.toDto(construction))
                .thenReturn(constructionDto)

            val result = riskAgreementService.getConstructionInstallationAgreement(riskAgreementId)

            assertEquals(agreement.agreementNumber, result.riskAgreement.agreementNumber)

            Mockito.verify(riskAgreementRepository).findById(riskAgreementId)
            Mockito.verify(constructionInstallationRepository)
                .findConstructionInstallationByRiskInsuranceRiskInsuranceId(riskInsuranceId)
        }

        @Test
        @DisplayName("Должен выбросить AgreementNotFoundException, когда договор не найден по ID")
        fun getConstructionInstallationAgreementThrowNPEWhenAgreementNotFound() {
            val riskAgreementId = UUID.randomUUID()

            Mockito.`when`(riskAgreementRepository.findById(riskAgreementId))
                .thenReturn(Optional.empty())

            assertThrows<AgreementNotFoundException> {
                riskAgreementService.getConstructionInstallationAgreement(riskAgreementId)
            }

            Mockito.verify(riskAgreementRepository).findById(riskAgreementId)
        }

        @Test
        fun getConstructionInstallationAgreementThrowNPEWhenConstructionNotFound() {
            val riskAgreementId = UUID.randomUUID()
            val agreement = RiskAgreementUtil.getAgreement()
            val riskInsuranceId = agreement.riskInsurance.riskInsuranceId!!

            Mockito.`when`(riskAgreementRepository.findById(riskAgreementId))
                .thenReturn(Optional.of(agreement))
            Mockito.`when`(
                constructionInstallationRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(
                    riskInsuranceId
                )
            ).thenReturn(null)

            assertThrows<CargoNotFoundException> {
                riskAgreementService.getConstructionInstallationAgreement(riskAgreementId)
            }

            Mockito.verify(riskAgreementRepository).findById(riskAgreementId)
            Mockito.verify(constructionInstallationRepository)
                .findConstructionInstallationByRiskInsuranceRiskInsuranceId(riskInsuranceId)
        }
    }
}
