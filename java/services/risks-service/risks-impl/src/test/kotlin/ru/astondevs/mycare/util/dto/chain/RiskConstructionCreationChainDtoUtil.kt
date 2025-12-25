package ru.astondevs.mycare.util.dto.chain

import ru.astondevs.mycare.service.chain.claim.dto.RiskConstructionCreationChainDto
import ru.astondevs.mycare.util.dto.request.ConstructionInstallationInsuranceDtoUtil
import ru.astondevs.mycare.util.model.RiskInsuranceUtil

class RiskConstructionCreationChainDtoUtil {
    companion object {
        fun getDto(): RiskConstructionCreationChainDto =
            RiskConstructionCreationChainDto().apply {
                requestDto = ConstructionInstallationInsuranceDtoUtil.getDto()
            }

        fun getSecondDto(): RiskConstructionCreationChainDto =
            RiskConstructionCreationChainDto().apply {
                requestDto = getDto().requestDto
                insurance = RiskInsuranceUtil.getInsurance()
            }
    }
}