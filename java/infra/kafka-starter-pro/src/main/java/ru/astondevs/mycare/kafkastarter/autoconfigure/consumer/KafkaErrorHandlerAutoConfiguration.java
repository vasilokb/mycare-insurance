package ru.astondevs.mycare.kafkastarter.autoconfigure.consumer;

import io.micrometer.tracing.Tracer;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.kafka.KafkaAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.listener.MessageListenerContainer;
import org.springframework.lang.NonNull;
import org.springframework.util.backoff.BackOff;
import org.springframework.util.backoff.ExponentialBackOff;
import org.springframework.util.backoff.FixedBackOff;
import ru.astondevs.mycare.kafkastarter.autoconfigure.KafkaAutoConfigurationBase;
import ru.astondevs.mycare.kafkastarter.autoconfigure.producer.KafkaNonStrictProducerAutoConfiguration;
import ru.astondevs.mycare.kafkastarter.autoconfigure.producer.KafkaStrictProducerAutoConfiguration;
import ru.astondevs.mycare.kafkastarter.processor.KafkaErrorProcessor;
import ru.astondevs.mycare.kafkastarter.properties.KafkaStarterProperties;
import ru.astondevs.mycare.kafkastarter.properties.consumer.ConsumerProperties;
import ru.astondevs.mycare.kafkastarter.util.JitteryExponentialBackOff;

/**
 * Автоконфигурация, отвечающая за создание инфраструктуры обработки ошибок для Kafka-консьюмеров.
 * <p>
 * Создает бины {@link KafkaErrorProcessor}, {@link BackOff} и универсальный {@link DefaultErrorHandler},
 * который подходит как для обычных, так и для пакетных листенеров в Spring Kafka 3+.
 * <p>
 * Эта конфигурация гарантированно запускается {@literal @AutoConfigureAfter}
 * бинов Продюсеров ({@link KafkaStrictProducerAutoConfiguration},
 * {@link KafkaNonStrictProducerAutoConfiguration}), чтобы {@link DeadLetterPublishingRecoverer}
 * мог безопасно получить бин {@link KafkaOperations} для отправки сообщений в DLT.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@AutoConfiguration
@AutoConfigureBefore(KafkaAutoConfiguration.class)
@AutoConfigureAfter({
    KafkaStrictProducerAutoConfiguration.class,
    KafkaNonStrictProducerAutoConfiguration.class
})
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnProperty(
    prefix = "starter.kafka.consumer",
    name = "enabled",
    havingValue = "true"
)
public class KafkaErrorHandlerAutoConfiguration extends KafkaAutoConfigurationBase {

    /**
     * Конструктор для инъекции корневых свойств.
     * @param kafkaStarterProperties Корневой бин конфигурации.
     */
    public KafkaErrorHandlerAutoConfiguration(KafkaStarterProperties kafkaStarterProperties) {
        super(kafkaStarterProperties);
    }

    /**
     * Создает бин {@link KafkaErrorProcessor}, инкапсулирующий всю логику наблюдаемости
     * (логирование, метрики, трассировка) при ошибках в консьюмере.
     *
     * @param tracerProvider Провайдер для опционального получения бина {@link Tracer}.
     * @return Экземпляр {@link KafkaErrorProcessor}.
     */
    @Bean
    public KafkaErrorProcessor kafkaErrorProcessor(ObjectProvider<Tracer> tracerProvider) {

        return new KafkaErrorProcessor(tracerProvider.getIfAvailable());
    }

    /**
     * Создает бин стратегии задержек (BackOff) на основе конфигурации.
     * Этот бин используется обработчиком ошибок для пауз между ретраями.
     * <p>
     * Поддерживает типы 'fixed' и 'exponential', а также 'jitter' (джиттер)
     * для 'exponential' типа.
     *
     * @return Сконфигурированный бин {@link BackOff}.
     */
    @Bean
    public BackOff kafkaConsumerBackOff() {

        ConsumerProperties.Dlt dltSettings =
            kafkaStarterProperties.getConsumer().getDlt();

        if ("exponential".equalsIgnoreCase(dltSettings.getBackoffType())) {

            if (dltSettings.isJitterEnabled()) {
                JitteryExponentialBackOff backOff = new JitteryExponentialBackOff(
                    dltSettings.getInitialInterval(),
                    dltSettings.getMultiplier(),
                    dltSettings.getJitterFactor());
                backOff.setMaxInterval(dltSettings.getMaxInterval());

                return backOff;
            }

            ExponentialBackOff backOff = new ExponentialBackOff(
                dltSettings.getInitialInterval(), dltSettings.getMultiplier()
            );
            backOff.setMaxInterval(dltSettings.getMaxInterval());

            return backOff;
        }
        return new FixedBackOff(dltSettings.getInitialInterval(), dltSettings.getMaxAttempts());
    }

    /**
     * Создает и настраивает основной бин обработчика ошибок {@link DefaultErrorHandler}.
     * <p>
     * <b>Архитектурные решения:</b>
     * <ol>
     * <li>Инжектирует {@code Map<String, KafkaOperations...>}
     * (все доступные Продюсеры) и выбирает первый попавшийся.
     * Это решает проблему `NPE` при запуске, если Продюсеры отключены
     * ({@code recoverer} будет {@code null}) или если их несколько
     * (проблема неоднозначности).</li>
     * <li><b>Гибкое именование DLT:</b> Использует свойство
     * {@code topicNameTemplate} для динамического формирования имени DLT-топика.</li>
     * <li><b>Отказоустойчивость партиций:</b> При отправке в DLT возвращает
     * {@code new TopicPartition(..., -1)}, что заставляет Продюсер
     * самому выбирать партицию в DLT-топике. Это предотвращает
     * {@code UnknownTopicOrPartitionException}, если у DLT-топика
     * меньше партиций, чем у основного.</li>
     * </ol>
     *
     * @param kafkaTemplates Карта всех доступных бинов {@link KafkaOperations}.
     * @param errorProcessor Централизованный обработчик для логики наблюдаемости.
     * @param kafkaConsumerBackOff Сконфигурированный BackOff.
     * @return Сконфигурированный экземпляр {@link DefaultErrorHandler}.
     */
    @Bean
    public DefaultErrorHandler kafkaErrorHandler(
        Map<String, KafkaOperations<?, ?>> kafkaTemplates,
        KafkaErrorProcessor errorProcessor,
        BackOff kafkaConsumerBackOff
    ) {
        ConsumerProperties.Dlt dltSettings =
            kafkaStarterProperties.getConsumer().getDlt();

        KafkaOperations<?, ?> firstAvailableTemplate = kafkaTemplates.values().stream()
            .findFirst()
            .orElse(null);

        DeadLetterPublishingRecoverer recoverer = null;

        if (firstAvailableTemplate != null) {

            BiFunction<ConsumerRecord<?, ?>, Exception, TopicPartition> dltNamer =
                (consumerRecord, exception) -> {

                    String template = (dltSettings.getTopicNameTemplate() != null)
                        ? dltSettings.getTopicNameTemplate()
                        : "#{topic}.#{groupId}#{suffix}";

                    String groupId = (kafkaStarterProperties.getConsumer().getGroupId() != null)
                        ? kafkaStarterProperties.getConsumer().getGroupId()
                        : "unknown-group";

                    String suffix = (dltSettings.getTopicSuffix() != null)
                        ? dltSettings.getTopicSuffix()
                        : ".DLT";

                    String newTopicName = template
                        .replace("#{topic}", consumerRecord.topic())
                        .replace("#{groupId}", groupId)
                        .replace("#{suffix}", suffix);

                    return new TopicPartition(newTopicName, -1);
                };

            recoverer = new DeadLetterPublishingRecoverer(
                firstAvailableTemplate,
                dltNamer
            );
        }

        DefaultErrorHandler errorHandler =
            new StarterDefaultErrorHandler(errorProcessor, recoverer, kafkaConsumerBackOff);

        dltSettings
            .getNonRetryableExceptions()
            .forEach(errorHandler::addNotRetryableExceptions);

        return errorHandler;
    }

    /**
     * Кастомная реализация {@link DefaultErrorHandler}, расширяющая
     * стандартное поведение для добавления слоя наблюдаемости (observability).
     * <p>
     * Основная задача — перехватить финальную ошибку (после всех ретраев)
     * и передать ее в {@link KafkaErrorProcessor} для логирования, метрик
     * и трассировки, перед тем, как делегировать отправку в DLT
     * родительскому классу.
     *
     * @author Ivan Sergienko
     * @since 1.0.0
     */
    public static class StarterDefaultErrorHandler extends DefaultErrorHandler {

        /**
         * Централизованный процессор для логики наблюдаемости.
         */
        private final KafkaErrorProcessor errorProcessor;

        /**
         * Конструктор, который корректно принимает {@code null} {@link DeadLetterPublishingRecoverer},
         * если DLT-функционал не требуется (например, не включен ни один Продюсер).
         *
         * @param errorProcessor Централизованный обработчик (логи, метрики, трейсинг).
         * @param recoverer      Механизм DLT (может быть {@code null}).
         * @param backOff        Механизм ретраев.
         */
        public StarterDefaultErrorHandler(
            KafkaErrorProcessor errorProcessor,
            DeadLetterPublishingRecoverer recoverer,
            BackOff backOff
        ) {
            super(recoverer, backOff);
            this.errorProcessor = errorProcessor;
        }

        /**
         * Переопределенный метод, вызываемый, когда ретраи исчерпаны
         * (или если ошибка не-повторяемая).
         * <p>
         * Вызывает {@link KafkaErrorProcessor#process(Throwable, ConsumerRecord, Consumer)}
         * для обеспечения наблюдаемости, а затем делегирует родительскому классу
         * для выполнения DLT-логики (если {@code recoverer} был предоставлен).
         *
         * @param thrownException финальное исключение.
         * @param records         список записей, которые не удалось обработать.
         * @param consumer        экземпляр "сырого" Kafka-консьюмера.
         * @param container       контейнер Spring Kafka, управляющий листенером.
         */
        @Override
        public void handleRemaining(
            @NonNull Exception thrownException,
            @NonNull List<ConsumerRecord<?, ?>> records,
            @NonNull Consumer<?, ?> consumer,
            @NonNull MessageListenerContainer container
        ) {
            ConsumerRecord<?, ?> recordForContext = records.isEmpty() ? null : records.get(0);

            errorProcessor.process(thrownException, recordForContext, consumer);

            super.handleRemaining(thrownException, records, consumer, container);
        }
    }
}
