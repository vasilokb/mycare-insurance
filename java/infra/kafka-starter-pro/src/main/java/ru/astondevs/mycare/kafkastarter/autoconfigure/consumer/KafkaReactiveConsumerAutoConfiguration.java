package ru.astondevs.mycare.kafkastarter.autoconfigure.consumer;

import static ru.astondevs.mycare.kafkastarter.util.KafkaStarterUtils.addIfNotNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import reactor.kafka.receiver.ReceiverOptions;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.properties.consumer.ConsumerProperties;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;

/**
 * Автоконфигурация для создания бинов Kafka Consumer для реактивных приложений.
 * <p>
 * Активируется только в REACTIVE-окружении (WebFlux) и при наличии
 * {@code starter.kafka.consumer.enabled=true}.
 * <p>
 * <b>Архитектурное решение:</b>
 * Эта конфигурация создает два бина {@link ReceiverOptions}, предоставляя
 * разработчику гибкий выбор стратегии десериализации:
 * <ol>
 * <li>{@code jsonKafkaReceiverOptions} ({@literal @Primary}):
 * Для автоматической JSON-десериализации (в DTO) с {@link ErrorHandlingDeserializer}
 * для защиты от "poison pill".</li>
 * <li>{@code stringKafkaReceiverOptions}:
 * Для получения "сырого" String-payload (например, для аудита или ручного парсинга).</li>
 * </ol>
 * <p>
 * Использует {@literal @AutoConfigureBefore(name = "...ReactorKafkaAutoConfiguration")},
 * чтобы "победить" в гонке конфигураций Spring Boot и гарантировать,
 * что дефолтные бины Spring не будут созданы.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@AutoConfigureBefore(
    name = "org.springframework.boot.autoconfigure.kafka.ReactorKafkaAutoConfiguration"
)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
@ConditionalOnProperty(
    prefix = "starter.kafka.consumer",
    name = "enabled",
    havingValue = "true"
)
public class KafkaReactiveConsumerAutoConfiguration extends KafkaAutoConfigurationBase {

    /**
     * Конструктор для инъекции корневых свойств Kafka-стартера.
     *
     * @param kafkaProperties Корневой бин конфигурации.
     */
    public KafkaReactiveConsumerAutoConfiguration(KafkaStarterProperties kafkaProperties) {
        super(kafkaProperties);
    }

    /**
     * Создает {@literal @Primary} (основной) бин {@link ReceiverOptions},
     * настроенный на JSON-десериализацию.
     * <p>
     * Этот бин будет инжектироваться по умолчанию, если разработчик
     * просто запросит {@code ReceiverOptions<String, Object>}.
     * <p>
     * Использует {@link ErrorHandlingDeserializer} для защиты от "poison pill".
     *
     * @return Сконфигурированный, но не подписанный {@link ReceiverOptions} для JSON.
     */
    @Bean("jsonKafkaReceiverOptions")
    @Primary
    @ConditionalOnMissingBean(name = "jsonKafkaReceiverOptions")
    public ReceiverOptions<String, Object> jsonKafkaReceiverOptions() {

        ConsumerProperties consumerSettings = kafkaStarterProperties.getConsumer();

        Map<String, Object> kafkaConsumerConfig =
            buildBaseReactiveConsumerConfig(consumerSettings);

        kafkaConsumerConfig.put(
            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class
        );
        addIfNotNull(kafkaConsumerConfig,
            ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS,
            consumerSettings.getValueDeserializer()
        );
        addIfNotNull(kafkaConsumerConfig,
            JsonDeserializer.TRUSTED_PACKAGES, consumerSettings.getTrustedPackages()
        );
        kafkaConsumerConfig.put(JsonDeserializer.USE_TYPE_INFO_HEADERS, false);
        kafkaConsumerConfig.put(JsonDeserializer.VALUE_DEFAULT_TYPE, Object.class.getName());

        kafkaConsumerConfig.putAll(buildSslConfig());

        return ReceiverOptions.<String, Object>create(kafkaConsumerConfig)
            .subscription(Collections.emptyList());
    }

    /**
     * Создает альтернативный бин {@link ReceiverOptions},
     * настроенный на "сырую" String-десериализацию.
     * <p>
     * Для использования этого бина разработчик должен
     * инжектировать его с помощью {@literal @Qualifier("stringKafkaReceiverOptions")}.
     * <p>
     * Идеально подходит для консьюмеров, которым нужен "сырой" JSON
     * для ручного парсинга, аудита или Idempotent Filter.
     *
     * @return Сконфигурированный, но не подписанный {@link ReceiverOptions} для String.
     */
    @Bean("stringKafkaReceiverOptions")
    @ConditionalOnMissingBean(name = "stringKafkaReceiverOptions")
    public ReceiverOptions<String, Object> stringKafkaReceiverOptions() {

        ConsumerProperties consumerSettings = kafkaStarterProperties.getConsumer();

        Map<String, Object> kafkaConsumerConfig =
            buildBaseReactiveConsumerConfig(consumerSettings);

        kafkaConsumerConfig.put(
            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class
        );

        kafkaConsumerConfig.putAll(buildSslConfig());

        return ReceiverOptions.<String, Object>create(kafkaConsumerConfig)
            .subscription(Collections.emptyList());
    }

    /**
     * Вспомогательный метод для сборки общей (не зависящей от
     * десериализатора) конфигурационной карты для Kafka Consumer.
     * <p>
     * Использует метод {@code addIfNotNull} (унаследованный
     * от {@link KafkaAutoConfigurationBase}), чтобы предотвратить
     * {@code ConfigException} или {@code NPE} при старте, если какие-либо
     * свойства не заданы.
     *
     * @param consumerSettings Свойства консьюмера из {@code application.yml}.
     * @return {@link Map} с базовой конфигурацией Kafka.
     */
    private Map<String, Object> buildBaseReactiveConsumerConfig(
        ConsumerProperties consumerSettings
    ) {
        Map<String, Object> kafkaConsumerConfig = new HashMap<>();

        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, consumerSettings.getBootstrapServers()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.GROUP_ID_CONFIG, consumerSettings.getGroupId()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, consumerSettings.getKeyDeserializer()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, consumerSettings.getAutoOffsetReset()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.ISOLATION_LEVEL_CONFIG, consumerSettings.getIsolationLevel()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.MAX_POLL_RECORDS_CONFIG, consumerSettings.getMaxPollRecords()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.MAX_POLL_INTERVAL_MS_CONFIG, consumerSettings.getMaxPollIntervalMs()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.FETCH_MIN_BYTES_CONFIG, consumerSettings.getFetchMinBytes()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.FETCH_MAX_BYTES_CONFIG, consumerSettings.getFetchMaxBytes()
        );
        addIfNotNull(kafkaConsumerConfig,
            ConsumerConfig.AUTO_COMMIT_INTERVAL_MS_CONFIG, consumerSettings.getAutoCommitIntervalMs()
        );
        kafkaConsumerConfig.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, false);

        return kafkaConsumerConfig;
    }
}
