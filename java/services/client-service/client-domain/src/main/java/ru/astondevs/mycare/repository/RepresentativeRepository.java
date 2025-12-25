package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.Representative;
import ru.astondevs.mycare.model.projection.CompanyRepresentativeProjection;
import ru.astondevs.mycare.model.projection.EmployeeProjection;
import ru.astondevs.mycare.model.projection.RepresentativeBioAndPassportProjection;
import ru.astondevs.mycare.util.queries.CustomQueries;

/**
 * Репозиторий для работы с сущностью {@link Representative}.
 * <p>
 * Этот интерфейс расширяет {@link JpaRepository} и предоставляет методы для выполнения запросов к
 * базе данных, связанных с представителями компаний. Включает кастомные запросы для получения
 * неприкрепленных компаний, детальной информации о представителях и сотрудников компаний.
 *
 * @author Александр Зуев
 * @since 1.0
 */
public interface RepresentativeRepository extends JpaRepository<Representative, UUID> {

    /**
     * Находит список неприкрепленных компаний для представителей.
     * <p>
     * Запрос выбирает компании, где представитель имеет роль 'REPRESENTATIVE_ADMIN', и нет
     * прикрепленных сотрудников по страховому специалисту CC. Возвращает проекцию с данными
     * компании и представителя.
     *
     * @return список проекций неприкрепленных компаний {@link CompanyRepresentativeProjection}
     */
    @Query("""
        SELECT
        cm.inn as inn,
        cm.fullName as fullName,
        cm.createdAt as createdAt,
        CONCAT(cl.lastName, ' ', cl.firstName, ' ', cl.middleName) AS representativeName,
        cl.status as status
        FROM Representative r
        JOIN r.client cl
        JOIN r.company cm
        LEFT JOIN CompanyEmployee ce ON r.company.id = ce.company.id
        WHERE r.role = 'REPRESENTATIVE_ADMIN'
        AND ce.insuranceSpecialistCc IS NULL
        """)
    List<CompanyRepresentativeProjection> findUnattachedCompanies();

    /**
     * Получает детальную информацию о представителе компании, включая паспортные данные.
     * <p>
     * Использует нативный SQL-запрос из
     * {@link CustomQueries#GET_DETAILED_REPRESENTATIVE_BIO_AND_PASSPORT_BY_COMPANY_ID}. Возвращает
     * проекцию с биографией и паспортными данными представителя.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @return опциональную проекцию детальной информации о представителе
     * {@link RepresentativeBioAndPassportProjection}
     */
    @Query(value = CustomQueries.GET_DETAILED_REPRESENTATIVE_BIO_AND_PASSPORT_BY_COMPANY_ID, nativeQuery = true)
    Optional<RepresentativeBioAndPassportProjection> getRepresentativeInfoByCompanyId(
        UUID companyId);

    /**
     * Получает список всех сотрудников компании.
     * <p>
     * Использует JPQL-запрос из {@link CustomQueries#GET_ALL_EMPLOYEES_BY_COMPANY_ID}. Возвращает
     * проекции сотрудников для указанной компании.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @return список проекций сотрудников {@link EmployeeProjection}
     */
    @Query(CustomQueries.GET_ALL_EMPLOYEES_BY_COMPANY_ID)
    List<EmployeeProjection> getAllEmployeesByCompanyId(UUID companyId);
}
