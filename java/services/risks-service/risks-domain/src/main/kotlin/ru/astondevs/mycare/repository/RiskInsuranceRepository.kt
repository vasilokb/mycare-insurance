package ru.astondevs.mycare.repository

import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.RiskInsurance

interface RiskInsuranceRepository : JpaRepository<RiskInsurance, UUID>{
    fun getPolicyInsuranceByCompanyId(companyId: UUID): List<RiskInsurance>
}
