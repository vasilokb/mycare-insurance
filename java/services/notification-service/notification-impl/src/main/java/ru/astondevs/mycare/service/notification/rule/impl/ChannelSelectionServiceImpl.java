package ru.astondevs.mycare.service.notification.rule.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.model.entity.ClientChannelPreference;
import ru.astondevs.mycare.repository.ClientChannelPreferenceRepository;
import java.util.List;
import java.util.UUID;
import ru.astondevs.mycare.service.notification.rule.ChannelSelectionService;

/**
 * Реализация {@link ChannelSelectionService} для выбора каналов доставки.
 * <p>
 * Основные задачи компонента:
 * <ul>
 * <li>Взаимодействие с {@link ClientChannelPreferenceRepository} для получения настроек из БД.</li>
 * <li>Обеспечение высокопроизводительного доступа к данным за счет многоуровневого кэширования.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ChannelSelectionServiceImpl implements ChannelSelectionService {

    /**
     * Репозиторий для доступа к персистентным настройкам каналов клиента.
     */
    private final ClientChannelPreferenceRepository clientChannelPreferenceRepository;

    /**
     * {@inheritDoc}
     * <p>
     * <b>Стратегия кэширования (cacheNames = "client_channels"):</b>
     * <ul>
     * <li><b>Приведение ключа (Key Normalization):</b> Используется {@code #clientId.toString()}.
     * Это гарантирует, что ключ в Caffeine (L1) хранится как {@link String}, что совпадает с форматом,
     * используемым при инвалидации через Redis Pub/Sub (где ключи всегда строки).</li>
     * <li><b>Защита от пробоя (Sync):</b> Параметр {@code sync = true} предотвращает Cache Stampede.
     * Если кэш пуст, только один поток будет выполнять запрос к БД, остальные будут ожидать результата.</li>
     * </ul>
     *
     * @param clientId Уникальный идентификатор клиента.
     * @return Список активных настроек каналов (или пустой список, если каналы не найдены).
     */
    @Override
    @Cacheable(
        cacheNames = "client_channels",
        key = "#clientId.toString()",
        sync = true
    )
    public List<ClientChannelPreference> getActiveChannels(UUID clientId) {

        return clientChannelPreferenceRepository.findAllByClientIdAndIsActiveTrue(clientId);
    }
}
