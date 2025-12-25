package ru.astondevs.mycare.kafkastarter.autoconfigure.producer;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaConnectionDetails;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.ssl.SslBundles;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import reactor.kafka.sender.SenderOptions;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.configurer.producer.StarterKafkaReactiveProducerFactoryConfigurer;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import java.util.Map;

/**
 * Автоконфигурация для реактивных Kafka-продюсеров (WebFlux).
 * <p>
 * Создает бины {@link ReactiveKafkaProducerTemplate}, используя неблокирующий драйвер `reactor-kafka`.
 * Обеспечивает полную симметрию с императивными продюсерами, предоставляя два режима:
 * Strict (надежный) и Non-Strict (быстрый).
 * <p>
 * <b>Важно:</b> Активируется только в реактивном веб-приложении и при наличии
 * класса {@link SenderOptions} в classpath.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
@ConditionalOnClass({
    SenderOptions.class,
    ReactiveKafkaProducerTemplate.class
})
@AutoConfigureBefore(name = "org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration")
@EnableConfigurationProperties(KafkaProperties.class)
public class KafkaReactiveProducerAutoConfiguration extends KafkaAutoConfigurationBase {

    /**
     * Конструктор для инициализации базовых свойств.
     *
     * @param kafkaStarterProperties Свойства стартера.
     */
    public KafkaReactiveProducerAutoConfiguration(KafkaStarterProperties kafkaStarterProperties) {
        super(kafkaStarterProperties);
    }

    /**
     * Создает конфигуратор для реактивных продюсеров.
     * <p>
     * Этот бин может быть инжектирован пользователем для создания собственных,
     * кастомных {@link SenderOptions} (например, для специфичных топиков),
     * сохраняя при этом общие настройки подключения и SSL из стартера.
     *
     * @param kafkaProperties   Нативные свойства.
     * @param connectionDetails Детали подключения.
     * @param sslBundles        SSL бандлы.
     * @return Реактивный конфигуратор.
     */
    @Bean
    @ConditionalOnMissingBean
    public StarterKafkaReactiveProducerFactoryConfigurer starterKafkaReactiveProducerFactoryConfigurer(
        KafkaProperties kafkaProperties,
        KafkaConnectionDetails connectionDetails,
        ObjectProvider<SslBundles> sslBundles
    ) {
        return new StarterKafkaReactiveProducerFactoryConfigurer(
            kafkaProperties,
            kafkaStarterProperties,
            connectionDetails,
            sslBundles.getIfAvailable()
        );
    }

    /**
     * Создает {@link SenderOptions} для "Строгого" режима.
     *
     * @param configurer Конфигуратор.
     * @return Опции отправителя (immutable).
     */
    @Bean("strictSenderOptions")
    @ConditionalOnProperty(
        prefix = "starter.kafka.strict-producer",
        name = "enabled",
        havingValue = "true"
    )
    @ConditionalOnMissingBean(name = "strictSenderOptions")
    public SenderOptions<String, Object> strictSenderOptions(
        StarterKafkaReactiveProducerFactoryConfigurer configurer
    ) {
        return configurer.configureStrict(Map.of());
    }

    /**
     * Создает {@link ReactiveKafkaProducerTemplate} для "Строгого" режима.
     * <p>
     * Это основной бин для отправки сообщений в WebFlux-сервисах, требующих гарантий доставки.
     *
     * @param strictSenderOptions Опции отправителя.
     * @return Реактивный шаблон.
     */
    @Bean("strictReactiveKafkaProducerTemplate")
    @ConditionalOnProperty(
        prefix = "starter.kafka.strict-producer",
        name = "enabled",
        havingValue = "true"
    )
    @ConditionalOnMissingBean(name = "strictReactiveKafkaProducerTemplate")
    public ReactiveKafkaProducerTemplate<String, Object> strictReactiveKafkaProducerTemplate(
        SenderOptions<String, Object> strictSenderOptions
    ) {
        return new ReactiveKafkaProducerTemplate<>(strictSenderOptions);
    }

    /**
     * Создает {@link SenderOptions} для "Нестрогого" режима.
     *
     * @param configurer Конфигуратор.
     * @return Опции отправителя.
     */
    @Bean("nonStrictSenderOptions")
    @ConditionalOnProperty(
        prefix = "starter.kafka.non-strict-producer",
        name = "enabled",
        havingValue = "true"
    )
    @ConditionalOnMissingBean(name = "nonStrictSenderOptions")
    public SenderOptions<String, Object> nonStrictSenderOptions(
        StarterKafkaReactiveProducerFactoryConfigurer configurer
    ) {
        return configurer.configureNonStrict(Map.of());
    }

    /**
     * Создает {@link ReactiveKafkaProducerTemplate} для "Нестрогого" режима.
     * <p>
     * Предназначен для отправки логов, метрик и некритичных событий в WebFlux-сервисах.
     *
     * @param nonStrictSenderOptions Опции отправителя.
     * @return Реактивный шаблон.
     */
    @Bean("nonStrictReactiveKafkaProducerTemplate")
    @ConditionalOnProperty(
        prefix = "starter.kafka.non-strict-producer",
        name = "enabled",
        havingValue = "true"
    )
    @ConditionalOnMissingBean(name = "nonStrictReactiveKafkaProducerTemplate")
    public ReactiveKafkaProducerTemplate<String, Object> nonStrictReactiveKafkaProducerTemplate(
        SenderOptions<String, Object> nonStrictSenderOptions
    ) {
        return new ReactiveKafkaProducerTemplate<>(nonStrictSenderOptions);
    }
}
