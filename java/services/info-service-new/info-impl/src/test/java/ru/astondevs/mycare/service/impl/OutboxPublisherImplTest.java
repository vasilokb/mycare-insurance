package ru.astondevs.mycare.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.KafkaException;
import org.springframework.test.util.ReflectionTestUtils;
import ru.astondevs.mycare.dto.response.BlockResponseCreatedDto;
import ru.astondevs.mycare.dto.response.UpdateVacancyResponseDto;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.repository.OutboxEventRepository;
import ru.astondevs.mycare.service.KafkaPublisherService;
import ru.astondevs.mycare.util.TextConst;
import ru.astondevs.mycare.util.dto.request.OutboxEventDtoUtil;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class OutboxPublisherImplTest {

    @Mock
    private OutboxEventRepository outboxEventRepository;

    @Mock
    private KafkaPublisherService kafkaPublisherService;

    @InjectMocks
    private OutboxPublisherImpl outboxPublisher;

    @BeforeEach
    void setUp() {
        outboxPublisher.init();
        ReflectionTestUtils.setField(outboxPublisher, "blockTopic", "block-topic");
        ReflectionTestUtils.setField(outboxPublisher, "updateTopic", "update-topic");
    }

    @Test
    @DisplayName("Должен обработать BLOCK_CREATED_EVENT и пометить как обработанный")
    void shouldProcessBlockCreatedEventSuccessfully() throws Exception {
        UUID blockId = UUID.randomUUID();
        OutboxEvent event = OutboxEventDtoUtil.getOutboxEvent(blockId, TextConst.BLOCK_CREATED_EVENT);

        Mockito.when(outboxEventRepository.findByProcessedFalse()).thenReturn(List.of(event));

        Mockito.doAnswer(invocation -> {
            OutboxEvent e = invocation.getArgument(0);
            e.setProcessed(true);
            e.setProcessedAt(LocalDateTime.now());
            return null;
        }).when(kafkaPublisherService).publishEvent(
            Mockito.eq(event),
            Mockito.eq(BlockResponseCreatedDto.class),
            Mockito.any(),
            Mockito.eq("block-topic")
        );

        outboxPublisher.publishOutboxEvents();

        assertThat(event.isProcessed()).isTrue();
        assertThat(event.getProcessedAt()).isNotNull();
        Mockito.verify(outboxEventRepository).saveAndFlush(event);
    }

    @Test
    @DisplayName("Должен обработать VACANCY_UPDATED_EVENT и пометить как обработанный")
    void shouldProcessVacancyUpdatedEventSuccessfully() throws Exception {
        UUID vacancyId = UUID.randomUUID();
        OutboxEvent event = OutboxEventDtoUtil.getOutboxEvent(vacancyId, TextConst.VACANCY_UPDATED_EVENT);

        Mockito.when(outboxEventRepository.findByProcessedFalse()).thenReturn(List.of(event));

        Mockito.doAnswer(invocation -> {
            OutboxEvent e = invocation.getArgument(0);
            e.setProcessed(true);
            e.setProcessedAt(LocalDateTime.now());
            return null;
        }).when(kafkaPublisherService).publishEvent(
            Mockito.eq(event),
            Mockito.eq(UpdateVacancyResponseDto.class),
            Mockito.any(),
            Mockito.eq("update-topic")
        );

        outboxPublisher.publishOutboxEvents();

        assertThat(event.isProcessed()).isTrue();
        assertThat(event.getProcessedAt()).isNotNull();
        Mockito.verify(outboxEventRepository).saveAndFlush(event);
    }

    @Test
    @DisplayName("Не должен помечать как обработанный при KafkaException")
    void shouldNotMarkProcessedOnKafkaException() throws Exception {
        OutboxEvent event = OutboxEventDtoUtil.getOutboxEvent(UUID.randomUUID(), TextConst.BLOCK_CREATED_EVENT);
        Mockito.when(outboxEventRepository.findByProcessedFalse()).thenReturn(List.of(event));

        Mockito.doThrow(new KafkaException("Kafka unavailable")).when(kafkaPublisherService)
            .publishEvent(Mockito.any(), Mockito.any(), Mockito.any(), Mockito.any());

        outboxPublisher.publishOutboxEvents();

        assertThat(event.isProcessed()).isFalse();
        assertThat(event.getProcessedAt()).isNull();
        Mockito.verify(outboxEventRepository, Mockito.never()).saveAndFlush(Mockito.any());
    }

    @Test
    @DisplayName("Не должен публиковать, если событий нет")
    void shouldSkipIfNoEvents() {
        Mockito.when(outboxEventRepository.findByProcessedFalse()).thenReturn(List.of());

        outboxPublisher.publishOutboxEvents();

        Mockito.verifyNoInteractions(kafkaPublisherService);
        Mockito.verify(outboxEventRepository, Mockito.never()).saveAndFlush(Mockito.any());
    }
}
