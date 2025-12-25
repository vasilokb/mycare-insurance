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
import org.springframework.kafka.transaction.KafkaTransactionManager;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.configurer.producer.StarterKafkaProducerFactoryConfigurer;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import java.util.Map;

/**
 * Автоконфигурация для создания "строгого" (Strict) Kafka-продюсера.
 * <p>
 * Этот класс отвечает за создание инфраструктуры отправки сообщений с максимальными
 * гарантиями надежности ("exactly-once" семантика).
 * <p>
 * <b>Ключевые особенности конфигурации:</b>
 * <ul>
 * <li><b>Idempotence:</b> Гарантирует, что сообщения не будут дублироваться в брокере при сетевых сбоях.</li>
 * <li><b>Acks=all:</b> Требует подтверждения записи от всех синхронизированных реплик (ISR).</li>
 * <li><b>Transaction Support:</b> Опционально создает {@link KafkaTransactionManager} для атомарной
 * записи в Kafka (если задан {@code transaction-id-prefix}).</li>
 * <li><b>Configurer Pattern:</b> Использует {@link StarterKafkaProducerFactoryConfigurer} для
 * гибкой настройки фабрики, объединяя нативные свойства Spring Boot и наши кастомные настройки.</li>
 * </ul>
 * <p>
 * Активируется свойством {@code starter.kafka.strict-producer.enabled=true}.
 * Запускается {@literal @AutoConfigureBefore(KafkaAutoConfiguration.class)}, чтобы
 * перехватить создание бинов до срабатывания стандартной автоконфигурации Spring.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@AutoConfigureBefore(KafkaAutoConfiguration.class)
@ConditionalOnProperty(
    prefix = "starter.kafka.strict-producer",
    name = "enabled",
    havingValue = "true"
)
@EnableConfigurationProperties(KafkaProperties.class)
public class KafkaStrictProducerAutoConfiguration extends KafkaAutoConfigurationBase {

    /**
     * Конструктор для инъекции корневых свойств стартера.
     * Вызывает конструктор базового класса для инициализации общих полей.
     *
     * @param kafkaStarterProperties Свойства стартера.
     */
    public KafkaStrictProducerAutoConfiguration(KafkaStarterProperties kafkaStarterProperties) {
        super(kafkaStarterProperties);
    }

    /**
     * Создает (или переиспользует) бин-конфигуратор для Продюсеров.
     * <p>
     * Этот бин инкапсулирует логику слияния настроек (Spring Boot + ConnectionDetails + Starter).
     * Помечен как {@literal @ConditionalOnMissingBean}, так как он может быть уже создан
     * в {@code KafkaNonStrictProducerAutoConfiguration}, если включены оба режима.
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
     * Создает фабрику продюсеров, настроенную через конфигуратор (режим Strict).
     * <p>
     * Применяет метод {@code configureStrict}, который устанавливает параметры
     * надежности (acks=all, idempotence=true) и, при необходимости,
     * настраивает {@code transactionIdPrefix} для поддержки транзакций.
     *
     * @param producerFactoryConfigurer Конфигуратор продюсеров.
     * @return Фабрика "строгих" продюсеров.
     */
    @Bean("strictProducerFactory")
    public ProducerFactory<String, Object> strictProducerFactory(
        StarterKafkaProducerFactoryConfigurer producerFactoryConfigurer
    ) {
        DefaultKafkaProducerFactory<String, Object> factory =
            new DefaultKafkaProducerFactory<>(Map.of());

        producerFactoryConfigurer.configureStrict(factory, Map.of());

        return factory;
    }

    /**
     * Создает {@link KafkaTemplate} для "строгой" отправки сообщений.
     * <p>
     * Этот бин предназначен для инъекции в сервисы, выполняющие критически важные
     * бизнес-операции, где потеря или дублирование сообщений недопустимы.
     *
     * @param strictProducerFactory Фабрика продюсеров.
     * @return Шаблон для отправки сообщений.
     */
    @Bean("strictKafkaTemplate")
    @ConditionalOnMissingBean(name = "strictKafkaTemplate")
    public KafkaTemplate<String, Object> strictKafkaTemplate(
        ProducerFactory<String, Object> strictProducerFactory
    ) {
        return new KafkaTemplate<>(strictProducerFactory);
    }

    /**
     * Создает менеджер транзакций Kafka, если задан {@code transaction-id-prefix}.
     * <p>
     * Этот бин необходим для использования аннотации {@literal @Transactional} с Kafka,
     * а также для реализации паттерна "Chained Transaction" (БД + Kafka).
     *
     * @param strictProducerFactory Фабрика продюсеров, которая будет управлять транзакциями.
     * @return Менеджер транзакций Kafka.
     */
    @Bean("kafkaTransactionManager")
    @ConditionalOnProperty(
        prefix = "starter.kafka.strict-producer",
        name = "transaction-id-prefix"
    )
    public KafkaTransactionManager<String, Object> kafkaTransactionManager(
        ProducerFactory<String, Object> strictProducerFactory
    ) {
        return new KafkaTransactionManager<>(strictProducerFactory);
    }
}
