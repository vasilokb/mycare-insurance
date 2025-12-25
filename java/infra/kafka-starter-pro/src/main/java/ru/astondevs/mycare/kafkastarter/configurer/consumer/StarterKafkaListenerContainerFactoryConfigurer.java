package ru.astondevs.mycare.kafkastarter.configurer.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.kafka.ConcurrentKafkaListenerContainerFactoryConfigurer;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.listener.DefaultErrorHandler;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;

/**
 * Конфигуратор для {@link ConcurrentKafkaListenerContainerFactory}.
 * <p>
 * Оборачивает стандартный {@link ConcurrentKafkaListenerContainerFactoryConfigurer}
 * для применения базовых настроек Spring Boot, а затем накладывает
 * специфичные для стартера "best practices":
 * <ul>
 * <li>Подключение {@link DefaultErrorHandler} (с DLT и метриками).</li>
 * <li>Установка Batch-режима.</li>
 * <li>Настройка Concurrency.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class StarterKafkaListenerContainerFactoryConfigurer {

    /**
     * Свойства стартера, откуда берется настройка concurrency.
     */
    private final KafkaStarterProperties starterProperties;

    /**
     * Обработчик ошибок, сконфигурированный стартером.
     * <p>
     * В Runtime это будет экземпляр {@code StarterDefaultErrorHandler},
     * который расширяет стандартный класс и добавляет логику
     * наблюдаемости (KafkaErrorProcessor) и DLT.
     */
    private final DefaultErrorHandler starterKafkaErrorHandler;


    /**
     * Нативный конфигуратор Spring Boot, применяющий базовые настройки (валидаторы, конвертеры).
     */
    private final ConcurrentKafkaListenerContainerFactoryConfigurer bootConfigurer;

    /**
     * Настраивает фабрику контейнеров.
     * <p>
     * Использует {@code @SuppressWarnings("unchecked")}, так как конфигуратор Spring Boot
     * требует строго {@code <Object, Object>}, но мы работаем с типизированными фабриками.
     * Из-за стирания типов в Java это безопасно.
     *
     * @param factory Фабрика контейнеров, которую нужно настроить.
     * @param <K>     Тип ключа.
     * @param <V>     Тип значения.
     */
    @SuppressWarnings("unchecked")
    public <K, V> void configure(
        ConcurrentKafkaListenerContainerFactory<K, V> factory,
        ConsumerFactory<K, V> consumerFactory
    ) {
        bootConfigurer.configure(
            (ConcurrentKafkaListenerContainerFactory<Object, Object>) (Object) factory,
            (ConsumerFactory<Object, Object>) (Object) consumerFactory
        );

        factory.setCommonErrorHandler(starterKafkaErrorHandler);
        factory.setConcurrency(starterProperties.getConsumer().getConcurrency());
        factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.BATCH);
        factory.setBatchListener(true);
    }
}
