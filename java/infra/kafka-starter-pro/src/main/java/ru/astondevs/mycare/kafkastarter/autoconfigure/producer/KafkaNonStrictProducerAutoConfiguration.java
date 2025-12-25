package ru.astondevs.mycare.kafkastarter.autoconfigure.producer;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.configurer.producer.StarterKafkaProducerFactoryConfigurer;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import java.util.Map;

/**
 * Автоконфигурация для создания "нестрогого" (Non-Strict) Kafka-продюсера.
 * <p>
 * Этот класс отвечает за создание инфраструктуры для отправки сообщений с
 * акцентом на <b>высокую пропускную способность</b> (High Throughput).
 * <p>
 * <b>Ключевые особенности конфигурации:</b>
 * <ul>
 * <li><b>Batching & Compression:</b> Настроен на агрегацию сообщений в батчи и их сжатие
 * (snappy) для снижения сетевой нагрузки.</li>
 * <li><b>Acks=1:</b> Жертвует строгими гарантиями доставки ради скорости (подтверждение только от лидера).</li>
 * <li><b>Configurer Pattern:</b> Использует {@link StarterKafkaProducerFactoryConfigurer} для
 * гибкой настройки фабрики, объединяя нативные свойства Spring Boot и наши кастомные настройки.</li>
 * </ul>
 * <p>
 * Активируется свойством {@code starter.kafka.non-strict-producer.enabled=true}.
 * Запускается {@literal @AutoConfigureBefore(KafkaAutoConfiguration.class)}, чтобы
 * перехватить создание бинов до срабатывания стандартной автоконфигурации Spring.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@AutoConfigureBefore(KafkaAutoConfiguration.class)
@ConditionalOnProperty(
    prefix = "starter.kafka.non-strict-producer",
    name = "enabled",
    havingValue = "true"
)
@EnableConfigurationProperties(KafkaProperties.class)
public class KafkaNonStrictProducerAutoConfiguration extends KafkaAutoConfigurationBase {

    /**
     * Конструктор для инъекции корневых свойств стартера.
     * Вызывает конструктор базового класса для инициализации общих полей.
     *
     * @param kafkaStarterProperties Свойства стартера.
     */
    public KafkaNonStrictProducerAutoConfiguration(KafkaStarterProperties kafkaStarterProperties) {
        super(kafkaStarterProperties);
    }

    /**
     * Создает (или переиспользует) бин-конфигуратор для Продюсеров.
     * <p>
     * Этот бин инкапсулирует логику слияния настроек (Spring Boot + ConnectionDetails + Starter).
     * Помечен как {@literal @ConditionalOnMissingBean}, так как он может быть уже создан
     * в {@code KafkaStrictProducerAutoConfiguration}, если включены оба режима.
     *
     * @param kafkaProperties   Нативные свойства Kafka ({@code spring.kafka.*}).
     * @param connectionDetails Детали подключения (Bootstrap Servers).
     * @param sslBundles        Провайдер SSL-бандлов (если используются).
     * @return Настроенный конфигуратор.
     */
    @Bean
    @ConditionalOnMissingBean
    public StarterKafkaProducerFactoryConfigurer starterKafkaProducerFactoryConfigurer(
        KafkaProperties kafkaProperties,
        KafkaConnectionDetails connectionDetails,
        ObjectProvider<SslBundles> sslBundles
    ) {
        return new StarterKafkaProducerFactoryConfigurer(
            kafkaProperties,
            kafkaStarterProperties,
            connectionDetails,
            sslBundles.getIfAvailable()
        );
    }

    /**
     * Создает фабрику продюсеров, настроенную через конфигуратор (режим Non-Strict).
     * <p>
     * Применяет метод {@code configureNonStrict}, который устанавливает параметры
     * оптимизации производительности (linger.ms, batch.size, compression).
     *
     * @param producerFactoryConfigurer Конфигуратор продюсеров.
     * @return Фабрика "нестрогих" продюсеров.
     */
    @Bean("nonStrictProducerFactory")
    public ProducerFactory<String, Object> nonStrictProducerFactory(
        StarterKafkaProducerFactoryConfigurer producerFactoryConfigurer
    ) {
        DefaultKafkaProducerFactory<String, Object> factory =
            new DefaultKafkaProducerFactory<>(Map.of());

        producerFactoryConfigurer.configureNonStrict(factory, Map.of());

        return factory;
    }

    /**
     * Создает {@link KafkaTemplate} для "нестрогой" отправки сообщений.
     * <p>
     * Этот бин предназначен для инъекции в сервисы, отправляющие логи, аудит
     * или метрики, где допустима редкая потеря сообщений ради производительности.
     *
     * @param nonStrictProducerFactory Фабрика продюсеров.
     * @return Шаблон для отправки сообщений.
     */
    @Bean("nonStrictKafkaTemplate")
    @ConditionalOnMissingBean(name = "nonStrictKafkaTemplate")
    public KafkaTemplate<String, Object> nonStrictKafkaTemplate(
        ProducerFactory<String, Object> nonStrictProducerFactory
    ) {
        return new KafkaTemplate<>(nonStrictProducerFactory);
    }
}
