package ru.astondevs.mycare.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.kafka.KafkaException;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.dto.KafkaUpdateVacancyDto;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.UpdateVacancyResponseDto;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.repository.OutboxEventRepository;
import ru.astondevs.mycare.service.EventProcessor;
import ru.astondevs.mycare.service.KafkaPublisherService;
import ru.astondevs.mycare.service.OutboxPublisher;
import ru.astondevs.mycare.util.TextConst;

@Slf4j
@EnableRetry
@Service
@RequiredArgsConstructor
@EnableConfigurationProperties(KafkaProperties.class)
public class OutboxPublisherImpl implements OutboxPublisher {

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaPublisherService kafkaPublisherService;
    private Map<String, EventProcessor> processors;


    @Value("${mycare.kafka.producer.topicNames.block}")
    private String blockTopic;

    @Value("${mycare.kafka.producer.topicNames.update}")
    private String updateTopic;


    @PostConstruct
    public void init() {
        processors = Map.of(
            TextConst.BLOCK_CREATED_EVENT, event -> kafkaPublisherService.publishEvent(
                event,
                BlockResponseCreatedDto.class,
                dto -> new KafkaBlockUserDto(
                    event.getAggregateId().toString(),
                    event.getEventPayload(),
                    Optional.ofNullable(dto.blockingPeriod()).map(Object::toString).orElse(null),
                    dto.operationDateTime(),
                    dto.userId(),
                    dto.blockStatus().toString()
                ),
                blockTopic
            ),
            TextConst.VACANCY_UPDATED_EVENT, event -> kafkaPublisherService.publishEvent(
                event,
                UpdateVacancyResponseDto.class,
                dto -> new KafkaUpdateVacancyDto(
                    event.getAggregateId().toString(),
                    event.getEventPayload(),
                    dto.vacancyId()
                ),
                updateTopic
            )
        );
    }

    /**
     * Периодически извлекает необработанные события из Outbox-таблицы и публикует их в Kafka.
     * <p>
     * Метод запускается каждые 35 секунд и выполняется в рамках транзакции. После успешной отправки
     * события помечаются как обработанные и сохраняются в базу. В случае ошибки событие остаётся
     * необработанным и будет повторно обработано при следующем запуске.
     * </p>
     *
     * @throws KafkaException если возникает ошибка при отправке сообщения в Kafka
     */

    @Scheduled(fixedDelay = 35000)
    @Transactional
    @Override
    public void publishOutboxEvents() {
        outboxEventRepository.findByProcessedFalse().forEach(event -> {
            try {
                processors.get(event.getEventType()).process(event);
                markAsProcessed(event);
            } catch (JsonProcessingException e) {
                log.error("Ошибка сериализации JSON для события ID: {}", event.getId(), e);
            } catch (KafkaException e) {
                log.error("Ошибка отправки Kafka-сообщения для события ID: {}", event.getId(), e);
            } catch (Exception e) {
                log.error("Непредвиденная ошибка при обработке события ID: {}", event.getId(), e);
            }
        });
    }

    private void markAsProcessed(OutboxEvent event) {
        event.setProcessed(true);
        event.setProcessedAt(LocalDateTime.now());
        outboxEventRepository.saveAndFlush(event);
    }

}





