package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.TravelClaimDocument;

public interface TravelClaimDocumentRepository extends JpaRepository<TravelClaimDocument, UUID> {

}
