package ru.astondevs.mycare.config.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.lang.NonNull;
import ru.astondevs.mycare.config.kafka.filter.IdempotentRecordFilter;
import ru.astondevs.mycare.repository.NotificationTaskRepository;
import org.springframework.kafka.listener.adapter.RecordFilterStrategy;

/**
 * Конфигурация для потребителей (consumers) Kafka.
 * <p>
 * Отвечает за создание фильтра идемпотентности и его внедрение
 * в стандартную фабрику {@code kafkaListenerContainerFactory}
 * с использованием {@link BeanPostProcessor}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Configuration
public class KafkaConsumerConfiguration {

    /**
     * Создает бин {@link IdempotentRecordFilter}.
     * <p>
     * Этот фильтр будет использоваться {@code BeanPostProcessor}
     * для внедрения в фабрику Kafka-контейнеров.
     *
     * @param taskRepository Репозиторий для проверки дубликатов.
     * @param objectMapper   Маппер для парсинга JSON payload.
     * @return Экземпляр фильтра идемпотентности.
     */
    @Bean
    public IdempotentRecordFilter idempotentRecordFilter(
        NotificationTaskRepository taskRepository,
        ObjectMapper objectMapper
    ) {
        return new IdempotentRecordFilter(taskRepository, objectMapper);
    }

    /**
     * Создает {@link BeanPostProcessor} для кастомизации
     * {@code kafkaListenerContainerFactory}.
     * <p>
     * <b>Архитектурное решение:</b>
     * Мы используем {@code BeanPostProcessor} для модификации
     * стандартной фабрики, вместо создания новой.
     * Это позволяет нам сохранить все автоконфигурации Spring Boot
     * (properties, error handlers, etc.) и добавить
     * к ним нашу кастомную {@link RecordFilterStrategy}.
     * <p>
     * <b>Важно:</b> {@link ObjectProvider} используется для "ленивой"
     * инъекции фильтра, чтобы избежать проблем циклической
     * зависимости при старте контекста.
     *
     * @param idempotentRecordFilterProvider "Ленивый" провайдер для
     * бина фильтра.
     * @return {@link BeanPostProcessor}, который применит фильтр.
     */
    @Bean
    public static BeanPostProcessor idempotentFilterBeanPostProcessor(
        ObjectProvider<IdempotentRecordFilter> idempotentRecordFilterProvider
    ) {
        return new BeanPostProcessor() {

            @Override
            public Object postProcessAfterInitialization(
                @NonNull Object bean,
                @NonNull String beanName) throws BeansException {

                if (beanName.equals("kafkaListenerContainerFactory") &&
                    bean instanceof ConcurrentKafkaListenerContainerFactory<?, ?> factory) {

                    IdempotentRecordFilter filter = idempotentRecordFilterProvider.getIfAvailable();

                    if (filter != null) {
                        factory.setRecordFilterStrategy(filter);
                        factory.setAckDiscarded(true);
                    }
                }
                return bean;
            }
        };
    }
}
