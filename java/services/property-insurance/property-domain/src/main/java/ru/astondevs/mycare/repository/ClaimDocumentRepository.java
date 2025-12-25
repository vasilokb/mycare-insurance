package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.ClaimDocument;
import ru.astondevs.mycare.model.entity.InsuranceClaim;

/**
 * Репозиторий для документа, связанного со страховым требованием
 *
 * @author Pavel Zhykhar
 */
public interface ClaimDocumentRepository  extends JpaRepository<ClaimDocument, UUID> {
    List<ClaimDocument> findByInsuranceClaim(InsuranceClaim insuranceClaims);
}
