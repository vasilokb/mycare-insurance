package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.TravelAgreement;

public interface TravelAgreementRepository extends JpaRepository<TravelAgreement, UUID> {

    /**
     * Метод для получения номера договора
     * @param programType цифра, соответсвующая типу страхования, используется для создания номера
     *                    договора
     * @return номер договора страхования в строковом формате
     */
    @Query(
        value = "SELECT travel_service.generate_agreement_number(:programType)",
        nativeQuery = true
    )
    String generateAgreementNumber(Integer programType);

    /**
     * Метод возвращает список полисов из travel-service по id пользователя
     *
     * @param individualId id пользователя
     *
     * @return список полисов из travel-service пользователя
     */
    List<TravelAgreement> findByTravelInsuranceIndividualId(UUID individualId);
}
