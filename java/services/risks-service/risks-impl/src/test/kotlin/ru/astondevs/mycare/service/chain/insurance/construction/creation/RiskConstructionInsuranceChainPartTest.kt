package ru.astondevs.mycare.service.chain.insurance.construction.creation

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto
import ru.astondevs.mycare.service.chain.insurance.construction.creation.impl.RiskConstructionInsuranceChainPart
import ru.astondevs.mycare.util.dto.chain.RiskConstructionCreationChainDtoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil

@ExtendWith(MockitoExtension::class)
class RiskConstructionInsuranceChainPartTest {

    @Mock
    private lateinit var insuranceRepository: RiskInsuranceRepository

    @Mock
    private lateinit var insuranceMapper: InsuranceDtoMapper

    @InjectMocks
    private lateinit var chainPart: RiskConstructionInsuranceChainPart

    private lateinit var processDto: RiskConstructionCreationChainDto

    @BeforeEach
    fun setup() {
        processDto = RiskConstructionCreationChainDtoUtil.getDto()
    }

    @Test
    fun processSuccessfully() {
        val riskInsurance = RiskInsuranceUtil.getInsuranceWithoutId()
        val savedRiskInsurance = RiskInsuranceUtil.getInsurance()

        whenever(insuranceMapper.toEntity(processDto.requestDto?.riskInsurance!!)).thenReturn(
            riskInsurance
        )
        whenever(insuranceRepository.save(riskInsurance)).thenReturn(
            savedRiskInsurance
        )

        val resultDto = chainPart.process(processDto)

        assert(resultDto.insurance == savedRiskInsurance)
        verify(insuranceMapper).toEntity(processDto.requestDto?.riskInsurance!!)
        verify(insuranceRepository).save(riskInsurance)
    }
}