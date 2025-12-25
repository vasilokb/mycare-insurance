package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.AutoInsuranceClaim;
import ru.astondevs.mycare.model.enums.ClaimStatus;

public interface AutoInsuranceClaimRepository extends JpaRepository<AutoInsuranceClaim, UUID> {

    @EntityGraph(attributePaths = {"autoAgreement", "documents"})
    @Query("""
        SELECT  c
        FROM    AutoInsuranceClaim c
        WHERE   c.claimId =:claimId
        """)
    Optional<AutoInsuranceClaim> findByIdWithDocuments(UUID claimId);

    /**
     * Метод обновляет статус и причину отказа у заявления по его id
     */
    @Modifying
    @Query("""
        UPDATE  AutoInsuranceClaim c
        SET     c.claimStatus =:claimStatus,
                c.reasonForRejection =:reasonForRejection
        WHERE   c.claimId =:claimId
        """)
    int updateClaimStatus(ClaimStatus claimStatus, String reasonForRejection, UUID claimId);

    @Query("""
         SELECT c FROM AutoInsuranceClaim c
         JOIN c.autoAgreement a
         JOIN a.autoInsurance i
         WHERE i.individualId = :individualId
        """)
    List<AutoInsuranceClaim> findByIndividualId(UUID individualId);
}
