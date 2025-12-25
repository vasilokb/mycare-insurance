package ru.astondevs.mycare.service.cache;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import ru.astondevs.mycare.dto.cache.CacheInvalidationEvent;
import ru.astondevs.mycare.exception.cache.CacheOperationException;

/**
 * Сервис для публикации событий инвалидации кэша.
 * <p>
 * Основные задачи компонента:
 * <ol>
 * <li>Удаление данных из глобального хранилища L2 (Redis) и локального кэша L1 (Caffeine) на текущем инстансе.</li>
 * <li>Уведомление всех остальных инстансов сервиса о необходимости очистить их локальные кэши L1.</li>
 * </ol>
 * <p>
 * <b>Важно:</b> Методы этого сервиса должны вызываться в рамках транзакции изменения данных.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CacheEventPublisher {

    /**
     * Имя топика Redis для рассылки событий инвалидации.
     */
    @Value("${app.cache.redis.topic.invalidation:cache:invalidation}")
    private String invalidationTopic;

    /**
     * Шаблон Redis для отправки сообщений в Pub/Sub.
     */
    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Основной менеджер кэша (CompositeCacheManager).
     */
    private final CacheManager cacheManager;

    /**
     * Выполняет процесс распределенной инвалидации кэша по ключу.
     * <p>
     * Алгоритм действий:
     * <ol>
     * <li><b>Локальная очистка и L2:</b> Синхронный вызов {@code evict()} для гарантии доступности Redis.</li>
     * <li><b>Рассылка события:</b> Отправка {@link CacheInvalidationEvent} выполняется
     * <b>после коммита транзакции</b> (afterCommit). Это предотвращает "Race Condition",
     * когда другие инстансы могли бы вычитать старые данные из БД до завершения обновления.</li>
     * </ol>
     *
     * @param cacheName имя кэша.
     * @param key       ключ удаляемой записи.
     * @throws CacheOperationException если не удалось выполнить синхронную очистку (сбой Redis).
     */
    public void publishEviction(String cacheName, String key) {
        try {
            Cache cache = cacheManager.getCache(cacheName);
            if (cache != null) {
                cache.evict(key);
            }
        } catch (Exception e) {
            log.error("Failed to evict from CacheManager",
                keyValue("cacheName", cacheName),
                keyValue("key", key),
                e
            );
            throw new CacheOperationException("Failed to evict cache key: " + key, e);
        }

        CacheInvalidationEvent event = new CacheInvalidationEvent(cacheName, key);

        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                @Override
                public void afterCommit() {
                    sendEventSafe(event);
                }
            });
        } else {
            sendEventSafe(event);
        }
    }

    /**
     * Безопасная отправка события.
     * В фазе afterCommit мы уже не можем откатить транзакцию БД, поэтому
     * здесь используется стратегия Best Effort (логируем ошибку, но не падаем).
     */
    private void sendEventSafe(CacheInvalidationEvent event) {
        try {
            redisTemplate.convertAndSend(invalidationTopic, event);
        } catch (Exception e) {
            log.error("Failed to publish cache eviction event after commit. " +
                      "Potential cache inconsistency on other nodes.",
                keyValue("topic", invalidationTopic),
                keyValue("event", event),
                e
            );
        }
    }
}
