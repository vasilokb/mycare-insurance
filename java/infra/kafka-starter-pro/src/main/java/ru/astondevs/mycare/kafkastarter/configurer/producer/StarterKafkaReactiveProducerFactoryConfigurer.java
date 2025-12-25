package ru.astondevs.mycare.kafkastarter.configurer.producer;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import reactor.kafka.sender.SenderOptions;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.kafkastarter.properties.producer.NonStrictProducerProperties;
import ru.astondevs.mycare.kafkastarter.properties.producer.StrictProducerProperties;
import ru.astondevs.mycare.kafkastarter.util.KafkaStarterUtils;
import java.util.HashMap;
import java.util.Map;

/**
 * Конфигуратор для создания реактивных {@link SenderOptions}.
 * <p>
 * Реализует паттерн "Configurer" для экосистемы Project Reactor и WebFlux.
 * В отличие от блокирующего конфигуратора, методы этого класса возвращают
 * новые экземпляры {@link SenderOptions}, так как они являются неизменяемыми.
 * <p>
 * <b>Ответственность:</b>
 * <ul>
 * <li>Слияние свойств: Spring Boot Defaults + Connection Details + Starter Properties</li>
 * <li>Настройка SSL для реактивного драйвера.</li>
 * <li>Применение стратегий "Strict" (надежность) и "Non-Strict" (производительность).</li>
 * </ul>
 * <b>Критическая особенность (Transactions):</b>
 * При настройке Strict-режима, если задан {@code transactionIdPrefix},
 * конфигуратор автоматически генерирует уникальный {@code transactional.id}
 * (Prefix + UUID), чтобы избежать конфликтов (fencing) при запуске
 * нескольких экземпляров приложения.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class StarterKafkaReactiveProducerFactoryConfigurer {

    /**
     * Нативные свойства Kafka из Spring Boot (spring.kafka.*).
     * Используются как фундамент конфигурации.
     */
    private final KafkaProperties kafkaProperties;

    /**
     * Свойства нашего стартера (starter.kafka.*).
     * Содержат специфичные настройки режимов Strict/Non-Strict.
     */
    private final KafkaStarterProperties starterProperties;

    /**
     * Детали подключения (Bootstrap Servers).
     * Позволяют абстрагироваться от физического расположения брокеров.
     */
    private final KafkaConnectionDetails connectionDetails;

    /**
     * Хранилище SSL-сертификатов.
     * Может быть null, если SSL не используется.
     */
    private final SslBundles sslBundles;

    /**
     * Создает и настраивает {@link SenderOptions} для "Строгого" (Strict) режима.
     * <p>
     * Включает идемпотентность, acks=all и настройки транзакций (если заданы).
     *
     * @param extraProperties Дополнительные свойства, которые нужно добавить или переопределить
     * (например, специфичные сериализаторы).
     * @param <K>             Тип ключа.
     * @param <V>             Тип значения.
     * @return Готовый к использованию, неизменяемый объект {@link SenderOptions}.
     */
    public <K, V> SenderOptions<K, V> configureStrict(Map<String, Object> extraProperties) {

        Map<String, Object> baseProperties = buildBaseProperties();

        applyStrictProperties(
            baseProperties,
            starterProperties.getStrictProducerProperties()
        );

        if (!CollectionUtils.isEmpty(extraProperties)) {
            baseProperties.putAll(extraProperties);
        }

        return SenderOptions.create(baseProperties);
    }

    /**
     * Создает и настраивает {@link SenderOptions} для "Нестрогого" (Non-Strict) режима.
     * <p>
     * Оптимизирует настройки для высокой пропускной способности (batching, linger.ms).
     *
     * @param extraProperties Дополнительные свойства.
     * @param <K>             Тип ключа.
     * @param <V>             Тип значения.
     * @return Готовый к использованию, неизменяемый объект {@link SenderOptions}.
     */
    public <K, V> SenderOptions<K, V> configureNonStrict(Map<String, Object> extraProperties) {

        Map<String, Object> baseProperties = buildBaseProperties();

        applyNonStrictProperties(
            baseProperties,
            starterProperties.getNonStrictProducerProperties()
        );

        if (!CollectionUtils.isEmpty(extraProperties)) {
            baseProperties.putAll(extraProperties);
        }

        return SenderOptions.create(baseProperties);
    }

    /**
     * Формирует базовую карту свойств, объединяя Spring Boot Defaults и Connection Details.
     * <p>
     * Использует {@link KafkaProperties#buildProducerProperties}, который автоматически
     * обрабатывает SSL-бандлы, если они переданы.
     *
     * @return Карта базовых свойств.
     */
    private Map<String, Object> buildBaseProperties() {

        Map<String, Object> baseProperties = new HashMap<>(
            kafkaProperties.buildProducerProperties(sslBundles)
        );
        baseProperties.put(
            ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
            connectionDetails.getProducerBootstrapServers()
        );

        return baseProperties;
    }

    /**
     * Применяет свойства Strict режима.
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
        if (StringUtils.hasText(strictProducerProperties.getTransactionIdPrefix())) {
            String uniqueTransactionalId =
                strictProducerProperties.getTransactionIdPrefix() + "-" +
                UUID.randomUUID();

            baseProperties.put(
                ProducerConfig.TRANSACTIONAL_ID_CONFIG, uniqueTransactionalId
            );
        }
    }

    /**
     * Применяет свойства Non-Strict режима.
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
