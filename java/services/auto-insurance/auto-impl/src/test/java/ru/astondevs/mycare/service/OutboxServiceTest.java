package ru.astondevs.mycare.service;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.kafka.dto.ClaimNewStatusEvent;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.dto.NewInsuranceMessage;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.model.enums.OutboxStatus;
import ru.astondevs.mycare.outbox.OutboxService;
import ru.astondevs.mycare.repository.OutboxRepository;

@ExtendWith(MockitoExtension.class)
class OutboxServiceTest {

    @Mock
    ObjectMapper mapper;

    @Mock
    OutboxRepository repository;

    @Mock
    KafkaSender kafkaSender;

    @InjectMocks
    OutboxService service;

    @Test
    @DisplayName("корректно создается объект OutboxEvent и сохраняется в репозитории")
    void createAndSaveOutboxEvent() throws Exception {
        // Arrange
        KafkaMessageDto dto = mock(KafkaMessageDto.class);
        String topic = "topic";
        when(mapper.writeValueAsString(dto)).thenReturn("{json}");

        // Act
        service.createOutboxEvent(dto, topic);

        // Assert
        ArgumentCaptor<OutboxEvent> captor = ArgumentCaptor.forClass(OutboxEvent.class);
        verify(repository).save(captor.capture());
        OutboxEvent saved = captor.getValue();
        Assertions.assertEquals(topic, saved.getTopic());
        Assertions.assertEquals(OutboxStatus.PENDING, saved.getStatus());
        Assertions.assertEquals("{json}", saved.getPayload());
    }

    @Test
    @DisplayName("проверяет корректную работу метода processAll: подготовка, отправка в Kafka и изменение статуса на SENT")
    void successfulProcessingMarksEventsSent() throws Exception {
        // Arrange
        OutboxEvent event1 = new OutboxEvent();
        event1.setOutboxId(UUID.randomUUID());
        event1.setTopic("auto_insurance_created_events");
        event1.setPayload("{json1}");
        event1.setStatus(OutboxStatus.PENDING);

        OutboxEvent event2 = new OutboxEvent();
        event2.setOutboxId(UUID.randomUUID());
        event2.setTopic("auto_insurance_status_events");
        event2.setPayload("{json2}");
        event2.setStatus(OutboxStatus.PENDING);

        List<OutboxEvent> events = List.of(event1, event2);
        when(repository.findUnprocessedRecords()).thenReturn(events);
        when(mapper.readValue("{json1}", NewInsuranceMessage.class))
            .thenReturn(mock(NewInsuranceMessage.class));
        when(mapper.readValue("{json2}", ClaimNewStatusEvent.class))
            .thenReturn(mock(ClaimNewStatusEvent.class));
        doNothing().when(kafkaSender).sendBatchSync(anyList());

        // Act
        service.processAll();

        // Assert
        Assertions.assertEquals(OutboxStatus.SENT, event1.getStatus());
        Assertions.assertNotNull(event1.getProcessedAt());
        Assertions.assertEquals(OutboxStatus.SENT, event2.getStatus());
        Assertions.assertNotNull(event2.getProcessedAt());
        verify(repository).saveAll(events);
    }

    @Test
    @DisplayName("Если при десериализации payload выбрасывается исключение, то событие помечается как FAILED")
    void jsonParsingFailsMarksEventFailed() throws Exception {
        // Arrange
        OutboxEvent badEvent = new OutboxEvent();
        badEvent.setOutboxId(UUID.randomUUID());
        badEvent.setTopic("auto_insurance_created_events");
        badEvent.setPayload("{bad_json}");
        badEvent.setStatus(OutboxStatus.PENDING);
        when(repository.findUnprocessedRecords()).thenReturn(List.of(badEvent));
        when(mapper.readValue("{bad_json}", NewInsuranceMessage.class))
            .thenThrow(new com.fasterxml.jackson.core.JsonProcessingException("error") {});

        // Act
        service.processAll();

        // Assert
        Assertions.assertEquals(OutboxStatus.FAILED, badEvent.getStatus());
        Assertions.assertNotNull(badEvent.getProcessedAt());
        verify(repository).save(badEvent);
    }

    @Test
    @DisplayName("При возникновении KafkaException увеличивается retryCount на 1")
    void kafkaSendFailsRetriesEvent() throws Exception {
        // Arrange
        OutboxEvent event = new OutboxEvent();
        event.setOutboxId(UUID.randomUUID());
        event.setTopic("auto_insurance_created_events");
        event.setPayload("{}");
        event.setStatus(OutboxStatus.PENDING);
        event.setRetryCount(0);
        when(repository.findUnprocessedRecords()).thenReturn(List.of(event));
        when(mapper.readValue("{}", NewInsuranceMessage.class))
            .thenReturn(mock(NewInsuranceMessage.class));
        doThrow(new org.springframework.kafka.KafkaException("send fail"))
            .when(kafkaSender).sendBatchSync(anyList());

        // Act
        service.processAll();

        // Assert
        Assertions.assertEquals(1, event.getRetryCount());
        verify(repository, atLeastOnce()).save(event);
    }

    @Test
    @DisplayName("processAll() отлавливает исключение и вызывает handleFailedBatch")
    void whenProcessBatchThrowsHandledAndEventsFailed() {
        // Arrange
        OutboxEvent event1 = new OutboxEvent();
        event1.setOutboxId(UUID.randomUUID());
        event1.setTopic("auto_insurance_created_events");
        event1.setPayload("{json1}");
        event1.setStatus(OutboxStatus.PENDING);

        OutboxEvent event2 = new OutboxEvent();
        event2.setOutboxId(UUID.randomUUID());
        event2.setTopic("auto_insurance_status_events");
        event2.setPayload("{json2}");
        event2.setStatus(OutboxStatus.PENDING);

        List<OutboxEvent> batch = List.of(event1, event2);
        when(repository.findUnprocessedRecords()).thenReturn(batch);

        OutboxService spyService = spy(service);
        doThrow(new RuntimeException("Simulated failure"))
            .when(spyService).processBatch(anyList());

        // Act
        spyService.processAll();

        // Assert
        Assertions.assertEquals(OutboxStatus.FAILED, event1.getStatus());
        Assertions.assertEquals(OutboxStatus.FAILED, event2.getStatus());
        verify(repository).save(event1);
        verify(repository).save(event2);
    }
}
