package ru.astondevs.mycare.config.ratelimit.limiter;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.gateway.filter.ratelimit.RateLimiter;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.config.ratelimit.config.RateLimitProperties;

/**
 * Динамическая реализация {@link RateLimiter} для ограничения скорости запросов с поддержкой Redis.
 * Обеспечивает гибкую настройку лимитов для различных маршрутов (сервисов) на основе конфигурации.
 *
 * <p>Основные особенности:</p>
 * <ul>
 *   <li>Использует Redis для хранения состояния лимитов</li>
 *   <li>Поддерживает разные настройки лимитов для каждого маршрута</li>
 *   <li>Автоматически применяет политику по умолчанию для новых маршрутов</li>
 *   <li>Логирует загруженные конфигурации лимитов</li>
 * </ul>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Slf4j
@Component("dynamicRateLimiter")
@Primary
public class DynamicRateLimiter implements RateLimiter<RedisRateLimiter.Config> {

    /**
     * Основной Redis-ограничитель, используемый для всех операций.
     */
    private final RedisRateLimiter masterLimiter;

    /**
     * Конфигурация лимитов по умолчанию.
     */
    private final RedisRateLimiter.Config defaultConfig;

    /**
     * Создает динамический ограничитель скорости с настройками из конфигурации.
     *
     * @param redisTemplate реактивный Redis-шаблон для работы с Redis
     * @param script        Lua-скрипт для атомарных операций в Redis
     * @param properties    свойства конфигурации лимитов
     */
    public DynamicRateLimiter(ReactiveStringRedisTemplate redisTemplate,
        @Qualifier("redisRequestRateLimiterScript") RedisScript<List<Long>> script,
        RateLimitProperties properties) {

        this.masterLimiter = new RedisRateLimiter(redisTemplate, script, null);

        this.defaultConfig = new RedisRateLimiter.Config()
            .setReplenishRate(properties.getDefaultPolicy().getReplenishRate())
            .setBurstCapacity(properties.getDefaultPolicy().getBurstCapacity());

        this.masterLimiter.getConfig().put("default", defaultConfig);

        if (properties.getServices() != null) {
            properties.getServices().forEach((routeId, config) -> {
                RedisRateLimiter.Config redisConfig = new RedisRateLimiter.Config()
                    .setReplenishRate(config.getReplenishRate())
                    .setBurstCapacity(config.getBurstCapacity());

                this.masterLimiter.getConfig().put(routeId, redisConfig);

                log.info("Rate limits loaded for route:",
                    keyValue("routeId", routeId),
                    keyValue("replenish", config.getReplenishRate()),
                    keyValue("burst", config.getBurstCapacity())
                );
            });
        }
    }

    /**
     * Проверяет разрешен ли запрос для указанного маршрута и идентификатора.
     *
     * @param routeId идентификатор маршрута (сервиса)
     * @param id      идентификатор пользователя или клиента (keycloakId)
     * @return результат проверки с информацией о доступных зап росах
     */
    @Override
    public Mono<Response> isAllowed(String routeId, String id) {
        this.masterLimiter.getConfig().putIfAbsent(routeId, defaultConfig);

        return masterLimiter.isAllowed(routeId, id);
    }

    /**
     * Возвращает текущие конфигурации лимитов для всех маршрутов.
     */
    @Override
    public Map<String, RedisRateLimiter.Config> getConfig() {
        return masterLimiter.getConfig();
    }

    /**
     * Возвращает класс конфигурации, используемый этим ограничителем.
     */
    @Override
    public Class<RedisRateLimiter.Config> getConfigClass() {
        return RedisRateLimiter.Config.class;
    }

    /**
     * Создает новый экземпляр конфигурации лимитов.
     */
    @Override
    public RedisRateLimiter.Config newConfig() {
        return new RedisRateLimiter.Config();
    }
}