package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.Office;

/**
 * Репозиторий для взаимодействия с  {@linkplain Office , содержащей информацию об офисах}
 */

@Repository
public interface InfoOfficeRepository extends JpaRepository<Office, UUID> {

    Optional<Office> findByOfficeNameIgnoreCase(String officeName);

    List<Office> findByCityNameIgnoreCase(String cityName);

}
