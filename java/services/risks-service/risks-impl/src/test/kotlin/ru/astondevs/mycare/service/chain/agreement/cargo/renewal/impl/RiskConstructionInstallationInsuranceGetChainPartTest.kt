package ru.astondevs.mycare.service.chain.agreement.cargo.renewal.impl

import org.junit.Assert
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.exception.ConstructionInstallationNotFoundException
import ru.astondevs.mycare.exception.InsuranceNotFoundException
import ru.astondevs.mycare.model.entity.ConstructionInstallation
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.repository.ConstructionInstallationRepository
import ru.astondevs.mycare.repository.RiskAgreementRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskConstructionInstallationRenewalChainDto
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskConstructionInstallationInsuranceGetChainPart
import ru.astondevs.mycare.util.constants.ExceptionMessage
import java.util.*

@ExtendWith(MockitoExtension::class)
class RiskConstructionInstallationInsuranceGetChainPartTest {

    @Mock lateinit var agreementRepository: RiskAgreementRepository
    @Mock lateinit var installationRepository: ConstructionInstallationRepository

    @InjectMocks
    lateinit var chainPart: RiskConstructionInstallationInsuranceGetChainPart

    @Test
    @DisplayName("Успешное получение старой insuranceId на продление договора" +
            " для страхования строительно-монтажных работ")
    fun returnOldInsuranceAndConstructionInstallation() {
        val insuranceId = UUID.randomUUID()
        val agreementId = UUID.randomUUID()
        val insurance = mock(RiskInsurance::class.java).apply {
            whenever(riskInsuranceId).thenReturn(insuranceId)
        }
        val installation = mock(ConstructionInstallation::class.java)

        whenever(agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId))
            .thenReturn(insurance)
        whenever(installationRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(insuranceId))
            .thenReturn(installation)

        val dto = RiskConstructionInstallationRenewalChainDto(riskAgreementId = agreementId)

        val result = chainPart.process(dto)

        assertEquals(insurance, result.oldRiskInsurance)
        assertEquals(installation, result.oldConstructionInstallation)
    }

    @Test
    @DisplayName("Не находит заявку по agreementId, выбрасывает исключение")
    fun returnThrowIfInsuranceNotFound() {
        val agreementId = UUID.randomUUID()
        whenever(agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId)).thenReturn(null)

        val dto = RiskConstructionInstallationRenewalChainDto(riskAgreementId = agreementId)

        assertThrows(InsuranceNotFoundException::class.java) {
            chainPart.process(dto)
        }
    }

    @Test
    @DisplayName("Если oldRiskInsurance без ID — кидает InsuranceNotFoundException и не лезет в construction repo")
    fun throwsIfOldRiskInsuranceIdIsNull() {

        val agreementId = UUID.randomUUID()
        val insurance = mock(RiskInsurance::class.java).apply {
            whenever(riskInsuranceId).thenReturn(null) // <-- ключевой момент
        }

        whenever(agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId))
            .thenReturn(insurance)

        val dto = RiskConstructionInstallationRenewalChainDto(riskAgreementId = agreementId)


        val ex = Assert.assertThrows(InsuranceNotFoundException::class.java) {
            chainPart.process(dto)
        }

        assert(ex.message?.contains(ExceptionMessage.INSURANCE_NOT_FOUND.value) == true)

        verify(agreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)

    }


    @Test
    @DisplayName("Не находит construction по riskInsuranceId, выбрасывает исключение")
    fun returnThrowIfConstructionNotFound() {
        val insuranceId = UUID.randomUUID()
        val agreementId = UUID.randomUUID()
        val insurance = mock(RiskInsurance::class.java).apply {
            whenever(riskInsuranceId).thenReturn(insuranceId)
        }

        whenever(agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId))
            .thenReturn(insurance)
        whenever(installationRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(insuranceId))
            .thenReturn(null)

        val dto = RiskConstructionInstallationRenewalChainDto(riskAgreementId = agreementId)

        assertThrows(ConstructionInstallationNotFoundException::class.java) {
            chainPart.process(dto)
        }
    }
}