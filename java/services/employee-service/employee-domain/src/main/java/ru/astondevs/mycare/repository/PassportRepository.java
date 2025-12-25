package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.EmployeePassport;

public interface PassportRepository extends JpaRepository<EmployeePassport, UUID> {

    Optional<EmployeePassport> findByEmployeeId(UUID employeeId);
}
