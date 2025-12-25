package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.astondevs.mycare.model.entity.Employee;
import ru.astondevs.mycare.model.enums.EmployeeRole;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    Optional<Employee> findByKeycloakId(UUID keycloakId);

    /**
     * Находит сотрудника по ID и роле. Возвращает сущность Employee
     */
    Optional<Employee> findByKeycloakIdAndEmployeeRole(UUID keycloakId, EmployeeRole employeeRole);

    /**
     * Получение данных профиля сотрудника (личные, паспортные, адреса, контакты, офис, настройки)
     *
     * @return Возвращает данные профиля сотрудника
     */
    @Query(
        """
            SELECT DISTINCT e
            FROM Employee e
            LEFT JOIN FETCH e.employeePassport ep
            LEFT JOIN FETCH e.department d
            LEFT JOIN FETCH d.office o
            LEFT JOIN FETCH e.employeeAddress ea
            LEFT JOIN FETCH e.employeeContactNumber cn
            WHERE e.id = :id
            """
    )
    Optional<Employee> findProfileDataByEmployeeId(@Param("id") UUID id);

    boolean existsByEmail(String email);
}
