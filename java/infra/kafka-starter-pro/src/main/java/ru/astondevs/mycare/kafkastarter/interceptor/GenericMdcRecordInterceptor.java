package ru.astondevs.mycare.kafkastarter.interceptor;

import io.micrometer.tracing.BaggageInScope;
import io.micrometer.tracing.Tracer;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Header;
import org.slf4j.MDC;
import org.springframework.kafka.listener.RecordInterceptor;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import ru.astondevs.mycare.kafkastarter.properties.common.MdcProperties;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Универсальный перехватчик для Kafka Consumer (в императивной модели).
 * <p>
 * <b>Гибридный режим (Debezium + Micrometer):</b>
 * Этот класс служит "мостом" для ручных или Debezium-заголовков (из {@code mdc.keys}),
 * которые не передаются по стандартному протоколу трассировки (W3C/B3).
 * <p>
 * Он выполняет две критически важные задачи:
 * <ol>
 * <li><b>MDC (Логирование):</b> Помещает все найденные заголовки в {@link MDC}
 * для обогащения структурированных логов (Kibana).</li>
 * <li><b>Baggage (Трассировка):</b> Помещает те же заголовки в {@link BaggageInScope},
 * чтобы они были автоматически "подхвачены" Micrometer Tracing
 * для последующих HTTP-вызовов или Kafka-отправок из этого консьюмера.</li>
 * </ol>
 *
 * @param <K> Тип ключа Kafka-сообщения.
 * @param <V> Тип значения Kafka-сообщения.
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
public class GenericMdcRecordInterceptor<K, V> implements RecordInterceptor<K, V> {

    /**
     * Конфигурационные свойства из {@code starter.kafka.mdc}.
     * Содержит список ключей ({@code .getKeys()}), которые нужно найти.
     */
    private final MdcProperties mdcProperties;

    /**
     * Micrometer Tracer для создания {@link BaggageInScope}.
     * Может быть {@code null}, если {@code micrometer-tracing} отсутствует
     * на classpath или отключен.
     */
    private final Tracer tracer;

    /**
     * Потокобезопасный "ленивый" кэш для списка ключей.
     * <p>
     * Используем {@link AtomicReference} вместо `volatile` + `synchronized`
     * (Double-Checked Locking), так как это неблокирующий, более современный (Java 17+)
     * и "state-of-the-art" подход для "горячей" инициализации.
     * Это предотвращает как "гонку состояний" (race condition), так и
     * ненужную блокировку потоков-консьюмеров.
     */
    private final AtomicReference<List<String>> mdcKeysHolder = new AtomicReference<>();

    /**
     * ThreadLocal-хранилище для отслеживания активных {@link BaggageInScope}.
     * <p>
     * Это необходимо, чтобы гарантировать их закрытие в LIFO-порядке
     * (Last-In, First-Out) в методе {@link #cleanupMdcAndBaggage()},
     * что критически важно для корректного восстановления контекста трассировки.
     */
    private final ThreadLocal<List<BaggageInScope>> baggageScopesHolder = new ThreadLocal<>();

    /**
     * Конструктор для Dependency Injection.
     *
     * @param mdcProperties Конфигурация ключей (из starter.kafka.mdc).
     * @param tracer        Опциональный бин Tracer (может быть {@code null}).
     */
    public GenericMdcRecordInterceptor(MdcProperties mdcProperties, @Nullable Tracer tracer) {
        this.mdcProperties = mdcProperties;
        this.tracer = tracer;
    }

    /**
     * "Лениво" инициализирует и возвращает потокобезопасный, неизменяемый
     * список MDC/Baggage ключей.
     * <p>
     * Использует неблокирующий {@link AtomicReference#compareAndSet(Object, Object)}
     * (CAS) для инициализации. Это гарантирует, что список будет создан
     * только один раз, даже при "гонке" потоков-консьюмеров.
     *
     * @return Неизменяемый {@link List} ключей (включая "message_id").
     */
    private List<String> getInitializedKeys() {
        List<String> keys = mdcKeysHolder.get();

        if (keys == null) {

            List<String> combinedKeys = new ArrayList<>();
            if (this.mdcProperties != null && this.mdcProperties.getKeys() != null) {
                combinedKeys.addAll(mdcProperties.getKeys());
            }
            combinedKeys.add("message_id");
            List<String> unmodifiableList = Collections.unmodifiableList(combinedKeys);

            if (mdcKeysHolder.compareAndSet(null, unmodifiableList)) {
                keys = unmodifiableList;
            } else {
                keys = mdcKeysHolder.get();
            }
        }
        return keys;
    }

    /**
     * Перехватывает запись до вызова {@literal @KafkaListener}.
     * <p>
     * Вызывает {@link #populateMdcAndBaggage(ConsumerRecord)} для
     * заполнения {@link MDC} и {@link BaggageInScope} перед тем,
     * как бизнес-логика в {@literal @KafkaListener} будет выполнена.
     *
     * @param consumerRecord Входящая запись.
     * @param consumer       Экземпляр Kafka-консьюмера (не используется).
     * @return Та же самая запись (без изменений).
     */
    @Override
    public ConsumerRecord<K, V> intercept(
        @NonNull ConsumerRecord<K, V> consumerRecord,
        @NonNull Consumer<K, V> consumer
    ) {
        populateMdcAndBaggage(consumerRecord);

        return consumerRecord;
    }

    /**
     * Вызывается Spring Kafka после обработки записи (включая ошибки).
     * <p>
     * Делегирует {@link #cleanupMdcAndBaggage()} для гарантированной
     * очистки {@link MDC} и закрытия {@link BaggageInScope}.
     * Это предотвращает "утечку" контекста (MDC/Baggage)
     * на следующее сообщение, которое будет обработано этим потоком.
     *
     * @param consumer Экземпляр Kafka-консьюмера (не используется).
     */
    @Override
    public void clearThreadState(@NonNull Consumer<?, ?> consumer) {
        cleanupMdcAndBaggage();
    }

    /**
     * Основная логика: читает заголовки, пишет в MDC и Baggage.
     * <p>
     * Итерируется по списку ключей из {@code starter.kafka.mdc.keys},
     * ищет их в заголовках Kafka. Если заголовок найден:
     * <ol>
     * <li>Помещает его в {@link MDC} (для логирования).</li>
     * <li>Если {@code tracer} доступен, создает {@link BaggageInScope}
     * (для сквозной трассировки).</li>
     * </ol>
     * Также инициализирует {@code baggageScopesHolder} для этого потока.
     *
     * @param consumerRecord Входящая запись Kafka.
     */
    public void populateMdcAndBaggage(ConsumerRecord<K, V> consumerRecord) {

        List<String> mdcKeysWithDefaults = getInitializedKeys();

        if (consumerRecord == null) {
            return;
        }

        List<BaggageInScope> currentBaggageScopes = new ArrayList<>();
        baggageScopesHolder.set(currentBaggageScopes);

        try {
            for (String key : mdcKeysWithDefaults) {
                Header header = consumerRecord.headers().lastHeader(key);
                if (header != null) {
                    String value = new String(header.value(), StandardCharsets.UTF_8);
                    MDC.put(key, value);

                    if (this.tracer != null) {
                        try {
                            currentBaggageScopes.add(
                                this.tracer.getBaggage(key).makeCurrent(value)
                            );
                        } catch (Exception e) {
                            log.warn("Failed to create BaggageInScope from Kafka header.",
                                keyValue("baggage_key", key),
                                keyValue("error_type", e.getClass().getSimpleName()),
                                keyValue("error_message", e.getMessage())
                            );
                        }
                    }
                }
            }
            log.info("Kafka message received",
                keyValue("topic", consumerRecord.topic()),
                keyValue("partition", consumerRecord.partition()),
                keyValue("offset", consumerRecord.offset())
            );
        } catch (Exception e) {
            log.warn("Failed to parse Kafka header. Message will be processed without full context.",
                keyValue("error_type", e.getClass().getSimpleName()),
                keyValue("error_message", e.getMessage())
            );
        }
    }

    /**
     * Централизованный метод очистки. Гарантирует, что и MDC, и Baggage
     * очищаются, даже если {@literal @KafkaListener} выбросил исключение.
     * <p>
     * <b>Критически важно:</b> {@link BaggageInScope} должны быть закрыты
     * в LIFO-порядке (обратном их созданию), чтобы корректно
     * восстановить предыдущий контекст трассировки.
     */
    public void cleanupMdcAndBaggage() {

        List<BaggageInScope> scopes = baggageScopesHolder.get();

        if (scopes != null) {
            for (int i = scopes.size() - 1; i >= 0; i--) {
                try {
                    scopes.get(i).close();
                } catch (Exception e) {
                    log.warn("Failed to close BaggageInScope. Context leak possible.",
                        keyValue("error_type", e.getClass().getSimpleName()),
                        keyValue("error_message", e.getMessage())
                    );
                }
            }
            baggageScopesHolder.remove();
        }

        MDC.clear();
    }
}
