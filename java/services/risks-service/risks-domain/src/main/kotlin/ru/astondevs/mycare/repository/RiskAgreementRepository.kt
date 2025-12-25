package ru.astondevs.mycare.repository

import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import ru.astondevs.mycare.model.entity.RiskAgreement
import ru.astondevs.mycare.model.entity.RiskInsurance

interface RiskAgreementRepository : JpaRepository<RiskAgreement, UUID> {

    @Query(
        value = "SELECT risk_service.generate_agreement_number(:programType)",
        nativeQuery = true
    )
    fun generateAgreementNumber(@Param("programType") programType: Int): String

    @Query(
        value = "SELECT ra FROM RiskAgreement ra " +
                "JOIN ra.riskInsurance ri " +
                "WHERE ri.companyId = :companyId"
    )
    fun getRiskAgreementsByRiskInsuranceCompanyId(companyId: UUID): List<RiskAgreement>

    @Query(
        value = "SELECT ri FROM RiskAgreement ra " +
                "JOIN ra.riskInsurance ri " +
                "WHERE ra.riskAgreementId = :riskAgreementId",
    )
    fun findRiskInsuranceByRiskAgreementId(riskAgreementId: UUID): RiskInsurance?
}
