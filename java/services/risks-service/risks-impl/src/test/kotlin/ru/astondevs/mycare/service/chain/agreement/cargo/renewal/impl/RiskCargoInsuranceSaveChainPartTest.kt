package ru.astondevs.mycare.service.chain.agreement.cargo.renewal.impl

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.model.entity.Cargo
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskCargoInsuranceSaveChainPart
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.dto.chain.RiskCargoRenewalChainDtoUtil
import ru.astondevs.mycare.util.model.CargoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil
import java.util.*

@ExtendWith(MockitoExtension::class)
class RiskCargoInsuranceSaveChainPartTest {
    @Mock
    private lateinit var insuranceRepository: RiskInsuranceRepository

    @Mock
    private lateinit var cargoRepository: CargoRepository

    @Mock
    lateinit var insuranceMapper: InsuranceDtoMapper

    @InjectMocks
    private lateinit var chainPart: RiskCargoInsuranceSaveChainPart

    private lateinit var processDto: RiskCargoRenewalChainDto

    @BeforeEach
    fun setup() {
        processDto = RiskCargoRenewalChainDtoUtil.getCompleteDto()
    }

    companion object {
        private lateinit var agreementId: UUID
        private lateinit var riskInsurance: RiskInsurance
        private lateinit var savedRiskInsurance: RiskInsurance
        private lateinit var cargo: Cargo
        private lateinit var savedCargo: Cargo

        @JvmStatic
        @BeforeAll
        fun init() {
            agreementId = ConstantUtil.AGREEMENT_ID
            riskInsurance = RiskInsuranceUtil.getInsuranceWithoutId()
            savedRiskInsurance = RiskInsuranceUtil.getInsurance()
            savedCargo = CargoUtil.getCargo()
            savedCargo.riskInsurance = riskInsurance
        }
    }

    @Test
    @DisplayName(
        "Успешное создание заявки на продление договора" +
                " для страхования грузов"
    )
    fun processSucsessfully() {
        cargo = processDto.oldCargo!!
        cargo.riskInsurance = riskInsurance

        whenever(insuranceMapper.toEntity(processDto.requestDto!!)).thenReturn(riskInsurance)
        whenever(insuranceRepository.save(riskInsurance)).thenReturn(savedRiskInsurance)
        whenever(cargoRepository.save(cargo)).thenReturn(savedCargo)

        val resultDto = chainPart.process(processDto)

        assertThat(savedRiskInsurance).isEqualTo(resultDto.newRiskInsurance)
        verify(insuranceMapper).toEntity(resultDto.requestDto!!)
        verify(insuranceRepository).save(riskInsurance)
        verify(cargoRepository).save(cargo)
    }
}