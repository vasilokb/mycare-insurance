package ru.astondevs.mycare.consumer.outbox;


import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.kafka.ConsumerRecordHeaderUtils.extractHeaderAsUuid;

import io.micrometer.core.instrument.MeterRegistry;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import ru.astondevs.mycare.exception.kafka.MissingOutboxIdException;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.model.enums.OutboxStatus;
import ru.astondevs.mycare.repository.OutboxRepository;
import ru.astondevs.mycare.util.constants.MetricConstants.Tags;
import ru.astondevs.mycare.util.constants.OutboxConstants;
import ru.astondevs.mycare.util.constants.OutboxConstants.Metrics;
import ru.astondevs.mycare.util.constants.OutboxConstants.TagValues;

/**
 * Компонент завершения цикла обработки событий паттерна <b>Transactional Outbox</b>.
 * <p>
 * Данный сервис слушает Kafka-топики, в которые были отправлены события из таблицы Outbox,
 * и выполняет "квитирование" (Acknowledgment) — обновление статуса записи в БД на {@code SENT}.
 * <p>
 * <b>Основные функции:</b>
 * <ul>
 * <li>Чтение сообщений батчами (Batch Listener) для повышения производительности.</li>
 * <li>Идемпотентная обработка: защита от повторного обновления уже отправленных событий.</li>
 * <li>Метрики: регистрация успешных подтверждений и ошибок (Micrometer).</li>
 * <li>Обработка сбоев: отправка в DLT при нарушении целостности данных (например, отсутствие заголовков).</li>
 * </ul>
 *
 * @author Ivan Sakharov
 * @since 12/18/2025
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OutboxEventAcknowledger {

    private final OutboxRepository outboxRepository;

    private final MeterRegistry meterRegistry;

    /**
     * Основной метод-слушатель Kafka. Обрабатывает пакет (batch) входящих сообщений.
     * <p>
     * Выполняется в транзакции базы данных.
     * Если обработка любого сообщения в батче упадет с исключением, весь батч будет откатан,
     * и Kafka попытается доставить его снова (или отправит в DLT после ретраев).
     *
     * @param records список записей {@link ConsumerRecord}, полученных из Kafka.
     */
    @KafkaListener(
        topics = "${app.kafka.topics.employee-events}",
        groupId = "${starter.kafka.consumer.group-id}"
    )
    @Transactional
    public void acknowledgeOutboxEvent(List<ConsumerRecord<String, Object>> records) {
        if (records == null || records.isEmpty()) {
            log.info("Batch is empty. Nothing to acknowledge");
            return;
        }

        records.forEach(this::processRecord);
    }

    /**
     * Обрабатывает одну запись Kafka: извлекает ID и обновляет статус в БД.
     * <p>
     * Логика работы:
     * <ol>
     * <li>Извлекает {@code outbox_id} из заголовков.</li>
     * <li>Пытается атомарно обновить запись в БД (статус PENDING -> SENT).</li>
     * <li>Если обновление успешно — регистрирует метрику успеха (после коммита транзакции).</li>
     * <li>Если обновление не затронуло строк — запускает логику проверки идемпотентности.</li>
     * <li>В случае ошибок выбрасывает исключение для триггера Kafka Retry/DLT.</li>
     * </ol>
     *
     * @param record входящая запись Kafka.
     * @throws MissingOutboxIdException если отсутствует обязательный заголовок ID.
     * @throws RuntimeException при любых непредвиденных ошибках (для ретрая).
     */
    private void processRecord(ConsumerRecord<String, Object> record) {
        UUID outboxId;
        try {
            outboxId = extractHeaderAsUuid(record, OutboxConstants.HEADER_OUTBOX_ID);

            if (outboxId == null) {
                handleMissingHeader(record);
            }

            int updatedRows = outboxRepository.updateStatusToSent(outboxId, Instant.now());

            if (updatedRows > 0) {
                TransactionSynchronizationManager.registerSynchronization(
                    new TransactionSynchronization() {

                        @Override
                        public void afterCommit() {
                            meterRegistry.counter(
                                Metrics.EVENT_ACKNOWLEDGED,
                                Tags.TOPIC, record.topic()
                            ).increment();
                        }
                    });
            } else {
                handleUpdateZeroRows(outboxId, record);
            }
        } catch (MissingOutboxIdException e) {
            throw e;
        } catch (Exception e) {
            log.error(
                "CRITICAL_ACKNOWLEDGMENT_FAILURE: Unhandled exception during acknowledgment. " +
                "Kafka will retry the whole batch.",
                keyValue(Tags.TOPIC, record.topic()),
                keyValue(Tags.PARTITION, record.partition()),
                keyValue(Tags.OFFSET, record.offset()),
                keyValue(Tags.ERROR_MESSAGE, e.getMessage()),
                e
            );

            meterRegistry.counter(
                Metrics.ACK_FAILURE,
                Tags.REASON,
                TagValues.UNEXPECTED_EXCEPTION
            ).increment();

            throw e;
        }
    }

    /**
     * Обрабатывает ситуацию отсутствия обязательного заголовка {@code outbox_id}.
     * <p>
     * Данная ситуация считается критической ошибкой контракта (Poison Pill).
     * Метод выбрасывает исключение, чтобы сообщение попало в DLT.
     *
     * @param record запись с отсутствующим заголовком.
     * @throws MissingOutboxIdException всегда, для прерывания обработки.
     */
    private void handleMissingHeader(ConsumerRecord<String, Object> record) {

        log.error("CRITICAL_ACKNOWLEDGMENT_FAILURE: Missing 'outbox_id' header. " +
                  "Failing batch to trigger DLT.",
            keyValue(Tags.TOPIC, record.topic()),
            keyValue(Tags.PARTITION, record.partition()),
            keyValue(Tags.OFFSET, record.offset())
        );

        meterRegistry.counter(
            Metrics.ACK_FAILURE,
            Tags.REASON,
            TagValues.MISSING_HEADER
        ).increment();

        throw new MissingOutboxIdException(
            "Missing 'outbox_id' header, cannot acknowledge outbox event."
        );
    }

    /**
     * Анализирует причину, по которой обновление статуса в БД вернуло 0 измененных строк.
     * <p>
     * Возможные сценарии:
     * <ul>
     * <li><b>Идемпотентность (Успех):</b> Событие уже было обработано ранее (статус не PENDING).
     * В этом случае мы просто логируем предупреждение и пропускаем ошибку.</li>
     * <li><b>Несогласованность (Ошибка):</b> События нет в БД или оно в статусе PENDING, но update не прошел.
     * Выбрасывается исключение для привлечения внимания администратора.</li>
     * </ul>
     *
     * @param outboxId ID события.
     * @param record запись Kafka для контекста логов.
     * @throws MissingOutboxIdException если обнаружена несогласованность данных.
     */
    private void handleUpdateZeroRows(UUID outboxId, ConsumerRecord<String, Object> record) {

        log.warn("Update returned 0 rows, checking for idempotent redelivery.",
            keyValue(OutboxConstants.HEADER_OUTBOX_ID, outboxId),
            keyValue(Tags.TOPIC, record.topic())
        );

        Optional<OutboxEvent> retrievedOutboxEvent = outboxRepository.findById(outboxId);

        if (retrievedOutboxEvent.isPresent() &&
            retrievedOutboxEvent.get().getOutboxStatus() != OutboxStatus.PENDING) {

            log.warn("Idempotent redelivery of processed event. Acknowledgment skipped.",
                keyValue(OutboxConstants.HEADER_OUTBOX_ID, outboxId),
                keyValue(Tags.STATUS, retrievedOutboxEvent.get().getOutboxStatus())
            );
        } else {
            String reason = retrievedOutboxEvent.isEmpty() ? "Event not found in outbox"
                : "Event is still PENDING, but update query failed";

            log.error("CRITICAL_ACKNOWLEDGMENT_FAILURE: Cannot acknowledge event.",
                keyValue(OutboxConstants.HEADER_OUTBOX_ID, outboxId),
                keyValue(Tags.REASON, reason)
            );

            meterRegistry.counter(
                Metrics.ACK_FAILURE,
                Tags.REASON,
                TagValues.DB_INCONSISTENCY
            ).increment();

            throw new MissingOutboxIdException(
                "Failed to acknowledge event: " + outboxId + ". " + reason
            );
        }
    }
}
