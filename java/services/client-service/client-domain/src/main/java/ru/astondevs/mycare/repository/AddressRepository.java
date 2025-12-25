package ru.astondevs.mycare.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.astondevs.mycare.model.entity.Address;
import ru.astondevs.mycare.model.projection.AddressProjection;
import ru.astondevs.mycare.util.queries.CustomQueries;

/**
 * Репозиторий для работы с сущностью {@link Address}.
 * <p>
 * Этот интерфейс расширяет {@link JpaRepository} и предоставляет методы для выполнения запросов к
 * базе данных, связанных с адресами. Включает метод для получения адресов офисов компании.
 *
 * @author Александр Зуев
 * @since 1.0
 */
public interface AddressRepository extends JpaRepository<Address, UUID> {

    /**
     * Получает все адреса офисов компании.
     * <p>
     * Использует JPQL-запрос из {@link CustomQueries#GET_ALL_ADDRESSES_BY_COMPANY_ID}. Возвращает
     * проекции адресов для указанной компании.
     *
     * @param companyId уникальный идентификатор компании {@link UUID}
     * @return список проекций адресов {@link List<AddressProjection>}
     */
    @Query(CustomQueries.GET_ALL_ADDRESSES_BY_COMPANY_ID)
    List<AddressProjection> getAllCompanyAddressesByCompanyId(UUID companyId);

    @Query(CustomQueries.GET_INDIVIDUAL_ADDRESSES_BY_CLIENT_ID)
    List<Address> getIndividualAddressesByClientId(UUID clientId);
}
