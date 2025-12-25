package ru.astondevs.mycare.repository

import org.springframework.data.jpa.repository.JpaRepository
import ru.astondevs.mycare.model.entity.ClaimDocument
import ru.astondevs.mycare.model.entity.InsuranceClaim
import java.util.*

/**
 * Репозиторий для документа, связанного со страховым требованием
 *
 * @author Pavel Zhykhar
 */
interface ClaimDocumentRepository : JpaRepository<ClaimDocument, UUID> {
    fun findByInsuranceClaim(insuranceClaims: InsuranceClaim): List<ClaimDocument>
}
