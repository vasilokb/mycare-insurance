package ru.astondevs.mycare.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.dto.TravelClaimOutboxEventDto;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.entity.Outbox;
import ru.astondevs.mycare.model.enums.Status;
import ru.astondevs.mycare.repository.OutboxRepository;
import ru.astondevs.mycare.service.scheduler.OutboxProcessorService;

@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxProcessorServiceImpl implements OutboxProcessorService {

    private final OutboxRepository outboxRepository;
    private final KafkaSender kafkaSender;
    private final KafkaProperties kafkaProperties;

    /**
     * Метод обработки событий из Outbox. Берет события PENDING или ERROR и отправляет их в Kafka
     * через KafkaSender.
     */
    @Override
    @Transactional
    public void processOutboxEvents() {
        String topic = kafkaProperties.getProducer()
            .getTopicNames()
            .get("travelClaimNotification");

        List<Outbox> events = outboxRepository.findTop100ByStatusInOrderByCreationDateAsc(
            List.of(Status.PENDING, Status.ERROR)
        );

        for (Outbox event : events) {
            try {
                String loadMessage = event.getLoadMessage();
                String reason = extractField(loadMessage, "reason");
                String claimId = extractField(loadMessage, "claimId");

                KafkaMessageDto dto = new TravelClaimOutboxEventDto(
                    UUID.fromString(claimId),
                    event.getInsuranceStatus(),
                    reason
                );

                kafkaSender.sendAsync(topic, dto);

                event.setStatus(Status.SUCCESS);
                log.info("Outbox событие успешно отправлено: {}", event.getOutboxId());

            } catch (Exception e) {
                event.setStatus(Status.ERROR);
                log.error("Ошибка отправки Outbox события: {}", event.getOutboxId(), e);

            } finally {
                event.setLastAttempt(LocalDateTime.now());
                outboxRepository.save(event);
            }
        }
    }

    private String extractField(String json, String fieldName) {
        if (json == null) {
            return null;
        }
        java.util.regex.Matcher matcher = java.util.regex.Pattern
            .compile("\"" + fieldName + "\"\\s*:\\s*\"?([^\"]+)\"?")
            .matcher(json);
        return matcher.find() ? matcher.group(1) : null;
    }
}
