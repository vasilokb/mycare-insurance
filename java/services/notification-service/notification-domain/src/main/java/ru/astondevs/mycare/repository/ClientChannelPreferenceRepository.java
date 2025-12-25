package ru.astondevs.mycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.ClientChannelPreference;
import ru.astondevs.mycare.model.enums.ChannelType;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Репозиторий для управления настройками каналов связи клиента
 * ({@link ClientChannelPreference}).
 * <p>
 * Используется сервисом {@code ChannelSelectionService}
 * для поиска активных каналов и адресов доставки.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Repository
public interface ClientChannelPreferenceRepository
    extends JpaRepository<ClientChannelPreference, UUID> {

    /**
     * Находит конкретную настройку канала для клиента по его ID и типу канала.
     * <p>
     * @param clientId ID клиента.
     * @param channelType Тип канала (EMAIL, PUSH и т.д.).
     * @return {@link Optional} с настройкой, если она существует.
     */
    Optional<ClientChannelPreference> findByClientIdAndChannelType(
        UUID clientId,
        ChannelType channelType
    );

    /**
     * Находит все активные {@code (isActive = true)} настройки каналов для клиента.
     * <p>
     * Это основной метод, используемый {@code ChannelSelectionService}
     * для определения, по каким каналам и на какие адреса
     * следует отправлять уведомление.
     *
     * @param clientId ID клиента.
     * @return Список активных настроек.
     */
    List<ClientChannelPreference> findAllByClientIdAndIsActiveTrue(UUID clientId);
}
