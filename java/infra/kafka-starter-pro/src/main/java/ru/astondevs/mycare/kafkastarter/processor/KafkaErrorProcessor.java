package ru.astondevs.mycare.kafkastarter.processor;

import io.micrometer.core.instrument.Metrics;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Централизованный обработчик ошибок Kafka-консьюмера.
 * <p>
 * Инкапсулирует всю логику наблюдаемости (observability) при возникновении исключений:
 * <ul>
 * <li>Обогащение спанов распределенной трассировки.</li>
 * <li>Запись структурированных логов с Kafka-контекстом.</li>
 * <li>Инкремент кастомных метрик ошибок.</li>
 * </ul>
 * Этот класс является переиспользуемым компонентом как для императивной, так и для
 * реактивной модели потребления сообщений.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@RequiredArgsConstructor
public class KafkaErrorProcessor {

    /**
     * Экземпляр Micrometer Tracer для работы со спанами.
     * Может быть {@code null}, если трассировка не сконфигурирована в приложении.
     */
    private final Tracer tracer;

    /**
     * Основной метод, запускающий все процессы обработки ошибки.
     * Оркестрирует вызовы методов для трассировки, логирования и сбора метрик.
     *
     * @param e      Исходное исключение, которое было выброшено.
     * @param consumerRecord Сообщение Kafka, на котором произошла ошибка (может быть {@code null}).
     * @param consumer       Экземпляр Kafka-консьюмера (может быть {@code null}).
     */
    public void process(
        Throwable e,
        ConsumerRecord<?, ?> consumerRecord,
        Consumer<?, ?> consumer
    ) {
        Throwable exceptionToProcess = e.getCause() != null ? e.getCause() : e;

        String groupId = consumer != null ? consumer.groupMetadata().groupId() : "unknown";

        enrichSpanWithError(exceptionToProcess);
        logError(exceptionToProcess, consumerRecord);
        incrementKafkaErrorMetrics(exceptionToProcess, consumerRecord, groupId);
    }

    /**
     * Обогащает текущий Span распределенной трассировки информацией об ошибке.
     * Если трейсинг отключен (tracer = null) или нет активного спана, операция пропускается.
     *
     * @param e Исключение, детали которого будут добавлены в спан.
     */
    private void enrichSpanWithError(Throwable e) {
        if (tracer == null) {
            return;
        }
        Span currentSpan = tracer.currentSpan();
        if (currentSpan != null) {
            currentSpan.tag("error", "true");
            currentSpan.tag("error.type", "KafkaConsumerException");
            currentSpan.tag("exception.type", e.getClass().getSimpleName());
            currentSpan.tag("exception.message", e.getMessage());
            currentSpan.error(e);
        }
    }

    /**
     * Логирует ошибку, используя структурированный подход и классификацию
     * на основе маркерных интерфейсов {@link LoggableAsError} и {@link LoggableAsWarning}.
     *
     * @param e              Исключение для логирования.
     * @param consumerRecord Сообщение, вызвавшее ошибку, для получения контекста.
     */
    private void logError(Throwable e, ConsumerRecord<?, ?> consumerRecord) {

        String topic = consumerRecord != null ? consumerRecord.topic() : "unknown";

        int partition = consumerRecord != null ? consumerRecord.partition() : -1;

        long offset = consumerRecord != null ? consumerRecord.offset() : -1;

        if (e instanceof LoggableAsError) {
            log.error("Kafka consumer business error",
                keyValue("error_type", e.getClass().getSimpleName()),
                keyValue("message", e.getMessage()),
                keyValue("topic", topic),
                keyValue("partition", partition),
                keyValue("offset", offset),
                e
            );
        } else if (e instanceof LoggableAsWarning) {
            log.warn("Kafka consumer business warning",
                keyValue("error_type", e.getClass().getSimpleName()),
                keyValue("message", e.getMessage()),
                keyValue("topic", topic),
                keyValue("partition", partition),
                keyValue("offset", offset)
            );
        } else {
            log.error("Unexpected error in Kafka consumer",
                keyValue("error_type", e.getClass().getSimpleName()),
                keyValue("message", e.getMessage()),
                keyValue("topic", topic),
                keyValue("partition", partition),
                keyValue("offset", offset),
                e
            );
        }
    }

    /**
     * Инкрементирует счетчик метрики {@code kafka.consumer.exceptions.total}
     * с тегами, специфичными для Kafka (groupId, topic, exception_type).
     *
     * @param e              Исключение, тип которого будет использован в теге.
     * @param consumerRecord Сообщение, из которого будет взят топик для тега.
     * @param groupId        Идентификатор consumer group для тега.
     */
    private void incrementKafkaErrorMetrics(
        Throwable e,
        ConsumerRecord<?, ?> consumerRecord,
        String groupId
    ) {
        Metrics.counter("kafka.consumer.exceptions.total",
            "groupId", groupId,
            "topic", consumerRecord != null ? consumerRecord.topic() : "unknown",
            "exception_type", e.getClass().getSimpleName()
        ).increment();
    }
}
