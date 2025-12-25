package ru.astondevs.mycare.repository

import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import ru.astondevs.mycare.model.entity.Agreement
import java.util.*

interface AgreementRepository : JpaRepository<Agreement, UUID> {
    @Query(
        value = "SELECT property_service.generate_agreement_number(:numberInAgreement)",
        nativeQuery = true
    )
    fun getAgreementNumber(numberInAgreement: Int): String?

    @Query("SELECT a.agreementNumber FROM Agreement a WHERE a.propertyInsuranceId.propertyInsuranceId = :insuranceId")
    fun getAgreementNumberByInsuranceId(@Param("insuranceId") insuranceId: UUID): String?

    @EntityGraph(
        attributePaths = ["propertyInsuranceId", "propertyInsuranceId.address", "propertyInsuranceId.propertyId"
        ], type = EntityGraph.EntityGraphType.LOAD
    )
    fun findByPropertyInsuranceId_IndividualId(individualId: UUID): List<Agreement>
}
