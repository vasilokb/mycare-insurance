package ru.astondevs.mycare.consumer.outbox;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.kafka.ConsumerRecordHeaderUtils.extractHeaderAsString;
import static ru.astondevs.mycare.util.kafka.ConsumerRecordHeaderUtils.extractHeaderAsUuid;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.repository.OutboxRepository;
import ru.astondevs.mycare.util.constants.KafkaConstants.DltHeaders;
import ru.astondevs.mycare.util.constants.MetricConstants.Tags;
import ru.astondevs.mycare.util.constants.OutboxConstants;
import ru.astondevs.mycare.util.constants.OutboxConstants.Metrics;
import ru.astondevs.mycare.util.constants.OutboxConstants.TagValues;

/**
 * Kafka-консьюмер, отвечающий за обработку
 * Dead Letter Topic (DLT) для Outbox.
 * <p>
 * Его задача — слушать DLT-топики,
 * извлекать "отравленные" сообщения,
 * помечать их в {@code outbox} как {@code FAILED}
 * и создавать метрики для мониторинга:
 * <ul>
 * <li><b>Isolated:</b> Штатная изоляция бизнес-ошибки.</li>
 * <li><b>Failure:</b> Критический сбой самого механизма DLT.</li>
 * </ul>
 *
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxDltListener {

    /**
     * Репозиторий для доступа к таблице {@code outbox}
     * для обновления статуса на {@code FAILED}.
     */
    private final OutboxRepository outboxRepository;

    /**
     * Реестр метрик Micrometer для регистрации инцидентов.
     */
    private final MeterRegistry meterRegistry;

    /**
     * Слушает DLT-топики, определенные в конфигурации.
     * <p>
     * <b>Важно:</b> Этот метод не использует
     * {@code @Transactional} на уровне Spring.
     * Каждый апдейт выполняется в своей транзакции,
     * определенной в репозитории.
     *
     * @param records Список "битых" сообщений.
     */
    @KafkaListener(
            topics = "${app.kafka.topics.client-events-dlt}",
            groupId = "client-service-dlt-consumer",
            containerFactory = "stringKafkaListenerContainerFactory"
    )
    public void handleDltBatch(List<ConsumerRecord<String, Object>> records) {

        for (ConsumerRecord<String, Object> record : records) {
            try {
                UUID outboxId = extractHeaderAsUuid(record, OutboxConstants.HEADER_OUTBOX_ID);

                if (outboxId == null) {
                    handleSystemFailure(
                            record,
                            "Missing 'outbox_id' header",
                            TagValues.MISSING_HEADER,
                            null
                    );
                    continue;
                }

                isolatePoisonPill(outboxId, record);

            } catch (Exception e) {
                handleSystemFailure(
                        record,
                        "Unexpected DB error during isolation",
                        e.getClass().getSimpleName(),
                        e
                );
            }
        }
    }

    /**
     * Выполняет штатную изоляцию "отравленного" сообщения.
     * <ol>
     * <li>Извлекает детали ошибки из заголовков.</li>
     * <li>Обновляет статус в БД на FAILED.</li>
     * <li>Логирует инцидент.</li>
     * <li>Пишет бизнес-метрику.</li>
     * </ol>
     */
    private void isolatePoisonPill(UUID outboxId, ConsumerRecord<String, Object> record) {

        String originalTopic = extractHeaderAsString(record, DltHeaders.ORIGINAL_TOPIC);
        String exceptionMessage = extractHeaderAsString(record, DltHeaders.EXCEPTION_MESSAGE);
        String stackTrace = extractHeaderAsString(record, DltHeaders.EXCEPTION_STACKTRACE);

        String safeStackTrace =
                (stackTrace != null && stackTrace.length() > OutboxConstants.MAX_STACK_TRACE_LENGTH) ?
                        stackTrace.substring(0, OutboxConstants.MAX_STACK_TRACE_LENGTH) :
                        stackTrace;

        String fullErrorMessage = "Topic: %s | Exception: %s | StackTrace: %s".formatted(
                originalTopic,
                exceptionMessage,
                safeStackTrace
        );

        outboxRepository.updateStatusToFailed(
                outboxId,
                fullErrorMessage,
                Instant.now()
        );

        log.error(
                "POISON_PILL_ISOLATED: Event marked as FAILED. Business intervention required.",
                keyValue(OutboxConstants.HEADER_OUTBOX_ID, outboxId),
                keyValue(Tags.ORIGINAL_TOPIC, originalTopic),
                keyValue(Tags.ERROR_MESSAGE, exceptionMessage)
        );

        meterRegistry.counter(
                Metrics.EVENT_ISOLATED,
                List.of(
                        Tag.of(Tags.TOPIC, record.topic()),
                        Tag.of(Tags.ORIGINAL_TOPIC, originalTopic != null ? originalTopic : TagValues.UNKNOWN),
                        Tag.of(Tags.ERROR_TYPE, TagValues.POISON_PILL)
                )
        ).increment();
    }

    /**
     * Обрабатывает критический системный сбой самого DLT-листенера.
     * (Например, БД недоступна и мы не можем даже пометить сообщение как FAILED).
     */
    private void handleSystemFailure(
            ConsumerRecord<String, Object> record,
            String reason,
            String errorType,
            Throwable t
    ) {
        log.error(
                "CRITICAL_DLT_FAILURE: DLT mechanism failed. Manual intervention required.",
                keyValue(Tags.TOPIC, record.topic()),
                keyValue(Tags.PARTITION, record.partition()),
                keyValue(Tags.OFFSET, record.offset()),
                keyValue(Tags.REASON, reason),
                t
        );

        meterRegistry.counter(
                Metrics.DLT_FAILURE,
                List.of(
                        Tag.of(Tags.ERROR_TYPE, errorType),
                        Tag.of(Tags.TOPIC, record.topic())
                )
        ).increment();
    }
}
