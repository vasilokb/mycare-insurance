package ru.astondevs.mycare.kafkastarter.autoconfigure;

import org.apache.kafka.clients.CommonClientConfigs;
import org.apache.kafka.common.config.SslConfigs;
import org.springframework.util.StringUtils;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.kafkastarter.properties.common.SslProperties;
import java.util.HashMap;
import java.util.Map;

/**
 * Абстрактный базовый класс для всех автоконфигураций Kafka в рамках стартера.
 * <p>
 * Основная цель этого класса — централизация общей логики и зависимостей.
 * Он предоставляет наследникам доступ
 * к основным свойствам стартера и содержит вспомогательные методы, такие как
 * {@link #buildSslConfig()}, для сборки общих блоков конфигурации.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public abstract class KafkaAutoConfigurationBase {

    /**
     * Содержит все десериализованные и провалидированные свойства из application.yml.
     * <p>
     * <b>Примечание:</b> Это поле может быть {@code null} в конфигурациях,
     * которые используют {@link org.springframework.boot.context.properties.bind.Binder}
     * для "ленивого" связывания свойств, чтобы разорвать циклы зависимостей при старте.
     */
    protected final KafkaStarterProperties kafkaStarterProperties;

    /**
     * Базовый конструктор, который должны вызывать все классы-наследники.
     *
     * @param kafkaStarterProperties бин, содержащий всю конфигурацию стартера (может быть {@code null}).
     */
    protected KafkaAutoConfigurationBase(KafkaStarterProperties kafkaStarterProperties) {
        this.kafkaStarterProperties = kafkaStarterProperties;
    }

    /**
     * Безопасный вспомогательный метод для сборки SSL-конфигурации.
     * <p>
     * Используется конфигурациями, которые получают свойства через
     * {@link org.springframework.boot.context.properties.bind.Binder}.
     * Он принимает объект свойств как параметр и не полагается на поле класса.
     * <p>
     * Метод кладет в карту только те значения,
     * которые не равны {@code null}, чтобы предотвратить {@link NullPointerException}
     * в конструкторе клиента Kafka.
     * @return Карта ({@code Map<String, Object>}) с SSL-конфигурацией.
     */
    protected Map<String, Object> buildSslConfig() {

        Map<String, Object> kafkaSslConfig = new HashMap<>();

        SslProperties sslSettings = kafkaStarterProperties.getCommonProperties().getSsl();

        if (!StringUtils.hasText(sslSettings.getProtocol())) {
            return kafkaSslConfig;
        }
        kafkaSslConfig.put(CommonClientConfigs.SECURITY_PROTOCOL_CONFIG, sslSettings.getProtocol());

        if (StringUtils.hasText(sslSettings.getEndpointIdentificationAlgorithm())) {
            kafkaSslConfig.put(
                SslConfigs.SSL_ENDPOINT_IDENTIFICATION_ALGORITHM_CONFIG,
                sslSettings.getEndpointIdentificationAlgorithm()
            );
        }
        if (StringUtils.hasText(sslSettings.getEnabledProtocols())) {
            kafkaSslConfig.put(
                SslConfigs.SSL_ENABLED_PROTOCOLS_CONFIG,
                sslSettings.getEnabledProtocols()
            );
        }

        if (StringUtils.hasText(sslSettings.getTruststoreLocation())) {
            kafkaSslConfig.put(
                SslConfigs.SSL_TRUSTSTORE_LOCATION_CONFIG,
                sslSettings.getTruststoreLocation()
            );

            if (sslSettings.getTruststorePassword() != null) {
                kafkaSslConfig.put(
                    SslConfigs.SSL_TRUSTSTORE_PASSWORD_CONFIG,
                    sslSettings.getTruststorePassword()
                );
            }
            if (sslSettings.getTruststoreType() != null) {
                kafkaSslConfig.put(
                    SslConfigs.SSL_TRUSTSTORE_TYPE_CONFIG,
                    sslSettings.getTruststoreType()
                );
            }
        }

        if (StringUtils.hasText(sslSettings.getKeystoreLocation())) {
            kafkaSslConfig.put(
                SslConfigs.SSL_KEYSTORE_LOCATION_CONFIG,
                sslSettings.getKeystoreLocation()
            );

            if (sslSettings.getKeystorePassword() != null) {
                kafkaSslConfig.put(
                    SslConfigs.SSL_KEYSTORE_PASSWORD_CONFIG,
                    sslSettings.getKeystorePassword()
                );
            }
            if (sslSettings.getKeyPassword() != null) {
                kafkaSslConfig.put(
                    SslConfigs.SSL_KEY_PASSWORD_CONFIG,
                    sslSettings.getKeyPassword()
                );
            }
            if (sslSettings.getKeystoreType() != null) {
                kafkaSslConfig.put(
                    SslConfigs.SSL_KEYSTORE_TYPE_CONFIG,
                    sslSettings.getKeystoreType()
                );
            }
        }
        return kafkaSslConfig;
    }
}
