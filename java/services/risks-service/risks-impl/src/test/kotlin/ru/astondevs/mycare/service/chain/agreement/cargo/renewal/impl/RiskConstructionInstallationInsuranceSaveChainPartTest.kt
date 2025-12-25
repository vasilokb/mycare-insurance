package ru.astondevs.mycare.service.chain.agreement.cargo.renewal.impl

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.junit.jupiter.api.Test
import org.mockito.Mock
import org.mockito.Mockito.mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionInstallationRenewDto
import ru.astondevs.mycare.mapper.insurance.InsuranceDtoMapper
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.repository.RiskInsuranceRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskConstructionInstallationRenewalChainDto
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskConstructionInstallationInsuranceSaveChainPart
import java.math.BigDecimal
import java.util.UUID


@ExtendWith(MockitoExtension::class)
class RiskConstructionInstallationInsuranceSaveChainPartTest {
    @Mock
    lateinit var insuranceRepository: RiskInsuranceRepository
    @Mock
    lateinit var insuranceMapper: InsuranceDtoMapper

    @InjectMocks
    lateinit var chainPart: RiskConstructionInstallationInsuranceSaveChainPart

    @Test
    @DisplayName("Успешное создание заявки на продление договора" +
            " для страхования строительно-монтажных работ")
    fun createNewInsuranceWithParent() {
        val oldInsurance = mock(RiskInsurance::class.java).apply {
            whenever(companyId).thenReturn(UUID.randomUUID())
            whenever(sumInsured).thenReturn(BigDecimal.TEN)
            whenever(programType).thenReturn(ProgramType.CONSTR)
        }

        val requestDto = mock(RiskAgreementConstructionInstallationRenewDto::class.java)
        val newInsurance = mock(RiskInsurance::class.java)
        val savedInsurance = mock(RiskInsurance::class.java)

        whenever(insuranceMapper.toEntity(requestDto)).thenReturn(newInsurance)
        whenever(insuranceRepository.save(newInsurance)).thenReturn(savedInsurance)

        val dto = RiskConstructionInstallationRenewalChainDto(
            riskAgreementId = UUID.randomUUID(),
            requestDto = requestDto,
            oldRiskInsurance = oldInsurance
        )

        val result = chainPart.process(dto)

        assertEquals(savedInsurance, result.newRiskInsurance)
        verify(insuranceRepository).save(newInsurance)
    }
}