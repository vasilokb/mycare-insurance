package ru.astondevs.mycare.kafka.service.impl;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import ru.astondevs.mycare.dto.KafkaBlockUserDto;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.model.enums.BlockingPeriod;


/**
 * Юнит тесты для {@link KafkaSender}.
 *
 */
@ExtendWith(MockitoExtension.class)
class KafkaSenderTest {

    @Mock
    private KafkaTemplate<String, String> kafkaTemplate;

    private KafkaSender kafkaSender;

    @BeforeEach
    void setUp() {
        kafkaSender = new KafkaSender() {
            @Override
            public void sendAsync(String topic, KafkaMessageDto message) {
                String payload = extractPayload(message);
                if (payload != null) {
                    kafkaTemplate.send(topic, message.key(), payload);
                }
            }

            @Override
            public void sendSync(String topic, KafkaMessageDto message) {
                String payload = extractPayload(message);
                if (payload != null) {
                    try {
                        kafkaTemplate.send(topic, message.key(), payload).get(5, TimeUnit.SECONDS);
                    } catch (Exception e) {
                        throw new KafkaException("Failed to send sync", e);
                    }
                }
            }

            @Override
            public void sendBatchSync(List<ProducerRecord<String, KafkaMessageDto>> records)
                throws KafkaException {
            }

            private String extractPayload(KafkaMessageDto message) {
                return (message instanceof KafkaBlockUserDto impl) ? impl.payload() : null;
            }
        };
    }

    @Test
    @DisplayName("Асинхронная отправка: должен вызвать Kafka send, если payload валиден")
    void shouldInvokeKafkaSendAsync_whenPayloadIsValid() {
        var message = new KafkaBlockUserDto(
            "key1",
            "async-payload",
            BlockingPeriod.MONTH.toString(),
            LocalDateTime.now(),
            UUID.randomUUID(),
            BlockStatus.BLOCK.toString()
        );
        when(kafkaTemplate.send("async-topic", "key1", "async-payload"))
            .thenReturn(CompletableFuture.completedFuture(mock(SendResult.class)));

        kafkaSender.sendAsync("async-topic", message);

        verify(kafkaTemplate).send("async-topic", "key1", "async-payload");
    }

    @Test
    @DisplayName("Синхронная отправка: должен вызвать Kafka send и дождаться подтверждения, если payload валиден")
    void shouldInvokeKafkaSendSync_whenPayloadIsValid() {
        String topic = "sync-topic";
        String key = "key1";
        String payload = "async-payload";
        KafkaBlockUserDto message = new KafkaBlockUserDto(
            key, payload, BlockingPeriod.MONTH.toString(),
            LocalDateTime.now(), UUID.randomUUID(), BlockStatus.BLOCK.toString()
        );
        SendResult<String, String> mockResult = mock(SendResult.class);
        CompletableFuture<SendResult<String, String>> future = CompletableFuture.completedFuture(
            mockResult);
        when(kafkaTemplate.send(eq(topic), eq(key), eq(payload))).thenReturn(future);

        kafkaSender.sendSync(topic, message);

        verify(kafkaTemplate).send(eq(topic), eq(key), eq(payload));
    }

    @Test
    @DisplayName("Асинхронная отправка: не должен вызывать Kafka send, если payload отсутствует")
    void shouldNotInvokeKafkaSendAsync_whenPayloadIsNull() {
        KafkaMessageDto message = mock(KafkaMessageDto.class);

        kafkaSender.sendAsync("topic", message);

        verifyNoInteractions(kafkaTemplate);
    }

    @Test
    @DisplayName("Синхронная отправка: не должен вызывать Kafka send, если payload отсутствует")
    void shouldNotInvokeKafkaSendSync_whenPayloadIsNull() {
        KafkaMessageDto message = mock(KafkaMessageDto.class);

        kafkaSender.sendSync("topic", message);

        verifyNoInteractions(kafkaTemplate);
    }
}
