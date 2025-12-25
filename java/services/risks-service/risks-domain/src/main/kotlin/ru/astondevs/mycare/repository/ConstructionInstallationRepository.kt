package ru.astondevs.mycare.repository

import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.ConstructionInstallation

interface ConstructionInstallationRepository : JpaRepository<ConstructionInstallation, UUID> {
    fun findConstructionInstallationByRiskInsuranceRiskInsuranceId(riskInsuranceId: UUID): ConstructionInstallation?
}