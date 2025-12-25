package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.astondevs.mycare.model.entity.CompanyEmployee;

/**
 * Репозиторий для работы с сущностью {@link CompanyEmployee}.
 * <p>
 * Этот интерфейс расширяет {@link JpaRepository} и предоставляет методы для выполнения запросов к
 * базе данных, связанных с сотрудниками компаний. Включает методы для поиска, открепления и
 * получения данных о сотрудниках.
 *
 * @author Александр Зуев
 * @since 1.0
 */
public interface CompanyEmployeeRepository extends JpaRepository<CompanyEmployee, UUID> {

    /**
     * Подсчитывает количество компаний, связанных с сотрудником по списку ID компаний.
     * <p>
     * Возвращает количество найденных совпадений для проверки, все ли компании существуют.
     *
     * @param employeeId уникальный идентификатор сотрудника {@link UUID}
     * @param companyIds список уникальных идентификаторов компаний {@link List<UUID>}
     * @return количество найденных компаний
     */
    int searchCompanyByEmployeeIdAndCompanyId(@Param("employeeId") UUID employeeId,
        @Param("companyIds") List<UUID> companyIds);

    /**
     * Открепляет компанию от страхового специалиста CC.
     * <p>
     * Модифицирующий запрос, который удаляет связь между сотрудником и компанией.
     *
     * @param employeeId уникальный идентификатор сотрудника {@link UUID}
     * @param companyId  уникальный идентификатор компании {@link UUID}
     */
    @Modifying
    void detachCompanyByInsuranceSpecialist(@Param("employeeId") UUID employeeId,
        @Param("companyId") UUID companyId);

    /**
     * Находит все записи CompanyEmployee для данного страхового специалиста CC.
     * <p>
     * Использует JOIN FETCH для загрузки связанных компаний.
     *
     * @param employeeId уникальный идентификатор сотрудника {@link UUID}
     * @return список сущностей CompanyEmployee {@link List<CompanyEmployee>}
     */
    @Query("""
        SELECT ce
        FROM CompanyEmployee ce
        JOIN FETCH ce.company comp
        WHERE ce.insuranceSpecialistCc = :employeeId
        """)
    List<CompanyEmployee> findAllByInsuranceSpecialistEmployeeId(UUID employeeId);

    /**
     * Находит запись CompanyEmployee по ID компании.
     * <p>
     * Возвращает опциональную запись, если компания найдена.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @return опциональную сущность CompanyEmployee {@link Optional<CompanyEmployee>}
     */
    Optional<CompanyEmployee> findByCompanyId(UUID companyId);
}
