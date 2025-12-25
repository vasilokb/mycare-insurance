package ru.astondevs.mycare.repository;

import jakarta.validation.constraints.Size;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, UUID> {

    Optional<Department> findByName(@Size(max = 255) String s);
}
