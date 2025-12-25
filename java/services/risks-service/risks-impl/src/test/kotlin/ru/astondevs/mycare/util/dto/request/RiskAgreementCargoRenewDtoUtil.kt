package ru.astondevs.mycare.util.dto.request

import ru.astondevs.mycare.dto.riskagreement.RiskAgreementCargoRenewDto
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate

class RiskAgreementCargoRenewDtoUtil private constructor() {
    companion object {
        fun getRiskAgreementCargoRenewDto(): RiskAgreementCargoRenewDto =
            RiskAgreementCargoRenewDto(
                BigDecimal(123321),
                LocalDate.now().plusDays(10),
                LocalDate.now().plusDays(30),
                PaymentFrequency.ONCE_IN_MONTH.toString(),
                BigDecimal(123)
            )
    }
}