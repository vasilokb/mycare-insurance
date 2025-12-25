package ru.astondevs.mycare.kafkastarter.interceptor;

import io.micrometer.tracing.Tracer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.lang.Nullable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.kafkastarter.processor.KafkaErrorProcessor;
import ru.astondevs.mycare.kafkastarter.properties.common.MdcProperties;
import java.util.function.UnaryOperator;

/**
 * Трансформер для реактивных Flux, который внедряет
 * MDC и Baggage-контекст из Kafka-заголовков.
 * <p>
 * Этот класс является "мостом" между Kafka и реактивным контекстом.
 * Он перехватывает каждое сообщение в потоке и:
 * <ol>
 * <li>Извлекает заголовки (MDC/Baggage).</li>
 * <li>Инициализирует ThreadLocal-контекст (для логов и трассировки).</li>
 * <li>Гарантирует очистку контекста после обработки.</li>
 * </ol>
 * <p>
 * Переиспользует логику из {@link GenericMdcRecordInterceptor}
 * для выполнения низкоуровневой работы с {@link ThreadLocal}.
 *
 * @param <K> Тип ключа Kafka-сообщения.
 * @param <V> Тип значения Kafka-сообщения.
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class MdcContextTransformer<K, V>
    implements UnaryOperator<Flux<ConsumerRecord<K, V>>> {

    /**
     * Экземпляр императивного перехватчика, содержащий логику парсинга заголовков.
     */
    private final GenericMdcRecordInterceptor<K, V> recordInterceptor;

    /**
     * Централизованный процессор для консистентной обработки ошибок (логирование, метрики).
     * Может быть {@code null}, если мониторинг ошибок отключен.
     */
    private final KafkaErrorProcessor errorProcessor;

    /**
     * Создает новый экземпляр трансформера.
     *
     * @param mdcProperties    Конфигурационные свойства для MDC (ключи заголовков).
     * @param errorProcessor   Централизованный обработчик ошибок (может быть {@code null}).
     * @param tracer           Опциональный бин Tracer (может быть {@code null}), необходим для Baggage.
     */
    public MdcContextTransformer(
        MdcProperties mdcProperties,
        @Nullable KafkaErrorProcessor errorProcessor,
        @Nullable Tracer tracer
    ) {
        this.recordInterceptor = new GenericMdcRecordInterceptor<>(mdcProperties, tracer);
        this.errorProcessor = errorProcessor;
    }

    /**
     * Применяет логику установки и очистки MDC/Baggage к входящему реактивному потоку.
     * <p>
     * <b>Архитектурное решение:</b>
     * Используется оператор {@code concatMap}. Это критически важно для сохранения
     * <strong>строгого порядка обработки</strong> сообщений (sequential processing).
     * В отличие от {@code flatMap}, который допускает параллелизм, {@code concatMap}
     * гарантирует, что следующее сообщение не начнет обрабатываться, пока не
     * завершится обработка (или ошибка) предыдущего. Это необходимо для корректной
     * работы Kafka (commit order).
     *
     * @param sourceFlux Исходный поток сообщений Kafka.
     * @return Декорированный поток, который управляет контекстом трассировки для каждого сообщения.
     */
    @Override
    public Flux<ConsumerRecord<K, V>> apply(Flux<ConsumerRecord<K, V>> sourceFlux) {

        return sourceFlux
            .concatMap(consumerRecord -> Mono.just(consumerRecord)
                .doOnNext(recordInterceptor::populateMdcAndBaggage)
                .doOnError(error -> {
                    if (errorProcessor != null) {
                        errorProcessor.process(error, consumerRecord, null);
                    }
                })
                .doFinally(signal -> recordInterceptor.cleanupMdcAndBaggage())
            );
    }
}
