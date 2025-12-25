package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.TravelInsurance;

public interface TravelInsuranceRepository extends JpaRepository<TravelInsurance, UUID> {

    /**
     * Получение сущности TravelInsurance без связанных сущностей
     *
     * @param travelInsuranceId UUID заявки на страхование
     * @return TravelInsurance - заявка на страхование
     */
    @Query("SELECT ti FROM TravelInsurance ti WHERE ti.travelInsuranceId = :travelInsuranceId")
    Optional<TravelInsurance> findByIdWithoutFetchingRelations(UUID travelInsuranceId);

    /**
     * Получение списка заявок и всех программ на страхование путешествия по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок на страхование
     */
    @Query("""
        SELECT t FROM TravelInsurance t
                 LEFT JOIN FETCH t.aviationProgram ap
                 LEFT JOIN FETCH ap.aircraft a
                 LEFT JOIN FETCH ap.peopleOnBoard pob
                 LEFT JOIN FETCH t.travelProgram tp
                 LEFT JOIN FETCH tp.optionsPack o
                 WHERE (t.aviationProgram IS NOT NULL OR t.travelProgram IS NOT NULL)
                         AND t.individualId = :individualId
        """)
    List<TravelInsurance> findInsuranceByIndividualId(UUID individualId);
}
