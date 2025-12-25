package ru.astondevs.mycare.kafkastarter.autoconfigure.consumer;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.kafka.ConcurrentKafkaListenerContainerFactoryConfigurer;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.DefaultErrorHandler;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.configurer.consumer.StarterKafkaListenerContainerFactoryConfigurer;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;

/**
 * Автоконфигурация для создания контейнеров слушателей.
 * <p>
 * Создает {@link StarterKafkaListenerContainerFactoryConfigurer} и
 * две фабрики контейнеров: для JSON (Primary) и для String.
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
@AutoConfigureAfter({
    KafkaErrorHandlerAutoConfiguration.class,
    KafkaConsumerFactoryAutoConfiguration.class
})
public class KafkaListenerContainerAutoConfiguration extends KafkaAutoConfigurationBase {

    public KafkaListenerContainerAutoConfiguration(KafkaStarterProperties kafkaStarterProperties) {
        super(kafkaStarterProperties);
    }

    /**
     * Создает бин-конфигуратор.
     */
    @Bean
    public StarterKafkaListenerContainerFactoryConfigurer starterKafkaListenerContainerFactoryConfigurer(
        ConcurrentKafkaListenerContainerFactoryConfigurer bootConfigurer,
        DefaultErrorHandler starterKafkaErrorHandler
    ) {
        return new StarterKafkaListenerContainerFactoryConfigurer(
            kafkaStarterProperties,
            starterKafkaErrorHandler,
            bootConfigurer
        );
    }

    /**
     * Фабрика контейнеров для JSON (DTO). @Primary.
     */
    @Bean("kafkaListenerContainerFactory")
    @Primary
    @ConditionalOnMissingBean(name = "kafkaListenerContainerFactory")
    public ConcurrentKafkaListenerContainerFactory<String, Object> kafkaListenerContainerFactory(
        StarterKafkaListenerContainerFactoryConfigurer configurer,
        @Qualifier("jsonKafkaConsumerFactory") ConsumerFactory<String, Object> consumerFactory
    ) {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
            new ConcurrentKafkaListenerContainerFactory<>();

        configurer.configure(factory, consumerFactory);

        return factory;
    }

    /**
     * Фабрика контейнеров для String.
     */
    @Bean("stringKafkaListenerContainerFactory")
    @ConditionalOnMissingBean(name = "stringKafkaListenerContainerFactory")
    public ConcurrentKafkaListenerContainerFactory<String, Object> stringKafkaListenerContainerFactory(
        StarterKafkaListenerContainerFactoryConfigurer configurer,
        @Qualifier("stringKafkaConsumerFactory") ConsumerFactory<String, Object> stringKafkaConsumerFactory
    ) {

        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
            new ConcurrentKafkaListenerContainerFactory<>();

        configurer.configure(factory, stringKafkaConsumerFactory);

        return factory;
    }
}
