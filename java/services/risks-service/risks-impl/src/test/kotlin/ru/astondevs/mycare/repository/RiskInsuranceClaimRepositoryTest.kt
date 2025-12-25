package ru.astondevs.mycare.repository

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import ru.astondevs.mycare.util.ConstantUtil

class RiskInsuranceClaimRepositoryTest : IntegrationTest() {
    @Autowired
    private lateinit var claimRepository: RiskInsuranceClaimRepository

    @Test
    fun findAllByRiskAgreementRiskInsuranceCompanyIdSuccess() {
        val claims =
            claimRepository.findAllByRiskAgreementRiskInsuranceCompanyId(ConstantUtil.COMPANY_ID)
        assert(claims[0].claimId == ConstantUtil.CLAIM_ID)
    }

    @Test
    fun findAllByRiskAgreementRiskInsuranceCompanyIdNotFound() {
        val claims =
            claimRepository.findAllByRiskAgreementRiskInsuranceCompanyId(ConstantUtil.FAKE_ID_FOR_TESTS)
        assert(claims.isEmpty())
    }
}