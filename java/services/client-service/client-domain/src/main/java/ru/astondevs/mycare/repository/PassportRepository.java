package ru.astondevs.mycare.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Passport;

/**
 * Репозиторий для работы с сущностью {@link Passport}.
 * <p>
 * Этот интерфейс расширяет {@link JpaRepository} и предоставляет стандартные методы для выполнения
 * CRUD-операций с паспортами в базе данных.
 *
 * @author Александр Зуев
 * @since 1.0
 */
public interface PassportRepository extends JpaRepository<Passport, UUID> {
    Optional<Passport> findByClientId(UUID clientId);
}
