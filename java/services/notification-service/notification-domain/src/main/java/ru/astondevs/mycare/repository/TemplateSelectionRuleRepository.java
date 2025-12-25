package ru.astondevs.mycare.repository;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.astondevs.mycare.model.entity.TemplateSelectionRule;
import java.util.List;
import java.util.UUID;

/**
 * Репозиторий для управления правилами выбора шаблонов {@link TemplateSelectionRule}.
 * <p>
 * Основные задачи компонента:
 * <ul>
 * <li>Предоставление доступа к правилам маршрутизации уведомлений (какой шаблон выбрать для события).</li>
 * <li>Обеспечение эффективного поиска правил по типу события с использованием кэширования.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Repository
public interface TemplateSelectionRuleRepository
    extends JpaRepository<TemplateSelectionRule, UUID> {

    /**
     * Находит список правил для указанного типа события, отсортированный по приоритету.
     * <p>
     * <b>Стратегия кэширования (cacheNames = "template_rules_by_event"):</b>
     * <ul>
     * <li><b>Ключ кэша:</b> Используется {@code eventType} (String) напрямую.</li>
     * <li><b>Защита от пробоя (Sync):</b> Параметр {@code sync = true} предотвращает Cache Stampede.
     * При одновременном запросе отсутствующего ключа, только один поток выполняет запрос к БД,
     * остальные ожидают заполнения кэша.</li>
     * </ul>
     *
     * @param eventType Тип бизнес-события (e.g., "ApplicationStatusChanged").
     * @return Список правил {@link TemplateSelectionRule}, отсортированный по убыванию приоритета.
     */
    @Cacheable(
        cacheNames = "template_rules_by_event",
        key = "#eventType",
        sync = true
    )
    List<TemplateSelectionRule> findAllByEventTypeOrderByPriorityDesc(String eventType);
}
