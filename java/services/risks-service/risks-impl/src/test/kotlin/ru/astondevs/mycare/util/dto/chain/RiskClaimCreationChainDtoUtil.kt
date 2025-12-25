package ru.astondevs.mycare.util.dto.chain

import ru.astondevs.mycare.service.chain.claim.dto.RiskClaimCreationChainDto
import ru.astondevs.mycare.util.dto.request.ClaimCargoCreationRequestDtoUtil
import ru.astondevs.mycare.util.model.RiskAgreementUtil
import ru.astondevs.mycare.util.model.RiskInsuranceClaimUtil

class RiskClaimCreationChainDtoUtil private constructor() {
    companion object{
        fun getWithRequestDto(): RiskClaimCreationChainDto =
            RiskClaimCreationChainDto().apply {
                requestDto = ClaimCargoCreationRequestDtoUtil.getInsuranceClaimCargoCreationRequestDto()
            }

        fun getWithRequestDtoAndAgreement(): RiskClaimCreationChainDto =
            RiskClaimCreationChainDto().apply {
                requestDto = ClaimCargoCreationRequestDtoUtil.getInsuranceClaimCargoCreationRequestDto()
                agreement = RiskAgreementUtil.getAgreement()
            }

        fun getWithoutDocuments(): RiskClaimCreationChainDto =
            RiskClaimCreationChainDto().apply {
                requestDto = ClaimCargoCreationRequestDtoUtil.getInsuranceClaimCargoCreationRequestDto()
                agreement = RiskAgreementUtil.getAgreement()
                claim = RiskInsuranceClaimUtil.getInsuranceClaimWithoutId()
            }
    }
}