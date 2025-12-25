package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.riskagreement.RiskAgreementConstructionInstallationRenewDto
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate

class RiskAgreementConstructionInstallationRenewDtoUtil private constructor() {
    companion object {
        fun getRiskAgreementConstructionInstallationRenewDto(): RiskAgreementConstructionInstallationRenewDto =
            RiskAgreementConstructionInstallationRenewDto(
                BigDecimal(123321),
                LocalDate.now().plusDays(10),
                LocalDate.now().plusDays(30),
                PaymentFrequency.ONCE_IN_MONTH.toString(),
                BigDecimal(123)
            )
    }
}