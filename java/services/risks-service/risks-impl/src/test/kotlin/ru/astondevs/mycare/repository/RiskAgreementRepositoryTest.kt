package ru.astondevs.mycare.repository

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import ru.astondevs.mycare.util.ConstantUtil

class RiskAgreementRepositoryTest: IntegrationTest() {
    @Autowired
    private lateinit var riskAgreementRepository: RiskAgreementRepository

    @Test
    fun getRiskAgreementsByRiskInsuranceCompanyIdSuccess() {
        val agreements =
            riskAgreementRepository.getRiskAgreementsByRiskInsuranceCompanyId(ConstantUtil.COMPANY_ID)
        assert(agreements[0].riskAgreementId == ConstantUtil.AGREEMENT_ID)
    }

    @Test
    fun getRiskAgreementsByRiskInsuranceCompanyIdNotFound() {
        val agreements =
            riskAgreementRepository.getRiskAgreementsByRiskInsuranceCompanyId(ConstantUtil.FAKE_ID_FOR_TESTS)
        assert(agreements.isEmpty())
    }

    @Test
    fun indRiskInsuranceByRiskAgreementIdSuccess() {
        val insurance =
            riskAgreementRepository.findRiskInsuranceByRiskAgreementId(ConstantUtil.AGREEMENT_ID)
        assert(insurance!!.riskInsuranceId == ConstantUtil.INSURANCE_ID)
    }

    @Test
    fun indRiskInsuranceByRiskAgreementIdNotFound() {
        val insurance =
            riskAgreementRepository.findRiskInsuranceByRiskAgreementId(ConstantUtil.FAKE_ID_FOR_TESTS)
        assert(insurance == null)
    }
}