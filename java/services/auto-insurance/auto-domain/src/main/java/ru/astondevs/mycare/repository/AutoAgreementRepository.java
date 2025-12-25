package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.AutoAgreement;

public interface AutoAgreementRepository extends JpaRepository<AutoAgreement, UUID> {

    /**
     * Метод для получения номера договора
     *
     * @param insuranceType цифра, соответсвующая типу страхования, используется для создания номера
     *                      договора
     * @return номер договора страхования в строковом формате
     */
    @Query(
        value = "SELECT auto_service.generate_agreement_number(:insuranceType)",
        nativeQuery = true
    )
    String generateAgreementNumber(Integer insuranceType);

    /**
     * Метод для получения списка договоров автостахования по индификатору пользователя
     *
     * @param individualId индификатор пользователя
     * @return списк договоров автостахования
     */
    @Query("""
         SELECT a FROM AutoAgreement a
         JOIN a.autoInsurance i
         WHERE i.individualId = :individualId
        """)
    List<AutoAgreement> findByIndividualId(UUID individualId);
}
