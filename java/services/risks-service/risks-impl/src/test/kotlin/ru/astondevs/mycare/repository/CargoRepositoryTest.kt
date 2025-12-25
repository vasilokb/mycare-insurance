package ru.astondevs.mycare.repository

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import ru.astondevs.mycare.util.ConstantUtil

class CargoRepositoryTest: IntegrationTest(){

    @Autowired
    private lateinit var cargoRepository: CargoRepository

    @Test
    fun getRiskAgreementsByRiskInsuranceCompanyIdSuccess() {
        val cargo =
            cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(ConstantUtil.INSURANCE_ID)
        assert(cargo!!.cargoId!! == ConstantUtil.CARGO_ID)
    }

    @Test
    fun findCargoByRiskInsuranceRiskInsuranceNotFound() {
        val cargo =
            cargoRepository.findCargoByRiskInsuranceRiskInsuranceId(ConstantUtil.FAKE_ID_FOR_TESTS)
        assert(cargo == null)
    }
}