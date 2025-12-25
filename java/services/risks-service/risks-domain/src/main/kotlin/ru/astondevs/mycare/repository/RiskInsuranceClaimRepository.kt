package ru.astondevs.mycare.repository

import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.RiskInsuranceClaim

/**
 * Репозиторий для работы с сущностями [RiskInsuranceClaim] в базе данных.
 */
interface RiskInsuranceClaimRepository : JpaRepository<RiskInsuranceClaim, UUID> {

    /**
     * Метод возвращающий список [RiskInsuranceClaim] по ID компании
     *
     * @param companyId - ID компании
     * @return - список [RiskInsuranceClaim]]
     */
    fun findAllByRiskAgreementRiskInsuranceCompanyId(companyId: UUID): List<RiskInsuranceClaim>
}
