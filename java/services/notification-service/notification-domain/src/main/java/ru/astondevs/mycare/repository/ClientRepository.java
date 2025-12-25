package ru.astondevs.mycare.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Client;

/**
 * Репозиторий для доступа к сущности {@link Client}.
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
public interface ClientRepository extends JpaRepository<Client, UUID> {

}