package ru.astondevs.mycare.repository

import java.util.UUID
import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.Cargo

interface CargoRepository : JpaRepository<Cargo, UUID> {
    fun findCargoByRiskInsuranceRiskInsuranceId(riskInsuranceId: UUID): Cargo?
}
