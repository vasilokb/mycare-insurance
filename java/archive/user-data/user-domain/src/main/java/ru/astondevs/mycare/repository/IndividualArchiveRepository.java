package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.IndividualArchive;

public interface IndividualArchiveRepository extends JpaRepository<IndividualArchive, UUID> {

}
