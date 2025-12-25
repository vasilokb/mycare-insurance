package ru.astondevs.mycare.kafka.config;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.TopicPartition;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.kafka.service.DefaultKafkaSender;
import ru.astondevs.mycare.kafka.service.KafkaSender;

/**
 * Конфигурационный класс для настройки Kafka.
 * <p>
 * Конфигурационный класс предоставляет бины для фабрик ProducerFactory, ConsumerFactory, а также
 * KafkaTemplate для отправки сообщений в топик и фабрику слушателей
 * ConcurrentKafkaListenerContainerFactory.
 * </p>
 *
 * @author Mikhail Snikhovskii
 */
@Getter
@RequiredArgsConstructor
@EnableKafka
@Slf4j
@Configuration
@EnableConfigurationProperties({KafkaProperties.class})
@ConditionalOnClass({KafkaTemplate.class})
public class KafkaConfiguration {

    private final KafkaProperties properties;

    /**
     * Создает и настраивает {@link ConcurrentKafkaListenerContainerFactory} для создания контейнера
     * слушателей.
     *
     * @param consumerFactory фабрика потребителей Kafka, используемая для создания контейнеров
     *                        слушателей
     * @return настроенная фабрика контейнеров слушателей Kafka
     */
    @Bean
    @ConditionalOnMissingBean(name = "containerFactory")
    public ConcurrentKafkaListenerContainerFactory<String, String>
    containerFactory(ConsumerFactory<String, String> consumerFactory,
        ObjectProvider<DefaultErrorHandler> defaultErrorHandler) {
        ConcurrentKafkaListenerContainerFactory<String, String> factory
            = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        DefaultErrorHandler errorHandler = defaultErrorHandler.getIfAvailable();
        Optional.ofNullable(errorHandler).ifPresent(factory::setCommonErrorHandler);
        return factory;
    }

    /**
     * Создает бин с реализованным методом отправки сообщений в Кафка. Сообщения должны
     * реализовывать интерфейс {@link KafkaMessageDto}
     *
     * @param kafkaTemplate класс для отправки сообщений в Kafka
     * @return KafkaSender объект для отправки сообщений
     */
    @Bean
    @ConditionalOnMissingBean
    public KafkaSender kafkaSender(KafkaTemplate<String, KafkaMessageDto> kafkaTemplate) {
        return new DefaultKafkaSender(kafkaTemplate);
    }

    /**
     * Создание и настройка {@link DefaultErrorHandler} для обработки исключений всего контейнера
     * слушателей. Указываем исключения при которых не происходят дальнейшие попытки прочитать
     * сообщение. Не успешно прочитанные сообщения отправляются в DLQ
     * {@link DeadLetterPublishingRecoverer} топик. Количество попыток указывается в проперти
     * my-care.kafka.error-handling.max-attempts, по умолчанию 3 Интервал указывается в проперти
     * my-care.kafka.error-handling.interval, по умолчанию 3000 мс
     *
     * @param kafkaTemplate класс для отправки  неудачных сообщений в топик DLQ
     * @return DefaultErrorHandler стандартный обработчик ошибок
     */
    @Bean
    @ConditionalOnProperty(name = "my-care.kafka.error-handling.enable")
    @ConditionalOnMissingBean
    public DefaultErrorHandler defaultErrorHandler(KafkaTemplate<String, Object> kafkaTemplate) {
        DeadLetterPublishingRecoverer recover = createDeadLetterPublishingRecoverer(kafkaTemplate);
        long interval = properties.getErrorHandling().getInterval();
        int maxAttempts = properties.getErrorHandling().getMaxAttempts();
        DefaultErrorHandler errorHandler = new DefaultErrorHandler(recover,
            new FixedBackOff(interval, maxAttempts));
        List<Class<? extends Exception>> notRetryableExceptions = properties.getErrorHandling()
            .getNotRetryableExceptions();
        if (Objects.nonNull(notRetryableExceptions) && !notRetryableExceptions.isEmpty()) {
            errorHandler.
                addNotRetryableExceptions(
                    notRetryableExceptions.toArray(new Class[notRetryableExceptions.size()]));
        }
        List<Class<? extends Exception>> retryableExceptions = properties.getErrorHandling()
            .getRetryableExceptions();
        if (Objects.nonNull(retryableExceptions) && !retryableExceptions.isEmpty()) {
            errorHandler.
                addRetryableExceptions(
                    retryableExceptions.toArray(new Class[retryableExceptions.size()]));
        }
        return errorHandler;
    }

    /**
     * Создание и настройка {@link DeadLetterPublishingRecoverer} для отправки не успешно
     * обработанных сообщений получателям в очередь мертвых сообщений. Логируем ошибки и указываем
     * кастомный топик DLQ
     *
     * @param kafkaTemplate класс для отправки сообщений.
     * @return DeadLetterPublishingRecoverer обработчик для отправки в dlq
     */
    private DeadLetterPublishingRecoverer createDeadLetterPublishingRecoverer(
        KafkaTemplate<String, Object> kafkaTemplate) {
        return new DeadLetterPublishingRecoverer(kafkaTemplate,
            (cr, e) -> {
                log.error("Error processing the message consumer - {}", e.getMessage());
                return new TopicPartition(
                    properties.getErrorHandling().getDeadLetterQueue().getTopicName(),
                    properties.getErrorHandling().getDeadLetterQueue().getPartition());
            });
    }

}
