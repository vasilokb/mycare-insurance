package ru.astondevs.mycare.repository

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import ru.astondevs.mycare.util.ConstantUtil

class ConstructionInstallationRepositoryTest:IntegrationTest() {

    @Autowired
    private lateinit var constructionRepository: ConstructionInstallationRepository

    @Test
    fun findConstructionInstallationByRiskInsuranceRiskInsuranceIdSuccess(){
        val construction =
            constructionRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(ConstantUtil.INSURANCE_ID)
        assert(construction!!.constructionId!! == ConstantUtil.CONSTRUCTION_ID)
    }

    @Test
    fun findConstructionInstallationByRiskInsuranceRiskInsuranceIdNotFound(){
        val construction =
            constructionRepository.findConstructionInstallationByRiskInsuranceRiskInsuranceId(ConstantUtil.FAKE_ID_FOR_TESTS)
        assert(construction == null)
    }
}