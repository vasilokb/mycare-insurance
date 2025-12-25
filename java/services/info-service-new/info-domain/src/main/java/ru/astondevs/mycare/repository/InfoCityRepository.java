package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.City;

/**
 * Репозиторий для работы с сущностями {@link City} в базе данных.
 *
 * @author Evgeniy Rusakov
 */

@Repository
public interface InfoCityRepository extends JpaRepository<City, UUID> {
    Optional<City> findByName(String name);
}
