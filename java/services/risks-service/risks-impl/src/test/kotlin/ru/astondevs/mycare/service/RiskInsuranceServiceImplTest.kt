package ru.astondevs.mycare.service

import jakarta.persistence.EntityNotFoundException
import java.util.Optional
import java.util.UUID
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.any
import org.mockito.kotlin.spy
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.insurance.PolicyInsuranceDto
import ru.astondevs.mycare.dto.insurance.RiskInsuranceUpdateStatusDto
import ru.astondevs.mycare.mapper.insurance.CargoMapper
import ru.astondevs.mycare.mapper.insurance.ConstructionInstallationDtoMapper
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.mapper.insurance.PolicyInsuranceMapper
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.repository.ConstructionInstallationRepository
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.insurance.cargo.creation.RiskCargoCreationChainPart
import ru.astondevs.mycare.service.chain.insurance.cargo.creation.impl.RiskCargoChainPart
import ru.astondevs.mycare.service.chain.insurance.cargo.creation.impl.RiskCargoInsuranceChainPart
import ru.astondevs.mycare.service.chain.insurance.construction.creation.RiskConstructionCreationChainPart
import ru.astondevs.mycare.service.chain.insurance.construction.creation.impl.RiskConstructionChainPart
import ru.astondevs.mycare.service.chain.insurance.construction.creation.impl.RiskConstructionInsuranceChainPart
import ru.astondevs.mycare.service.impl.RiskInsuranceServiceImpl
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.dto.request.CargoInsuranceCreateDtoUtil
import ru.astondevs.mycare.util.dto.request.ConstructionInstallationInsuranceDtoUtil
import ru.astondevs.mycare.util.dto.request.RiskInsuranceUpdateStatusDtoUtil
import ru.astondevs.mycare.util.model.CargoUtil
import ru.astondevs.mycare.util.model.ConstructionInstallationUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil

/**
 * Модульные тесты для [RiskInsuranceServiceImpl]
 *
 * @author Aleksandr Bratchin
 */
@ExtendWith(MockitoExtension::class)
class RiskInsuranceServiceImplTest {

    @Mock
    lateinit var riskInsuranceRepository: RiskInsuranceRepository

    @Mock
    lateinit var cargoRepository: CargoRepository

    @Mock
    lateinit var cargoMapper: CargoMapper

    @Mock
    lateinit var constructionInstallationDtoMapper: ConstructionInstallationDtoMapper

    @Mock
    lateinit var insuranceDtoMapper: InsuranceDtoMapper

    @Mock
    lateinit var constructionInstallationRepository: ConstructionInstallationRepository

    @Mock
    lateinit var policyInsuranceMapper: PolicyInsuranceMapper

    @Mock
    lateinit var riskConstructionChainParts: List<RiskConstructionCreationChainPart>

    @Mock
    lateinit var riskCargoChainParts: List<RiskCargoCreationChainPart>

    @InjectMocks
    lateinit var riskInsuranceServiceImpl: RiskInsuranceServiceImpl

    @BeforeEach
    fun setUp() {
        riskInsuranceServiceImpl = RiskInsuranceServiceImpl(
            riskInsuranceRepository,
            policyInsuranceMapper,
            riskConstructionChainParts,
            riskCargoChainParts,
            insuranceDtoMapper
        )
    }

    @Test
    @DisplayName("Создание заявки полиса страхования грузов")
    fun createCargoInsurance() {
        val chainPart1 =
            spy(RiskCargoInsuranceChainPart(riskInsuranceRepository, insuranceDtoMapper))
        val chainPart2 = spy(RiskCargoChainPart(cargoRepository, cargoMapper))
        riskInsuranceServiceImpl = RiskInsuranceServiceImpl(
            riskInsuranceRepository,
            policyInsuranceMapper,
            emptyList(),
            listOf(chainPart1, chainPart2),
            insuranceDtoMapper
        )

        val requestDto = CargoInsuranceCreateDtoUtil.getCargoInsuranceCreateDto()
        val insurance = RiskInsuranceUtil.getInsurance()
        val cargo = CargoUtil.getCargo()

        whenever(insuranceDtoMapper.toEntity(requestDto.riskInsurance!!)).thenReturn(insurance)
        whenever(riskInsuranceRepository.save(insurance)).thenReturn(insurance)
        whenever(cargoMapper.toEntity(requestDto.cargoInsurance!!)).thenReturn(cargo)
        whenever(cargoRepository.save(cargo)).thenReturn(cargo)

        val result = riskInsuranceServiceImpl.createCargoInsurance(requestDto)

        assert(insurance.riskInsuranceId == result.riskInsuranceId)

        verify(chainPart1).process(any())
        verify(chainPart2).process(any())
        verify(riskInsuranceRepository).save(insurance)
        verify(cargoRepository).save(cargo)
        verify(insuranceDtoMapper).toEntity(requestDto.riskInsurance!!)
        verify(cargoMapper).toEntity(requestDto.cargoInsurance!!)
    }

    @Test
    @DisplayName("Создание заявки полиса страхования строительно-монтажных работ")
    fun createConstructionInsurance() {
        val chainPart1 =
            spy(RiskConstructionInsuranceChainPart(riskInsuranceRepository, insuranceDtoMapper))
        val chainPart2 = spy(
            RiskConstructionChainPart(
                constructionInstallationRepository,
                constructionInstallationDtoMapper
            )
        )
        riskInsuranceServiceImpl = RiskInsuranceServiceImpl(
            riskInsuranceRepository,
            policyInsuranceMapper,
            listOf(chainPart1, chainPart2),
            emptyList(),
            insuranceDtoMapper
        )

        val requestDto = ConstructionInstallationInsuranceDtoUtil.getDto()
        val insurance = RiskInsuranceUtil.getInsurance()
        val construction = ConstructionInstallationUtil.getConstructionInstallation()

        whenever(insuranceDtoMapper.toEntity(requestDto.riskInsurance!!)).thenReturn(insurance)
        whenever(riskInsuranceRepository.save(insurance)).thenReturn(insurance)
        whenever(constructionInstallationDtoMapper.toEntity(requestDto.constructionInstallation!!)).thenReturn(construction)
        whenever(constructionInstallationRepository.save(construction)).thenReturn(construction)

        val result = riskInsuranceServiceImpl.createConstructionInstallationInsurance(requestDto)

        assert(insurance.riskInsuranceId == result.riskInsuranceId)

        verify(chainPart1).process(any())
        verify(chainPart2).process(any())
        verify(riskInsuranceRepository).save(insurance)
        verify(constructionInstallationRepository).save(construction)
        verify(insuranceDtoMapper).toEntity(requestDto.riskInsurance!!)
        verify(constructionInstallationDtoMapper).toEntity(requestDto.constructionInstallation!!)
    }

    @Nested
    @DisplayName("Изменение заявки полиса страхования грузов (отклонение/одобрение)")
    inner class UpdateInsuranceStatusTests {

        private lateinit var riskInsuranceId: UUID
        private lateinit var riskInsuranceUpdateStatusDto: RiskInsuranceUpdateStatusDto

        @BeforeEach
        fun setUp() {
            riskInsuranceId = ConstantUtil.INSURANCE_ID
            riskInsuranceUpdateStatusDto =
                RiskInsuranceUpdateStatusDtoUtil.getRiskInsuranceUpdateStatusDto()
        }

        @Test
        @DisplayName("Тест на успешное изменение заявки полиса страхования грузов (отклонение/одобрение)")
        fun updateInsuranceStatus() {
            val riskInsurance = mock(RiskInsurance::class.java)
            `when`(riskInsuranceRepository.findById(riskInsuranceId))
                .thenReturn(Optional.of(riskInsurance))
            `when`(
                insuranceDtoMapper.updateEntityFromDto(
                    riskInsuranceUpdateStatusDto,
                    riskInsurance
                )
            )
                .thenReturn(riskInsurance)

            val actualResponse = riskInsuranceServiceImpl
                .updateInsuranceStatus(riskInsuranceId, riskInsuranceUpdateStatusDto)

            assertThat(actualResponse).isNotNull
            assert(actualResponse.riskInsuranceId == riskInsuranceId)
            verify(riskInsuranceRepository).save(riskInsurance)
        }

        @Test
        @DisplayName("Тест должен вернуть EntityNotFoundException при отсутсвии заявки для изменения")
        fun updateInsuranceStatusThrowException() {
            val notRiskInsuranceId = UUID.randomUUID()
            `when`(riskInsuranceRepository.findById(notRiskInsuranceId))
                .thenReturn(Optional.empty())

            assertThrows<EntityNotFoundException> {
                riskInsuranceServiceImpl.updateInsuranceStatus(
                    notRiskInsuranceId, riskInsuranceUpdateStatusDto
                )
            }
        }
    }


    @Test
    @DisplayName("Должен вернуть список полисов, если компания существует")
    fun getPolicyInsurance() {
        val companyId = UUID.randomUUID()
        val riskInsurance = mock(RiskInsurance::class.java)
        val policyInsuranceDto = mock(PolicyInsuranceDto::class.java)

        `when`(riskInsuranceRepository.getPolicyInsuranceByCompanyId(companyId)).thenReturn(
            listOf(riskInsurance)
        )
        `when`(policyInsuranceMapper.toDto(riskInsurance)).thenReturn(policyInsuranceDto)

        val actualResponse = riskInsuranceServiceImpl.getPolicyInsurance(companyId)

        assertThat(actualResponse).isEqualTo(listOf(policyInsuranceDto))
        verify(riskInsuranceRepository).getPolicyInsuranceByCompanyId(companyId)
        verify(policyInsuranceMapper).toDto(riskInsurance)
    }
}
