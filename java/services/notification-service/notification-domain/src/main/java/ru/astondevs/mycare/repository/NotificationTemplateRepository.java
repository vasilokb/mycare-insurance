package ru.astondevs.mycare.repository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.NotificationTemplate;
import java.util.Optional;
import java.util.UUID;

/**
 * Репозиторий для управления шаблонами уведомлений {@link NotificationTemplate}.
 * <p>
 * Основные задачи компонента:
 * <ul>
 * <li>Предоставление доступа к "сырому" контенту шаблонов (тема, тело письма) для последующего рендеринга.</li>
 * <li>Обеспечение быстрого поиска активных шаблонов по бизнес-ключу с использованием кэширования.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Repository
public interface NotificationTemplateRepository
    extends JpaRepository<NotificationTemplate, UUID> {

    /**
     * Находит активный {@code (isActive = true)} шаблон по его уникальному бизнес-ключу.
     * <p>
     * <b>Стратегия кэширования (cacheNames = "notification_templates_by_key"):</b>
     * <ul>
     * <li><b>Ключ кэша:</b> Используется {@code templateKey} (String) напрямую.</li>
     * <li><b>Защита от пробоя (Sync):</b> Параметр {@code sync = true} предотвращает Cache Stampede.
     * При одновременном запросе отсутствующего шаблона, только один поток выполняет запрос к БД,
     * остальные ожидают заполнения кэша.</li>
     * </ul>
     *
     * @param templateKey Уникальный бизнес-ключ (e.g., "application_approved_email").
     * @return {@link Optional} с активным шаблоном или {@link Optional#empty()}, если шаблон не найден.
     */
    @Cacheable(
        cacheNames = "notification_templates_by_key",
        key = "#templateKey",
        sync = true
    )
    Optional<NotificationTemplate> findByTemplateKeyAndIsActiveTrue(String templateKey);
}
