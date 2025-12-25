package ru.astondevs.mycare.outbox;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.Lists;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.KafkaException;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.kafka.dto.ClaimNewStatusEvent;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.dto.NewInsuranceMessage;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.model.enums.OutboxStatus;
import ru.astondevs.mycare.repository.OutboxRepository;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class OutboxService {
    private static final int MAX_RETRY_COUNT = 3;

    private static final int BATCH_SIZE = 100;

    private final ObjectMapper mapper;

    private final OutboxRepository repository;

    private final KafkaSender kafkaSender;

    @SneakyThrows
    public void createOutboxEvent(KafkaMessageDto dto, String topic) {
        OutboxEvent event = OutboxEvent.builder()
            .payload(mapper.writeValueAsString(dto))
            .topic(topic)
            .status(OutboxStatus.PENDING)
            .build();
        repository.save(event);
    }

    public void processAll() {
        List<OutboxEvent> unprocessedEvents = repository.findUnprocessedRecords();

        Lists.partition(unprocessedEvents, BATCH_SIZE).forEach(batch -> {
            try {
                processBatch(batch);
            } catch (Exception e) {
                log.error("Failed to process batch of {} events", batch.size(), e);
                handleFailedBatch(batch);
            }
        });
    }

    public void processBatch(List<OutboxEvent> batch) {
        List<OutboxEvent> successfulEvents = new ArrayList<>();
        List<ProducerRecord<String, KafkaMessageDto>> kafkaRecords = new ArrayList<>();

        // Подготовка сообщений для Kafka
        for (OutboxEvent event : batch) {
            try {
                KafkaMessageDto message;
                switch (event.getTopic()) {
                    case "auto_insurance_created_events": {
                        message = mapper.readValue(
                            event.getPayload(), NewInsuranceMessage.class);
                    }
                    break;
                    case "auto_insurance_status_events":
                    default: {
                        message = mapper.readValue(
                            event.getPayload(), ClaimNewStatusEvent.class);
                    }
                    break;
                }

                kafkaRecords.add(
                    new ProducerRecord<>(event.getTopic(), event.getOutboxId().toString(),
                        message));
                successfulEvents.add(event);
            } catch (JsonProcessingException e) {
                log.error("Failed to parse payload for event {}", event.getOutboxId(), e);
                markAsFailed(event);
            }
        }

        // Отправка батча в Kafka
        if (!kafkaRecords.isEmpty()) {
            try {
                kafkaSender.sendBatchSync(kafkaRecords);
                markAsProcessed(successfulEvents);
            } catch (KafkaException e) {
                log.error("Kafka batch send failed", e);
                handleKafkaBatchFailure(successfulEvents);
            }
        }
    }

    private void markAsProcessed(List<OutboxEvent> events) {
        events.forEach(event -> {
            event.setStatus(OutboxStatus.SENT);
            event.setProcessedAt(LocalDateTime.now());
        });
        repository.saveAll(events);
    }

    private void markAsFailed(OutboxEvent event) {
        event.setStatus(OutboxStatus.FAILED);
        event.setProcessedAt(LocalDateTime.now());
        repository.save(event);
    }

    private void handleKafkaBatchFailure(List<OutboxEvent> events) {
        events.forEach(event -> {
            if (event.getRetryCount() >= MAX_RETRY_COUNT) {
                markAsFailed(event);
            } else {
                event.setRetryCount(event.getRetryCount() + 1);
                repository.save(event);
            }
        });
    }

    private void handleFailedBatch(List<OutboxEvent> batch) {
        batch.forEach(this::markAsFailed);
    }
}


