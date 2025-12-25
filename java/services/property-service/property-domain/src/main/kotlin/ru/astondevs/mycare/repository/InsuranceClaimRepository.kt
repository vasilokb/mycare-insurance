package ru.astondevs.mycare.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import ru.astondevs.mycare.model.entity.InsuranceClaim
import java.util.*

/**
 * Репозиторий для страховых требований
 *
 * @author Pavel Zhykhar
 */
interface InsuranceClaimRepository : JpaRepository<InsuranceClaim, UUID> {
    @Query(

        value = "SELECT DISTINCT ic FROM InsuranceClaim ic " +
                   "JOIN ic.propertyAgreement pa " +
                   "JOIN pa.propertyInsuranceId pi " +
                   "LEFT JOIN pi.address " +
                   "WHERE pi.individualId = :individualId"
    )
    fun findClaimsByIndividualId(individualId: UUID): List<InsuranceClaim>
}
