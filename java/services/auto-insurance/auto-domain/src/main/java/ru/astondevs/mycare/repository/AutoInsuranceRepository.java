package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.AutoInsurance;

public interface AutoInsuranceRepository extends JpaRepository<AutoInsurance, UUID> {

    /**
     * Получение списка заявок и всех программ на страхование авто по id пользователя
     *
     * @param individualId id пользователя
     * @return список заявок на страхование
     */

    @EntityGraph(attributePaths = {"autoProgram", "auto"})
    List<AutoInsurance> findInsuranceByIndividualId(UUID individualId);
}
