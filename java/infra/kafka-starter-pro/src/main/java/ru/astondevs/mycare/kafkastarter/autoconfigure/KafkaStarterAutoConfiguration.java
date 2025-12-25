package ru.astondevs.mycare.kafkastarter.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;

/**
 * Основная автоконфигурация, активирующая иерархию свойств для Kafka-стартера.
 * <p>
 * Этот класс не создает никаких бинов напрямую. Его единственная и ключевая роль —
 * зарегистрировать {@link KafkaStarterProperties} как бин конфигурационных свойств
 * с помощью аннотации {@link EnableConfigurationProperties}.
 * <p>
 * Это позволяет всем остальным автоконфигурациям в стартере инжектить
 * {@link KafkaStarterProperties} и получать доступ к централизованным настройкам.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@EnableConfigurationProperties(KafkaStarterProperties.class)
public class KafkaStarterAutoConfiguration {}
