package ru.astondevs.mycare.kafka.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.KafkaException;
import org.springframework.retry.RetryCallback;
import org.springframework.retry.RetryContext;
import org.springframework.retry.support.RetryTemplate;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.entity.OutboxEvent;
import ru.astondevs.mycare.service.impl.KafkaPublisherServiceImpl;
import ru.astondevs.mycare.util.dto.request.KafkaBlockUserDtoUtil;

/**
 * Юнит тесты для {@link KafkaPublisherServiceImpl}.
 *
 */
@ExtendWith(MockitoExtension.class)
class KafkaPublisherServiceImplTest {

    @Mock
    private KafkaSender kafkaSender;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private RetryTemplate retryTemplate;

    @InjectMocks
    private KafkaPublisherServiceImpl kafkaPublisherService;

    private OutboxEvent event;

    @BeforeEach
    void setUp() {
        event = new OutboxEvent();
        event.setId(UUID.randomUUID());
        event.setEventPayload("{\"key\":\"user-block-key\"}");
    }

    @Test
    @DisplayName("Должен успешно опубликовать KafkaBlockUserDto")
    void shouldPublishEventSuccessfully_whenPayloadIsValid() throws Exception {
        KafkaBlockUserDto dto = KafkaBlockUserDtoUtil.getKafkaBlockUserDto();
        when(objectMapper.readValue(event.getEventPayload(), KafkaBlockUserDto.class)).thenReturn(
            dto);
        when(retryTemplate.execute(any())).thenAnswer(invocation -> {
            RetryCallback<Void, Exception> callback = invocation.getArgument(0);
            return callback.doWithRetry(null);
        });

        kafkaPublisherService.publishEvent(event, KafkaBlockUserDto.class, d -> d,
            "block-user-topic");

        verify(kafkaSender).sendSync("block-user-topic", dto);
    }

    @Test
    @DisplayName("Должен выбросить JsonProcessingException при некорректном JSON")
    void shouldThrowJsonProcessingException_whenPayloadIsInvalid() throws Exception {
        event.setEventPayload("invalid-json");
        RetryContext mockContext = mock(RetryContext.class);
        when(mockContext.getRetryCount()).thenReturn(0);
        when(objectMapper.readValue(anyString(), eq(KafkaBlockUserDto.class)))
            .thenThrow(new JsonProcessingException("JSON error") {
            });
        when(retryTemplate.execute(any())).thenAnswer(invocation -> {
            RetryCallback<Void, Exception> callback = invocation.getArgument(0);
            return callback.doWithRetry(mockContext);
        });

        assertThrows(JsonProcessingException.class, () ->
            kafkaPublisherService.publishEvent(event, KafkaBlockUserDto.class, d -> d,
                "block-user-topic"));
    }

    @Test
    @DisplayName("Должен выбросить KafkaException при ошибке отправки")
    void shouldThrowKafkaException_whenKafkaSendFails() throws Exception {
        KafkaBlockUserDto dto = KafkaBlockUserDtoUtil.getKafkaBlockUserDto();
        RetryContext mockContext = mock(RetryContext.class);
        when(mockContext.getRetryCount()).thenReturn(0);
        when(objectMapper.readValue(event.getEventPayload(), KafkaBlockUserDto.class)).thenReturn(
            dto);
        when(retryTemplate.execute(any())).thenAnswer(invocation -> {
            RetryCallback<Void, Exception> callback = invocation.getArgument(0);
            return callback.doWithRetry(mockContext);
        });
        doThrow(new KafkaException("Kafka error")).when(kafkaSender).sendSync(anyString(), any());

        assertThrows(KafkaException.class, () ->
            kafkaPublisherService.publishEvent(event, KafkaBlockUserDto.class, d -> d,
                "block-user-topic"));
    }
}
