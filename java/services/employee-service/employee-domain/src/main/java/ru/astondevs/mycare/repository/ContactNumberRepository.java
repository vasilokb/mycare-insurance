package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.ContactNumber;

public interface ContactNumberRepository extends JpaRepository<ContactNumber, UUID> {

    boolean existsByNumber(String number);

    @EntityGraph(attributePaths = "employee")
    Optional<ContactNumber> findByNumber(String number);
}