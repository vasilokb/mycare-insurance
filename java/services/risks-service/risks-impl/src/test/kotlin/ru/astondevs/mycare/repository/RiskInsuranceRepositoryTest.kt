package ru.astondevs.mycare.repository

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import ru.astondevs.mycare.util.ConstantUtil

class RiskInsuranceRepositoryTest : IntegrationTest() {
    @Autowired
    private lateinit var insuranceRepository: RiskInsuranceRepository

    @Test
    fun getPolicyInsuranceByCompanyIdSuccess() {
        val insurances = insuranceRepository.getPolicyInsuranceByCompanyId(ConstantUtil.COMPANY_ID)
        assert(insurances[0].riskInsuranceId == ConstantUtil.INSURANCE_ID)
    }

    @Test
    fun getPolicyInsuranceByCompanyIdNotFound() {
        val insurances = insuranceRepository.getPolicyInsuranceByCompanyId(ConstantUtil.FAKE_ID_FOR_TESTS)
        assert(insurances.isEmpty())
    }
}