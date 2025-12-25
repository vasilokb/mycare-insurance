package ru.astondevs.mycare.kafkastarter.configurer.consumer;

import static ru.astondevs.mycare.kafkastarter.util.KafkaStarterUtils.addIfNotNull;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.kafkastarter.properties.consumer.ConsumerProperties;
import java.util.HashMap;
import java.util.Map;

/**
 * Кастомный конфигуратор для {@link ConsumerFactory}.
 * <p>
 * Этот класс заменяет отсутствующий в публичном API Spring Boot "KafkaConsumerFactoryConfigurer".
 * Он отвечает за сборку финальной карты свойств для ConsumerFactory, объединяя:
 * <ol>
 * <li>Стандартные настройки Spring Boot ({@code spring.kafka.*}).</li>
 * <li>Настройки подключения ({@code KafkaConnectionDetails}).</li>
 * <li>Наши кастомные настройки стартера ({@code starter.kafka.consumer.*}).</li>
 * <li>Специфичные настройки для конкретной фабрики (например, JSON или String десериализаторы).</li>
 * </ol>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class StarterKafkaConsumerFactoryConfigurer {

    /**
     * Стандартные свойства Kafka из Spring Boot (spring.kafka.*).
     * Используются как базовый слой конфигурации.
     */
    private final KafkaProperties kafkaProperties;

    /**
     * Кастомные свойства нашего стартера (starter.kafka.*).
     * Имеют приоритет над стандартными свойствами.
     */
    private final KafkaStarterProperties starterProperties;

    /**
     * Детали подключения к кластеру Kafka (bootstrap servers).
     * Предоставляются нашим {@code KafkaStarterConnectionDetailsAutoConfiguration}.
     */
    private final KafkaConnectionDetails connectionDetails;

    /**
     * Хранилище SSL-сертификатов и ключей.
     * Используется для настройки безопасного соединения, если оно включено.
     */
    private final SslBundles sslBundles;

    /**
     * Настраивает переданную фабрику, устанавливая в нее полную карту свойств.
     *
     * @param consumerFactory Фабрика (обычно {@link DefaultKafkaConsumerFactory}), которую нужно настроить.
     * @param extraProperties Дополнительные свойства (например, десериализаторы), специфичные для этой фабрики.
     * @param <K> Тип ключа.
     * @param <V> Тип значения.
     */
    public <K, V> void configure(
        DefaultKafkaConsumerFactory<K, V> consumerFactory,
        Map<String, Object> extraProperties
    ) {
        Map<String, Object> baseProperties = new HashMap<>(
            kafkaProperties.buildConsumerProperties(sslBundles)
        );

        baseProperties.put(
            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
            connectionDetails.getConsumerBootstrapServers()
        );

        applyStarterProperties(baseProperties, starterProperties.getConsumer());

        if (!CollectionUtils.isEmpty(extraProperties)) {
            baseProperties.putAll(extraProperties);
        }

        consumerFactory.updateConfigs(baseProperties);
    }

    /**
     * Переносит настройки из {@link ConsumerProperties} в карту свойств Kafka.
     * <p>
     * Использует утилитарный метод для добавления только не-null значений.
     *
     * @param properties    Целевая карта свойств.
     * @param consumer Объект с настройками консьюмера из стартера.
     */
    private void applyStarterProperties(Map<String, Object> properties, ConsumerProperties consumer) {

        addIfNotNull(
            properties,
            ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
            consumer.getAutoOffsetReset()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
            consumer.getKeyDeserializer()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.ISOLATION_LEVEL_CONFIG,
            consumer.getIsolationLevel()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.MAX_POLL_RECORDS_CONFIG,
            consumer.getMaxPollRecords()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.MAX_POLL_INTERVAL_MS_CONFIG,
            consumer.getMaxPollIntervalMs()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.FETCH_MIN_BYTES_CONFIG,
            consumer.getFetchMinBytes()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.FETCH_MAX_BYTES_CONFIG,
            consumer.getFetchMaxBytes()
        );
        addIfNotNull(
            properties,
            ConsumerConfig.AUTO_COMMIT_INTERVAL_MS_CONFIG,
            consumer.getAutoCommitIntervalMs()
        );

        if (StringUtils.hasText(consumer.getGroupId())) {
            properties.put(ConsumerConfig.GROUP_ID_CONFIG, consumer.getGroupId());
        }
    }
}
