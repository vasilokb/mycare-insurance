package ru.astondevs.mycare.kafkastarter.configurer.producer;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.kafkastarter.properties.producer.NonStrictProducerProperties;
import ru.astondevs.mycare.kafkastarter.properties.producer.StrictProducerProperties;
import ru.astondevs.mycare.kafkastarter.util.KafkaStarterUtils;
import java.util.HashMap;
import java.util.Map;

/**
 * Кастомный конфигуратор для {@link ProducerFactory}.
 * <p>
 * Этот класс реализует паттерн "Configurer" для гибкой настройки фабрик Продюсеров.
 * Он инкапсулирует сложную логику объединения свойств из разных источников в правильном порядке:
 * <ol>
 * <li><b>Spring Boot Defaults:</b> Нативные настройки из {@code spring.kafka.*} и SSL-бандлы.</li>
 * <li><b>Connection Details:</b> Динамические параметры подключения (Bootstrap Servers),
 * предоставляемые нашим {@code KafkaStarterConnectionDetailsAutoConfiguration}.</li>
 * <li><b>Starter Properties:</b> Кастомные настройки стартера (Strict или Non-Strict режимы),
 * которые переопределяют дефолты.</li>
 * <li><b>Specific Properties:</b> Настройки, переданные "вручную" (например, для Avro),
 * имеющие наивысший приоритет.</li>
 * </ol>
 * <p>
 * <b>Важная особенность (Кластеризация):</b>
 * Класс отвечает за корректную установку {@code transactionIdPrefix} через метод
 * {@link DefaultKafkaProducerFactory#setTransactionIdPrefix(String)}. Это критически важно
 * для предотвращения "fencing" (зомби-продюсеров) при запуске нескольких инстансов
 * микросервиса в Kubernetes.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class StarterKafkaProducerFactoryConfigurer {

    /**
     * Стандартные свойства Kafka из Spring Boot.
     */
    private final KafkaProperties kafkaProperties;

    /**
     * Свойства нашего стартера (содержат настройки Strict/Non-Strict).
     */
    private final KafkaStarterProperties starterProperties;

    /**
     * Детали подключения (bootstrap servers), предоставляемые стартером.
     */
    private final KafkaConnectionDetails connectionDetails;

    /**
     * Хранилище SSL-сертификатов.
     */
    private final SslBundles sslBundles;

    /**
     * Настраивает фабрику для "Строгого" (Transactional/Idempotent) продюсера.
     * <p>
     * Применяет настройки из {@code starter.kafka.strict-producer} (acks=all, idempotence=true)
     * и устанавливает префикс транзакций на фабрике для автоматической генерации уникальных ID.
     *
     * @param factory         Фабрика продюсеров (обычно {@link DefaultKafkaProducerFactory}).
     * @param extraProperties Дополнительные свойства, специфичные для данной фабрики.
     * @param <K>             Тип ключа.
     * @param <V>             Тип значения.
     */
    public <K, V> void configureStrict(
        DefaultKafkaProducerFactory<K, V> factory,
        Map<String, Object> extraProperties
    ) {
        Map<String, Object> baseProperties = buildBaseProperties();

        applyStrictProperties(baseProperties, starterProperties.getStrictProducerProperties());

        if (!CollectionUtils.isEmpty(extraProperties)) {
            baseProperties.putAll(extraProperties);
        }

        factory.updateConfigs(baseProperties);

        String txPrefix = starterProperties.getStrictProducerProperties().getTransactionIdPrefix();

        if (StringUtils.hasText(txPrefix)) {
            factory.setTransactionIdPrefix(txPrefix);
        }
    }

    /**
     * Настраивает фабрику для "Нестрогого" продюсера.
     * <p>
     * Применяет настройки из {@code starter.kafka.non-strict-producer} (acks=1, compression, batching).
     *
     * @param factory         Фабрика продюсеров для настройки.
     * @param extraProperties Дополнительные свойства.
     * @param <K>             Тип ключа.
     * @param <V>             Тип значения.
     */
    public <K, V> void configureNonStrict(
        DefaultKafkaProducerFactory<K, V> factory,
        Map<String, Object> extraProperties
    ) {
        Map<String, Object> baseProperties = buildBaseProperties();

        applyNonStrictProperties(baseProperties, starterProperties.getNonStrictProducerProperties());

        if (!CollectionUtils.isEmpty(extraProperties)) {
            baseProperties.putAll(extraProperties);
        }

        factory.updateConfigs(baseProperties);
    }

    /**
     * Собирает базовую конфигурацию на основе свойств Spring Boot и ConnectionDetails.
     * <p>
     * Это фундамент для всех продюсеров, гарантирующий корректное подключение
     * и SSL-защиту.
     *
     * @return Карта базовых свойств.
     */
    private Map<String, Object> buildBaseProperties() {

        Map<String, Object> properties = new HashMap<>(
            kafkaProperties.buildProducerProperties(sslBundles)
        );
        properties.put(
            ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, connectionDetails.getProducerBootstrapServers()
        );

        return properties;
    }

    /**
     * Применяет свойства "Строгого" продюсера к карте конфигурации.
     *
     * @param baseProperties      Целевая карта свойств.
     * @param strictProducerProperties Объект с настройками Strict Producer из стартера.
     */
    private void applyStrictProperties(
        Map<String, Object> baseProperties,
        StrictProducerProperties strictProducerProperties
    ) {
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.ACKS_CONFIG,
            strictProducerProperties.getAcks()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.RETRIES_CONFIG,
            strictProducerProperties.getRetries()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
            strictProducerProperties.getKeySerializer()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
            strictProducerProperties.getValueSerializer()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.DELIVERY_TIMEOUT_MS_CONFIG,
            strictProducerProperties.getDeliveryTimeoutMs()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.LINGER_MS_CONFIG,
            strictProducerProperties.getLingerMs()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.REQUEST_TIMEOUT_MS_CONFIG,
            strictProducerProperties.getRequestTimeoutMs()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG,
            strictProducerProperties.isEnableIdempotence()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.MAX_IN_FLIGHT_REQUESTS_PER_CONNECTION,
            strictProducerProperties.getMaxInFlightRequestsPerConnection()
        );
    }

    /**
     * Применяет свойства "Нестрогого" продюсера к карте конфигурации.
     *
     * @param baseProperties         Целевая карта свойств.
     * @param nonStrictProducerProperties Объект с настройками Non-Strict Producer из стартера.
     */
    private void applyNonStrictProperties(
        Map<String, Object> baseProperties,
        NonStrictProducerProperties nonStrictProducerProperties
    ) {
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.ACKS_CONFIG,
            nonStrictProducerProperties.getAcks()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.RETRIES_CONFIG,
            nonStrictProducerProperties.getRetries()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
            nonStrictProducerProperties.getKeySerializer()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
            nonStrictProducerProperties.getValueSerializer()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.LINGER_MS_CONFIG,
            nonStrictProducerProperties.getLingerMs()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.COMPRESSION_TYPE_CONFIG,
            nonStrictProducerProperties.getCompressionType()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.BATCH_SIZE_CONFIG,
            nonStrictProducerProperties.getBatchSize()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.DELIVERY_TIMEOUT_MS_CONFIG,
            nonStrictProducerProperties.getDeliveryTimeoutMs()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.REQUEST_TIMEOUT_MS_CONFIG,
            nonStrictProducerProperties.getRequestTimeoutMs()
        );
        KafkaStarterUtils.addIfNotNull(
            baseProperties,
            ProducerConfig.MAX_BLOCK_MS_CONFIG,
            nonStrictProducerProperties.getMaxBlockMs()
        );
    }
}
