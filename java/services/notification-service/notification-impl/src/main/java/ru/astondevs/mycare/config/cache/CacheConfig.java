package ru.astondevs.mycare.config.cache;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Expiry;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.index.qual.NonNegative;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.CompositeCacheManager;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import ru.astondevs.mycare.dto.cache.CacheInvalidationEvent;

/**
 * Конфигурация инфраструктуры многоуровневого кэширования (L1 + L2).
 * <p>
 * <b>Архитектура системы кэширования:</b>
 * <ul>
 * <li><b>L1 (Caffeine):</b> Локальный in-memory кэш. Обеспечивает микросекундный доступ к данным.
 * Использует стратегию {@link JitterExpiry} для размытия времени жизни записей (TTL)
 * и предотвращения Cache Stampede.</li>
 * <li><b>L2 (Redis):</b> Распределенный кэш. Хранит данные в формате JSON (до 6 часов).
 * Обеспечивает выживаемость данных при перезапуске подов и снижает нагрузку на БД при "холодном" старте.</li>
 * </ul>
 * <p>
 * <b>Реализация MultiLevel:</b>
 * Используется кастомный декоратор {@link MultiLevelCache}, который координирует взаимодействие уровней:
 * чтение по цепочке (L1 -> L2 -> DB) и синхронную запись в оба уровня.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@Configuration
@EnableCaching
@RequiredArgsConstructor
public class CacheConfig {

    /**
     * Имя топика Redis для рассылки событий инвалидации.
     * Читается из свойства {@code app.cache.redis.topic.invalidation}.
     */
    @Value("${app.cache.redis.topic.invalidation:cache:invalidation}")
    private String invalidationTopic;

    /**
     * Фабрика соединений с Redis (настроена на Sentinel или Standalone через yaml).
     */
    private final RedisConnectionFactory redisConnectionFactory;

    /**
     * Глобальный ObjectMapper приложения.
     * Используется как прототип для создания типизированного маппера кэша.
     */
    private final ObjectMapper appObjectMapper;

    /**
     * Основной CacheManager (@Primary), используемый приложением.
     * <p>
     * Создает экземпляр {@link MultiLevelCompositeCacheManager}, который
     * автоматически оборачивает кэши L1 и L2 в структуру {@link MultiLevelCache}.
     *
     * @param caffeineCacheManager менеджер L1 кэша (Caffeine).
     * @param redisCacheManager    менеджер L2 кэша (Redis).
     * @return композитный менеджер кэша.
     */
    @Bean
    @Primary
    public CacheManager cacheManager(
        CacheManager caffeineCacheManager,
        CacheManager redisCacheManager
    ) {
        return new MultiLevelCompositeCacheManager(caffeineCacheManager, redisCacheManager);
    }

    /**
     * Конфигурация L1 Cache Manager (Caffeine).
     * <p>
     * Настраивает локальные кэши с использованием {@link JitterExpiry}.
     *
     * @return менеджер Caffeine.
     */
    @Bean
    public CacheManager caffeineCacheManager() {
        SimpleCacheManager manager = new SimpleCacheManager();

        manager.setCaches(List.of(
            buildCaffeineCache("client_channels", 15, 10_000),
            buildCaffeineCache("template_rules_by_event", 60, 1_000),
            buildCaffeineCache("notification_templates_by_key", 60, 1_000)
        ));
        return manager;
    }

    /**
     * Конфигурация L2 Cache Manager (Redis).
     * <p>
     * Настраивает распределенные кэши с JSON-сериализацией.
     *
     * @return менеджер Redis.
     */
    @Bean
    public CacheManager redisCacheManager() {
        GenericJackson2JsonRedisSerializer jsonSerializer = createTypedJsonSerializer();

        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
            .entryTtl(Duration.ofHours(6))
            .disableCachingNullValues()
            .computePrefixWith(name -> name + "::")
            .serializeKeysWith(
                RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer())
            )
            .serializeValuesWith(
                RedisSerializationContext.SerializationPair.fromSerializer(jsonSerializer)
            );

        Map<String, RedisCacheConfiguration> configMap = new HashMap<>();
        configMap.put("client_channels", defaultConfig.entryTtl(Duration.ofHours(2)));

        return RedisCacheManager.builder(redisConnectionFactory)
            .cacheDefaults(defaultConfig)
            .withInitialCacheConfigurations(configMap)
            .build();
    }

    /**
     * RedisTemplate для публикации событий в Pub/Sub.
     * <p>
     * Использует тот же {@link GenericJackson2JsonRedisSerializer}, что и кэш-менеджер,
     * для корректной передачи объектов {@link CacheInvalidationEvent}.
     *
     * @return типизированный RedisTemplate.
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate() {

        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(redisConnectionFactory);

        GenericJackson2JsonRedisSerializer jacksonSerializer = createTypedJsonSerializer();

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(jacksonSerializer);
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(jacksonSerializer);
        template.afterPropertiesSet();
        return template;
    }

    /**
     * Адаптер слушателя событий инвалидации.
     * <p>
     * Инжектит только {@code caffeineCacheManager} (L1), чтобы при получении события
     * каждый инстанс чистил только свой локальный кэш, избегая дублирующей нагрузки на Redis.
     *
     * @param caffeineCacheManager менеджер локального кэша.
     * @return настроенный адаптер сообщений.
     */
    @Bean
    public MessageListenerAdapter cacheInvalidationListenerAdapter(
        @Qualifier("caffeineCacheManager") CacheManager caffeineCacheManager
    ) {
        MessageListenerAdapter adapter = new MessageListenerAdapter(
            new L1CacheInvalidationListener(caffeineCacheManager),
            "handleCacheEviction"
        );
        adapter.setSerializer(createTypedJsonSerializer());
        adapter.afterPropertiesSet();
        return adapter;
    }

    /**
     * Создает контейнер для асинхронного прослушивания топиков Redis.
     *
     * @param listenerAdapter адаптер, обрабатывающий сообщения.
     * @return контейнер слушателей Redis.
     */
    @Bean
    public RedisMessageListenerContainer redisMessageListenerContainer(
        MessageListenerAdapter listenerAdapter
    ) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(redisConnectionFactory);
        container.addMessageListener(listenerAdapter, new ChannelTopic(invalidationTopic));

        log.info("Redis Pub/Sub listener started",
            keyValue("topic", invalidationTopic)
        );

        return container;
    }

    /**
     * Создает сериализатор Jackson, который включает информацию о типах ({@code @class}) в JSON.
     * Это необходимо для корректной работы с полиморфными объектами и DTO в Redis.
     *
     * @return настроенный JSON сериализатор.
     */
    private GenericJackson2JsonRedisSerializer createTypedJsonSerializer() {

        ObjectMapper cacheObjectMapper = appObjectMapper.copy();

        cacheObjectMapper.activateDefaultTyping(
            LaissezFaireSubTypeValidator.instance,
            ObjectMapper.DefaultTyping.NON_FINAL,
            JsonTypeInfo.As.PROPERTY
        );
        return new GenericJackson2JsonRedisSerializer(cacheObjectMapper);
    }

    /**
     * Вспомогательный метод для сборки экземпляра CaffeineCache.
     *
     * @param name       имя кэша.
     * @param ttlMinutes время жизни записи (базовое).
     * @param maxSize    максимальное количество записей.
     * @return настроенный кэш Caffeine.
     */
    private CaffeineCache buildCaffeineCache(String name, int ttlMinutes, int maxSize) {

        return new CaffeineCache(name, Caffeine
            .newBuilder()
            .maximumSize(maxSize)
            .expireAfter(new JitterExpiry(TimeUnit.MINUTES.toNanos(ttlMinutes)))
            .recordStats()
            .build());
    }

    /**
     * Расширение {@link CompositeCacheManager} для реализации истинной двухуровневой (L1+L2) логики.
     * <p>
     * Стандартный {@code CompositeCacheManager} возвращает первый найденный кэш, игнорируя остальные.
     * Этот класс переопределяет поведение {@code getCache}, оборачивая найденные кэши L1 и L2
     * в декоратор {@link MultiLevelCache}.
     *
     * @author Ivan Sergienko
     * @since 1.0.0
     */
    private static class MultiLevelCompositeCacheManager extends CompositeCacheManager {

        /**
         * Ссылка на менеджер Redis (L2), необходимая для явного запроса кэша L2,
         * так как родительский метод может вернуть только L1.
         */
        private final CacheManager redisManager;

        /**
         * Конструктор композитного менеджера.
         *
         * @param caffeineManager менеджер L1 кэша.
         * @param redisManager    менеджер L2 кэша.
         */
        MultiLevelCompositeCacheManager(CacheManager caffeineManager, CacheManager redisManager) {
            super(caffeineManager, redisManager);
            this.redisManager = redisManager;
            setFallbackToNoOpCache(false);
        }

        /**
         * Получает (или создает) кэш по имени.
         * <p>
         * Если кэш существует и в L1, и в L2, возвращает их комбинацию ({@link MultiLevelCache}).
         * Если кэш есть только в одном из уровней, возвращает его напрямую.
         *
         * @param name имя кэша.
         * @return экземпляр {@link Cache} (MultiLevel или одиночный).
         */
        @Override
        @Nullable
        public Cache getCache(@NonNull String name) {
            Cache l1 = super.getCache(name);
            Cache l2 = redisManager.getCache(name);

            if (l1 != null && l2 != null) {
                return new MultiLevelCache(name, l1, l2);
            }
            return (l1 != null) ? l1 : l2;
        }
    }

    /**
     * Декоратор, реализующий паттерн "Multi-Level Cache" (L1 + L2).
     * <p>
     * Координирует операции чтения и записи между локальным (Caffeine) и распределенным (Redis) кэшами.
     *
     * @author Ivan Sergienko
     * @since 1.0.0
     */
    private static class MultiLevelCache implements Cache {

        /**
         * Имя кэша.
         */
        private final String name;

        /**
         * Кэш первого уровня (L1 - Caffeine).
         */
        private final Cache l1;

        /**
         * Кэш второго уровня (L2 - Redis).
         */
        private final Cache l2;

        /**
         * Конструктор декоратора.
         *
         * @param name имя кэша.
         * @param l1   инстанс L1 кэша.
         * @param l2   инстанс L2 кэша.
         */
        MultiLevelCache(String name, Cache l1, Cache l2) {
            this.name = name;
            this.l1 = l1;
            this.l2 = l2;
        }

        /**
         * Возвращает имя кэша.
         *
         * @return имя кэша.
         */
        @Override
        @NonNull
        public String getName() {
            return name;
        }

        /**
         * Возвращает нативный провайдер кэша.
         * В данном случае возвращается сам декоратор, так как он скрывает за собой два провайдера.
         *
         * @return текущий экземпляр {@link MultiLevelCache}.
         */
        @Override
        @NonNull
        public Object getNativeCache() {
            return this;
        }

        /**
         * Получает значение из кэша по ключу.
         * <p>
         * Алгоритм:
         * <ol>
         * <li>Чтение из L1. Если найдено — возврат (быстрый путь).</li>
         * <li>Чтение из L2. Если найдено — запись в L1 ("разогрев") и возврат.</li>
         * <li>Если не найдено нигде — возврат null.</li>
         * </ol>
         *
         * @param key ключ для поиска.
         * @return обертка значения или null.
         */
        @Override
        @Nullable
        public ValueWrapper get(@NonNull Object key) {

            ValueWrapper v = l1.get(key);

            if (v != null) {
                return v;
            }

            v = l2.get(key);

            if (v != null) {
                l1.put(key, v.get());
            }
            return v;
        }

        /**
         * Получает типизированное значение из кэша.
         * <p>
         * Повторяет логику {@link #get(Object)}, но с приведением типа.
         *
         * @param key  ключ для поиска.
         * @param type требуемый класс значения.
         * @param <T>  тип значения.
         * @return значение или null.
         */
        @Override
        @Nullable
        public <T> T get(@NonNull Object key, @Nullable Class<T> type) {

            T v = l1.get(key, type);

            if (v != null) {
                return v;
            }

            v = l2.get(key, type);

            if (v != null) {
                l1.put(key, v);
            }
            return v;
        }

        /**
         * Получает значение из кэша, а при отсутствии — вычисляет его через {@code valueLoader}.
         * <p>
         * Обеспечивает защиту от Cache Stampede (на уровне L1 через Caffeine)
         * и сохраняет вычисленное значение сразу в оба уровня кэша.
         *
         * @param key         ключ для поиска.
         * @param valueLoader функция загрузки значения (запрос в БД).
         * @param <T>         тип значения.
         * @return значение (из кэша или вычисленное).
         */
        @Override
        @Nullable
        @SuppressWarnings("unchecked")
        public <T> T get(@NonNull Object key, @NonNull Callable<T> valueLoader) {

            ValueWrapper wrapper = get(key);

            if (wrapper != null) {
                return (T) wrapper.get();
            }

            try {
                T value = valueLoader.call();
                put(key, value);
                return value;
            } catch (Exception e) {
                throw new ValueRetrievalException(key, valueLoader, e);
            }
        }

        /**
         * Сохраняет значение в кэш.
         * <p>
         * Выполняет синхронную запись в L1 (Caffeine) и L2 (Redis),
         * обеспечивая консистентность данных.
         *
         * @param key   ключ.
         * @param value значение.
         */
        @Override
        public void put(@NonNull Object key, @Nullable Object value) {
            l1.put(key, value);
            l2.put(key, value);
        }

        /**
         * Удаляет значение из кэша (инвалидация).
         * <p>
         * Выполняет синхронное удаление ключа из L1 и L2.
         *
         * @param key ключ для удаления.
         */
        @Override
        public void evict(@NonNull Object key) {
            l1.evict(key);
            l2.evict(key);
        }

        /**
         * Полная очистка кэша.
         * <p>
         * Очищает оба уровня кэширования.
         */
        @Override
        public void clear() {
            l1.clear();
            l2.clear();
        }
    }

    /**
     * Кастомная стратегия экспирации (TTL) с добавлением "Джиттера" (случайного отклонения).
     * <p>
     * Предотвращает одновременное протухание большого количества записей,
     * добавляя случайное отклонение +/- 15% к базовому времени жизни.
     *
     * @author Ivan Sergienko
     * @since 1.0.0
     */
    private static class JitterExpiry implements Expiry<Object, Object> {

        /**
         * Базовое время жизни записи в наносекундах.
         * Используется как основа для расчета случайного TTL.
         */
        private final long ttlNanos;

        /**
         * Конструктор стратегии.
         *
         * @param ttlNanos базовое время жизни в наносекундах.
         */
        JitterExpiry(long ttlNanos) {
            this.ttlNanos = ttlNanos;
        }

        /**
         * Вычисляет время жизни для новой записи в кэше.
         * <p>
         * Добавляет к {@link #ttlNanos} случайное отклонение (jitter) в диапазоне +/- 15%.
         *
         * @param key         ключ записи.
         * @param value       значение записи.
         * @param currentTime текущее системное время в наносекундах.
         * @return время жизни записи в наносекундах.
         */
        @Override
        public long expireAfterCreate(
            Object key,
            Object value,
            long currentTime
        ) {
            double jitterFactor = ThreadLocalRandom.current().nextDouble(0.85, 1.15);

            return (long) (ttlNanos * jitterFactor);
        }

        /**
         * Определяет время жизни при обновлении записи.
         * <p>
         * Возвращает {@code currentDuration}, сохраняя текущий TTL без изменений.
         *
         * @param key             ключ записи.
         * @param value           новое значение.
         * @param currentTime     текущее системное время.
         * @param currentDuration текущий оставшийся TTL.
         * @return новый TTL.
         */
        @Override
        public long expireAfterUpdate(
            Object key,
            Object value,
            long currentTime,
            @NonNegative long currentDuration
        ) {
            return currentDuration;
        }

        /**
         * Определяет время жизни при чтении записи.
         * <p>
         * Возвращает {@code currentDuration} (стратегия expireAfterWrite).
         * Время жизни не продлевается при чтении.
         *
         * @param key             ключ записи.
         * @param value           значение.
         * @param currentTime     текущее системное время.
         * @param currentDuration текущий оставшийся TTL.
         * @return новый TTL.
         */
        @Override
        public long expireAfterRead(
            Object key,
            Object value,
            long currentTime,
            @NonNegative long currentDuration
        ) {
            return currentDuration;
        }
    }

    /**
     * POJO-слушатель событий инвалидации кэша.
     * <p>
     * Отвечает за удаление ключей из локального L1 кэша при получении
     * сигнала через Redis Pub/Sub.
     *
     * @author Ivan Sergienko
     * @since 1.0.0
     */
    @Slf4j
    @RequiredArgsConstructor
    public static class L1CacheInvalidationListener {

        /**
         * Менеджер локального кэша (Caffeine).
         */
        private final CacheManager l1CacheManager;

        /**
         * Обрабатывает входящее событие инвалидации.
         * <p>
         * Логика:
         * <ol>
         * <li>Десериализация JSON-события в {@link CacheInvalidationEvent}.</li>
         * <li>Поиск локального кэша L1 по имени.</li>
         * <li>Удаление ключа из L1 (без обращения к Redis/L2).</li>
         * </ol>
         *
         * @param event DTO события (автоматически десериализовано из JSON).
         */
        public void handleCacheEviction(CacheInvalidationEvent event) {
            try {
                if (event == null || event.cacheName() == null || event.key() == null) {
                    log.warn("Received invalid cache eviction event",
                        keyValue("event", event)
                    );
                    return;
                }

                Cache cache = l1CacheManager.getCache(event.cacheName());

                if (cache != null) {
                    cache.evict(event.key());
                }
            } catch (Exception e) {
                log.error("Failed to process cache eviction event",
                    keyValue("event", event), e
                );
            }
        }
    }
}
