package ru.astondevs.mycare.util.dto.chain

import ru.astondevs.mycare.service.chain.agreement.renewal.dto.RiskCargoRenewalChainDto
import ru.astondevs.mycare.util.ConstantUtil
import ru.astondevs.mycare.util.dto.request.RiskAgreementCargoRenewDtoUtil
import ru.astondevs.mycare.util.model.CargoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil

class RiskCargoRenewalChainDtoUtil private constructor() {
    companion object {
        fun getInitialDto(): RiskCargoRenewalChainDto =
            RiskCargoRenewalChainDto().apply {
                riskAgreementId = ConstantUtil.AGREEMENT_ID
                requestDto = RiskAgreementCargoRenewDtoUtil.getRiskAgreementCargoRenewDto()
            }

        fun getCompleteDto(): RiskCargoRenewalChainDto =
            RiskCargoRenewalChainDto().apply {
                riskAgreementId = getInitialDto().riskAgreementId
                requestDto = getInitialDto().requestDto
                oldRiskInsurance = RiskInsuranceUtil.getInsurance()
                oldCargo = CargoUtil.getCargo()
            }
    }
}