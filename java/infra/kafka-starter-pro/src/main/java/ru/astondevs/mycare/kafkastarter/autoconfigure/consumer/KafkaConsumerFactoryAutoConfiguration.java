package ru.astondevs.mycare.kafkastarter.autoconfigure.consumer;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.configurer.consumer.StarterKafkaConsumerFactoryConfigurer;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import java.util.Map;

/**
 * Автоконфигурация, отвечающая за создание бинов {@link ConsumerFactory} для императивных (SERVLET) приложений.
 * <p>
 * Данный класс разделяет логику настройки (в {@link StarterKafkaConsumerFactoryConfigurer}) и логику создания бинов.
 * <p>
 * Основные функции:
 * <ol>
 * <li>Создание бина-конфигуратора {@link StarterKafkaConsumerFactoryConfigurer}, который инкапсулирует
 * правила слияния настроек Spring Boot, {@link KafkaConnectionDetails} и свойств стартера.</li>
 * <li>Создание {@literal @Primary} фабрики {@code jsonKafkaConsumerFactory} для работы с DTO (JSON).</li>
 * <li>Создание дополнительной фабрики {@code stringKafkaConsumerFactory} для работы с "сырыми" строками.</li>
 * </ol>
 * <p>
 * Активируется только при наличии свойства {@code starter.kafka.consumer.enabled=true} и
 * только в веб-окружении типа SERVLET. Запускается {@literal @AutoConfigureBefore(KafkaAutoConfiguration.class)},
 * чтобы гарантировать приоритет наших бинов над стандартными бинами Spring Boot.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnProperty(
    prefix = "starter.kafka.consumer",
    name = "enabled",
    havingValue = "true"
)
@AutoConfigureBefore(KafkaAutoConfiguration.class)
@EnableConfigurationProperties(KafkaProperties.class)
public class KafkaConsumerFactoryAutoConfiguration extends KafkaAutoConfigurationBase {

    /**
     * Конструктор для инъекции корневых свойств стартера.
     * Вызывает конструктор базового класса для инициализации общих полей.
     *
     * @param kafkaStarterProperties Свойства стартера.
     */
    public KafkaConsumerFactoryAutoConfiguration(
        KafkaStarterProperties kafkaStarterProperties
    ) {
        super(kafkaStarterProperties);
    }

    /**
     * Создает и регистрирует бин-конфигуратор для {@link ConsumerFactory}.
     * <p>
     * Этот бин получает на вход все источники конфигурации (свойства Spring Boot, SSL-бандлы, детали подключения)
     * и предоставляет удобный API {@code .configure()} для настройки конкретных фабрик.
     *
     * @param kafkaProperties   Нативные свойства Kafka ({@code spring.kafka.*}).
     * @param connectionDetails Детали подключения (Bootstrap Servers), предоставляемые стартером.
     * @param sslBundles        Провайдер SSL-бандлов (если используются).
     * @return Готовый к использованию конфигуратор.
     */
    @Bean
    public StarterKafkaConsumerFactoryConfigurer starterKafkaConsumerFactoryConfigurer(
        KafkaProperties kafkaProperties,
        KafkaConnectionDetails connectionDetails,
        ObjectProvider<SslBundles> sslBundles
    ) {
        return new StarterKafkaConsumerFactoryConfigurer(
            kafkaProperties,
            kafkaStarterProperties,
            connectionDetails,
            sslBundles.getIfAvailable()
        );
    }

    /**
     * Создает основную ({@literal @Primary}) фабрику консьюмеров, настроенную на десериализацию JSON.
     * <p>
     * Использует {@link ErrorHandlingDeserializer} в качестве обертки над {@link JsonDeserializer}.
     * Это обеспечивает безопасность обработки сообщений: при получении некорректного JSON ("poison pill")
     * консьюмер не упадет в бесконечный цикл, а корректно обработает ошибку (вернет null и запишет
     * информацию в заголовки для {@code DefaultErrorHandler}).
     *
     * @param consumerFactoryConfigurer Наш кастомный конфигуратор.
     * @return Фабрика консьюмеров для JSON (DTO).
     */
    @Bean("jsonKafkaConsumerFactory")
    @Primary
    public ConsumerFactory<String, Object> jsonKafkaConsumerFactory(
        StarterKafkaConsumerFactoryConfigurer consumerFactoryConfigurer
    ) {
        DefaultKafkaConsumerFactory<String, Object> factory = new DefaultKafkaConsumerFactory<>(Map.of());

        Map<String, Object> jsonProperties = Map.of(
            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ErrorHandlingDeserializer.class,
            ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS,
            ensureNotNull(kafkaStarterProperties.getConsumer().getValueDeserializer()),
            JsonDeserializer.TRUSTED_PACKAGES,
            ensureNotNull(kafkaStarterProperties.getConsumer().getTrustedPackages()),
            JsonDeserializer.USE_TYPE_INFO_HEADERS, false,
            JsonDeserializer.VALUE_DEFAULT_TYPE, Object.class.getName()
        );

        consumerFactoryConfigurer.configure(factory, jsonProperties);
        return factory;
    }

    /**
     * Создает альтернативную фабрику консьюмеров, настроенную на десериализацию строк.
     * <p>
     * Предназначена для случаев, когда приложению требуется получить "сырой" payload
     * сообщения (например, для ручного парсинга, аудита или работы с XML/Text).
     * Для использования этой фабрики в {@code @KafkaListener} необходимо явно указать
     * {@code containerFactory = "stringKafkaListenerContainerFactory"}.
     *
     * @param consumerFactoryConfigurer Наш кастомный конфигуратор.
     * @return Фабрика консьюмеров для String.
     */
    @Bean("stringKafkaConsumerFactory")
    public ConsumerFactory<String, Object> stringKafkaConsumerFactory(
        StarterKafkaConsumerFactoryConfigurer consumerFactoryConfigurer
    ) {
        DefaultKafkaConsumerFactory<String, Object> factory =
            new DefaultKafkaConsumerFactory<>(Map.of());

        Map<String, Object> stringProperties = Map.of(
            ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class
        );

        consumerFactoryConfigurer.configure(factory, stringProperties);

        return factory;
    }

    /**
     * Вспомогательный метод для защиты от {@code null} при использовании {@link Map#of}.
     * <p>
     * Метод {@link Map#of} (в отличие от {@link java.util.HashMap#put}) выбрасывает
     * {@link NullPointerException}, если значение равно {@code null}.
     * Данный метод заменяет {@code null} на пустую строку или безопасный дефолт.
     * Это безопасно, так как дальнейшая логика (внутри {@code StarterKafkaConsumerFactoryConfigurer})
     * использует метод {@code addIfNotNull}, который отфильтрует пустые/некорректные значения
     * перед передачей в Kafka-клиент.
     *
     * @param value Значение свойства (может быть {@code null}).
     * @return Значение или пустая строка (никогда не {@code null}).
     */
    private Object ensureNotNull(Object value) {

        return value != null ? value : "";
    }
}
