package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.AutoClaimDocument;

public interface AutoClaimDocumentRepository extends JpaRepository<AutoClaimDocument, UUID> {

}
