package ru.astondevs.mycare.service.notification.rule;

import ru.astondevs.mycare.model.entity.ClientChannelPreference;
import java.util.List;
import java.util.UUID;

/**
 * Сервис-помощник, отвечающий за логику выбора каналов доставки.
 * <p>
 * Инкапсулирует логику поиска настроек каналов для клиента.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface ChannelSelectionService {

    /**
     * Находит все активные каналы доставки для клиента.
     * <p>
     * Реализации этого метода должны быть кэшируемыми,
     * так как настройки каналов меняются редко.
     *
     * @param clientId ID клиента.
     * @return Список {@link ClientChannelPreference} (может быть пустым).
     */
    List<ClientChannelPreference> getActiveChannels(UUID clientId);
}
