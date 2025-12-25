package ru.astondevs.mycare.service.chain.agreement.cargo.renewal.impl

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.Assert.assertThrows
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.mockito.InjectMocks
import org.mockito.Mock
import org.mockito.Mockito.mock
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever
import ru.astondevs.mycare.exception.CargoNotFoundException
import ru.astondevs.mycare.exception.InsuranceNotFoundException
import ru.astondevs.mycare.model.entity.Cargo
import ru.astondevs.mycare.model.entity.RiskInsurance
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.ProgramType
import ru.astondevs.mycare.repository.CargoRepository
import ru.astondevs.mycare.repository.RiskAgreementRepository
import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto
import ru.astondevs.mycare.service.chain.agreement.renewal.impl.RiskCargoInsuranceGetChainPart
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.constants.ExceptionMessage
import ru.astondevs.mycare.util.dto.chain.RiskCargoRenewalChainDtoUtil
import ru.astondevs.mycare.util.model.CargoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil
import java.math.BigDecimal
import java.text.MessageFormat
import java.time.LocalDate
import java.util.*

@ExtendWith(MockitoExtension::class)
class RiskCargoInsuranceGetChainPartTest {

    @Mock
    private lateinit var agreementRepository: RiskAgreementRepository

    @Mock
    private lateinit var cargoRepository: CargoRepository

    @InjectMocks
    private lateinit var chainPart: RiskCargoInsuranceGetChainPart

    private lateinit var processDto: RiskCargoRenewalChainDto
    private lateinit var expectedDto: RiskCargoRenewalChainDto

    @BeforeEach
    fun setup() {
        processDto = RiskCargoRenewalChainDtoUtil.getInitialDto()
        expectedDto = RiskCargoRenewalChainDtoUtil.getCompleteDto()
    }

    companion object {
        private lateinit var agreementId: UUID
        private lateinit var riskInsurance: RiskInsurance
        private lateinit var cargo: Cargo

        @JvmStatic
        @BeforeAll
        fun init() {
            agreementId = ConstantUtil.AGREEMENT_ID
            riskInsurance = RiskInsuranceUtil.getInsurance()
            cargo = CargoUtil.getCargo()
        }
    }

    @Test
    @DisplayName(
        "Успешное получение старой insuranceId на продление договора" +
                " для страхования грузов"
    )
    fun processSuccessfully() {
        whenever(
            agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId)
        )
            .thenReturn(riskInsurance)
        whenever(
            cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(riskInsurance.riskInsuranceId!!)
        )
            .thenReturn(cargo)

        val resultDto = chainPart.process(processDto)

        assertThat(expectedDto.oldCargo?.cargoId)
            .isEqualTo(resultDto.oldCargo?.cargoId)
        verify(agreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)
        verify(cargoRepository).findCargoByRiskInsuranceRiskInsuranceId(riskInsurance.riskInsuranceId!!)
    }

    @Test
    @DisplayName("Не находит заявку по agreementId, выбрасывает исключение")
    fun processThrowNotFoundException() {
        whenever(
            agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId)
        )
            .thenReturn(null)

        assertThatThrownBy { chainPart.process(processDto) }
            .isInstanceOf(InsuranceNotFoundException::class.java)
            .hasMessage(
                MessageFormat.format(
                    ExceptionMessage.INSURANCE_NOT_FOUND_BY_AGREEMENT_ID
                        .value, processDto.riskAgreementId
                )
            )
        verify(agreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)
    }

    @Test
    @DisplayName("Не находит Insurance по riskInsuranceId, выбрасывает InsuranceNotFoundException")
    fun returnThrowIfInsuranceNotFound() {
        val processDto = RiskCargoRenewalChainDto(riskAgreementId = agreementId)

        val insuranceWithoutId = RiskInsurance(
            riskInsuranceId = null,                 // критично
            companyId = UUID.randomUUID(),
            cost = BigDecimal.ZERO,
            creationDate = null,
            isDeleted = false,
            startDate = LocalDate.now(),
            endDate = LocalDate.now().plusDays(1),
            insuranceStatus = InsuranceStatus.PENDING,
            parentInsurance = null,
            rejectionReport = null,
            sumInsured = null,
            paymentFrequency = PaymentFrequency.ONCE_IN_MONTH,
            paymentSum = BigDecimal.ZERO,
            programType = ProgramType.CARGO
        )


        whenever(agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId))
            .thenReturn(insuranceWithoutId)


        assertThatThrownBy { chainPart.process(processDto) }
            .isInstanceOf(InsuranceNotFoundException::class.java)
            .hasMessage(ExceptionMessage.INSURANCE_NOT_FOUND.value)

        verify(agreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)
        verifyNoInteractions(cargoRepository)
    }



    @Test
    @DisplayName("Не находит груз по riskInsuranceId, выбрасывает CargoNotFoundException")
    fun returnThrowIfConstructionNotFound() {
        whenever(agreementRepository.findRiskInsuranceByRiskAgreementId(agreementId))
            .thenReturn(riskInsurance)
        whenever(cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(riskInsurance.riskInsuranceId!!))
            .thenReturn(null)

        assertThatThrownBy { chainPart.process(processDto) }
            .isInstanceOf(CargoNotFoundException::class.java)
            .hasMessage(
                MessageFormat.format(
                    ExceptionMessage.CARGO_NOT_FOUND_BY_INSURANCE_ID
                        .value, riskInsurance.riskInsuranceId!!
                )
            )
        verify(agreementRepository).findRiskInsuranceByRiskAgreementId(agreementId)
        verify(cargoRepository).findCargoByRiskInsuranceRiskInsuranceId(riskInsurance.riskInsuranceId!!)
    }
}