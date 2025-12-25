package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.astondevs.mycare.model.entity.ClientEmployee;

/**
 * Репозиторий для работы с сущностью {@link ClientEmployee}.
 * <p>
 * Этот интерфейс расширяет {@link JpaRepository} и предоставляет методы для выполнения запросов к
 * базе данных, связанных с сотрудниками клиентов. Включает методы для поиска, проверки
 * существования и открепления клиентов.
 *
 * @author Александр Зуев
 * @since 1.0
 */
public interface ClientEmployeeRepository extends JpaRepository<ClientEmployee, UUID> {

    /**
     * Находит все записи ClientEmployee для данного сотрудника IC.
     * <p>
     * Использует JOIN FETCH для загрузки связанных клиентов.
     *
     * @param employeeId уникальный идентификатор сотрудника {@link UUID}
     * @return список сущностей ClientEmployee {@link List<ClientEmployee>}
     */
    @Query("""
        SELECT c
        FROM ClientEmployee c
        JOIN FETCH c.client cl
        WHERE c.insuranceSpecialistIc = :employeeId
        """)
    List<ClientEmployee> findAllByEmployeeId(@Param("employeeId") UUID employeeId);

    /**
     * Находит записи ClientEmployee по списку ID клиентов.
     * <p>
     * Возвращает все записи, где clientId находится в предоставленном списке.
     *
     * @param clientIds список уникальных идентификаторов клиентов {@link List<UUID>}
     * @return список сущностей ClientEmployee {@link List<ClientEmployee>}
     */
    List<ClientEmployee> findByClientIdIn(@Param("clientIds") List<UUID> clientIds);

    /**
     * Проверяет существование записей ClientEmployee для списка клиентов, где специалист IC не
     * равен указанному.
     * <p>
     * Возвращает true, если найдены записи с другими специалистами.
     *
     * @param clientIds    список уникальных идентификаторов клиентов {@link List<UUID>}
     * @param specialistId уникальный идентификатор специалиста {@link UUID}
     * @return true, если существуют записи с другими специалистами, иначе false
     */
    boolean existsByClientIdInAndInsuranceSpecialistIcNot(@Param("clientIds") List<UUID> clientIds,
        @Param("specialistId") UUID specialistId);

    /**
     * Открепляет клиентов от страхового специалиста IC.
     * <p>
     * Модифицирующий запрос, который удаляет связь между сотрудником и клиентами.
     *
     * @param employeeId уникальный идентификатор сотрудника {@link UUID}
     * @param clientId   уникальный идентификатор клиента {@link UUID}
     */
    @Modifying
    void detachIndividualsByInsuranceSpecialistIc(@Param("employeeId") UUID employeeId,
        @Param("clientId") UUID clientId);
}
