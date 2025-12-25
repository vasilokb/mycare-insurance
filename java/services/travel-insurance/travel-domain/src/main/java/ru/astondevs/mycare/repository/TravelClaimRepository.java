package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.TravelClaim;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

public interface TravelClaimRepository extends JpaRepository<TravelClaim, UUID> {

    /**
     * Метод обновляет статус и причину отказа у заявления по его id
     *
     * @param travelClaimId      id заявления который будет изменён
     * @param status             статус заявления для обновления
     * @param reasonForRejection причина отказа для обновления
     * @return количество изменённых строк
     */
    @Modifying
    @Query("UPDATE TravelClaim SET claimStatus = :status, " +
           "reasonForRejection = :reasonForRejection  " +
           "WHERE travelClaimId = :travelClaimId")
    int updateStatusClaim(UUID travelClaimId, InsuranceStatus status,
        String reasonForRejection);

    /**
     * Метод возвращает список заявок на выплату по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок на выплату
     */
    Page<TravelClaim> findByTravelAgreementTravelInsuranceIndividualId(
        UUID individualId, Pageable pageable);

    /**
     * Метод возвращает список заявок на выплату по id пользователя без пагинации и сортировки
     *
     * @param individualId id пользователя
     * @return список заявок на выплату
     */
    @EntityGraph(attributePaths = {"travelAgreement", "travelAgreement.travelInsurance"})
    List<TravelClaim> findByTravelAgreementTravelInsuranceIndividualId(UUID individualId);
}
