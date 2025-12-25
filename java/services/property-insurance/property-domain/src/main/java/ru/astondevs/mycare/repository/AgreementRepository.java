package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.astondevs.mycare.model.entity.Agreement;

public interface AgreementRepository extends JpaRepository<Agreement, UUID> {

    @SuppressWarnings("SqlResolve")
    @Query(value = "SELECT property_service.generate_agreement_number(:numberInAgreement)", nativeQuery = true)
    String getAgreementNumber(int numberInAgreement);

    @Query("SELECT a.agreementNumber FROM Agreement a WHERE a.propertyInsuranceId.propertyInsuranceId = :insuranceId")
    String getAgreementNumberByInsuranceId(@Param("insuranceId") UUID insuranceId);

    @EntityGraph(attributePaths = {
        "propertyInsuranceId",
        "propertyInsuranceId.address",
        "propertyInsuranceId.propertyId"
    }, type = EntityGraphType.LOAD)
    List<Agreement> findByPropertyInsuranceId_IndividualId(UUID individualId);


}
