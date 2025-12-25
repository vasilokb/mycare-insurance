package ru.astondevs.mycare.consumer.outbox;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.kafka.ConsumerRecordHeaderUtils.extractHeaderAsUuid;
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
import ru.astondevs.mycare.exception.kafka.MissingOutboxIdException;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.model.enums.OutboxStatus;
import ru.astondevs.mycare.repository.OutboxRepository;

/**
 * Kafka-консьюмер, отвечающий за подтверждение
 * событий, отправленных через Outbox (Acknowledger).
 * <p>
 * Слушает собственные исходящие топики в пакетном (batch) режиме.
 * Его задача — найти ID события (который Debezium положил в заголовок)
 * и обновить его статус в БД на 'SENT'.
 * <p>
 * <b>Важно:</b> Реализация {@link #acknowledgeOutboxEvent}
 * идемпотентна и потокобезопасна,
 * что критически важно для кластерной среды (несколько инстансов)
 * и повторных доставок (redelivery) сообщений Кафкой.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxEventAcknowledger {

    /**
     * Репозиторий для доступа к таблице `outbox`
     * для обновления статуса события.
     */
    private final OutboxRepository outboxRepository;

    /**
     * Слушает исходящие топики в пакетном режиме
     * для подтверждения доставки.
     * <p>
     * Вся пачка (batch) обрабатывается в одной транзакции.
     * Если хотя бы одно обновление в пачке падает
     * (и это не идемпотентная повторная доставка),
     * вся транзакция откатывается, и Kafka
     * повторит доставку всего батча.
     *
     * @param records Список (пачка) сообщений,
     * полученных от Kafka.
     * @throws MissingOutboxIdException если
     * заголовок 'outbox_id' отсутствует
     * или событие не найдено в БД
     * в ожидаемом состоянии.
     */
    @KafkaListener(
            topics = {
                    "${mycare.kafka.producer.topic-names.client_events}"
            },
            groupId = "${starter.kafka.consumer.group-id}"
    )
    @Transactional
    public void acknowledgeOutboxEvent(List<ConsumerRecord<String, Object>> records) {

        if (records.isEmpty()) {
            log.info("Received empty acknowledgment batch. Skipping.");
            return;
        }

        String firstTopic = records.get(0).topic();
        log.info(
                "Received acknowledgment batch.",
                keyValue("batchSize", records.size()),
                keyValue("firstTopic", firstTopic)
        );

        for (ConsumerRecord<String, Object> record : records) {

            String recordTopic = record.topic();
            long recordOffset = record.offset();
            int recordPartition = record.partition();

            try {
                UUID outboxId = extractHeaderAsUuid(record, "outbox_id");

                if (outboxId == null) {
                    log.error(
                            "CRITICAL_ACKNOWLEDGMENT_FAILURE: Missing 'outbox_id' header. " +
                                    "Failing batch to trigger DLT.",
                            keyValue("topic", recordTopic),
                            keyValue("partition", recordPartition),
                            keyValue("offset", recordOffset)
                    );
                    throw new MissingOutboxIdException(
                            "Missing 'outbox_id' header, cannot acknowledge outbox event."
                    );
                }

                int updatedRows = outboxRepository.updateStatusToSent(outboxId, Instant.now());

                if (updatedRows > 0) {
                    log.info(
                            "Acknowledged outbox event: marked as SENT.",
                            keyValue("outboxId", outboxId)
                    );
                } else {
                    log.warn(
                            "Update returned 0 rows, checking for idempotent redelivery.",
                            keyValue("outboxId", outboxId),
                            keyValue("topic", recordTopic)
                    );

                    Optional<OutboxEvent> retrievedOutboxEvent =
                            outboxRepository.findById(outboxId);

                    if (retrievedOutboxEvent.isPresent() &&
                            retrievedOutboxEvent.get().getOutboxStatus() != OutboxStatus.PENDING) {

                        log.warn(
                                "Idempotent redelivery of processed event. Acknowledgment skipped.",
                                keyValue("outboxId", outboxId),
                                keyValue("status", retrievedOutboxEvent.get().getOutboxStatus())
                        );
                    } else {
                        String reason = retrievedOutboxEvent.isEmpty() ? "Event not found in outbox"
                                : "Event is still PENDING, but update query failed";

                        log.error(
                                "CRITICAL_ACKNOWLEDGMENT_FAILURE: Cannot acknowledge event.",
                                keyValue("outboxId", outboxId),
                                keyValue("reason", reason)
                        );

                        throw new MissingOutboxIdException(
                                "Failed to acknowledge event: " + outboxId + ". " + reason
                        );
                    }
                }

            } catch (Exception e) {
                log.error(
                        "CRITICAL_ACKNOWLEDGMENT_FAILURE: Unhandled exception during acknowledgment. " +
                                "Kafka will retry the whole batch.",
                        keyValue("topic", record.topic()),
                        keyValue("partition", record.partition()),
                        keyValue("offset", record.offset()),
                        keyValue("errorMessage", e.getMessage()),
                        e
                );
                throw e;
            }
        }
    }
}
