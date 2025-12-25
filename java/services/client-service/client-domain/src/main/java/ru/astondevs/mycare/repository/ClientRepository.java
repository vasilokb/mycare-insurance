package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.astondevs.mycare.model.entity.Client;

/**
 * Репозиторий для работы с сущностью {@link Client}.
 * <p>
 * Этот интерфейс расширяет {@link JpaRepository} и предоставляет методы для выполнения запросов к
 * базе данных, связанных с клиентами. Включает методы для поиска по Keycloak ID, телефону и
 * проверки существования.
 *
 * @author Александр Зуев
 * @since 1.0
 */
public interface ClientRepository extends JpaRepository<Client, UUID> {

    /**
     * Находит клиента по его Keycloak ID.
     * <p>
     * Возвращает опционального клиента, если найден.
     *
     * @param keycloakId уникальный идентификатор в Keycloak {@link UUID}
     * @return опциональную сущность клиента {@link Optional<Client>}
     */
    Optional<Client> findByKeycloakId(UUID keycloakId);

    /**
     * Находит клиента по номеру телефона.
     * <p>
     * Возвращает опционального клиента, если найден.
     *
     * @param phone номер телефона клиента
     * @return опциональную сущность клиента {@link Optional<Client>}
     */
    Optional<Client> findByPhone(String phone);

    /**
     * Проверяет существование клиента по номеру телефона.
     * <p>
     * Возвращает true, если клиент с таким телефоном существует.
     *
     * @param phone номер телефона клиента
     * @return true, если клиент существует, иначе false
     */
    boolean existsByPhone(String phone);

    /**
     * Подсчитывает количество клиентов по списку ID.
     * <p>
     * Возвращает количество клиентов, чьи ID находятся в предоставленном списке.
     *
     * @param ids список уникальных идентификаторов клиентов {@link List<UUID>}
     * @return количество найденных клиентов
     */
    long countByIdIn(List<UUID> ids);
}
