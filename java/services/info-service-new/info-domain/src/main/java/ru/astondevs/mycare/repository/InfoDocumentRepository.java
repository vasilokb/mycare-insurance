package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.InfoDocument;

/**
 * Репозиторий для взаимодействия с  {@linkplain InfoDocument , содержащей информацию о документах}
 */

public interface InfoDocumentRepository extends JpaRepository<InfoDocument, UUID> {

    Optional<InfoDocument> findInfoDocumentByName(String name);

}
