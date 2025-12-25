package ru.astondevs.mycare.kafka.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.kafka.KafkaException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import ru.astondevs.mycare.kafka.dto.KafkaMessageDto;

/**
 * Стандартная реализация интерфейса по отправке сообщений в Кафку.
 *
 * @author Mikhail Snikhovskii
 */
@Slf4j
public class DefaultKafkaSender implements KafkaSender {

  private final KafkaTemplate<String, KafkaMessageDto> kafkaTemplate;

  private static final long KAFKA_TIMEOUT_MS = 5000; // 5 секунд

  public DefaultKafkaSender(KafkaTemplate<String, KafkaMessageDto> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  /**
   * Синхронная отправка батча сообщений в Kafka
   *
   * @param records список сообщений для отправки
   * @throws KafkaException если произошла ошибка при отправке
   */
  public void sendBatchSync(List<ProducerRecord<String, KafkaMessageDto>> records) {
    if (records == null || records.isEmpty()) {
      return;
    }

    List<CompletableFuture<SendResult<String, KafkaMessageDto>>> futures = records.stream()
        .map(producerRecord -> CompletableFuture.supplyAsync(() -> {
          try {
            return kafkaTemplate.send(producerRecord).get(KAFKA_TIMEOUT_MS, TimeUnit.MILLISECONDS);
          } catch (ExecutionException | TimeoutException e) {
            throw new KafkaException("Failed to send message to topic " + producerRecord.topic(),
                e);
          } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new KafkaException("Kafka send interrupted", e);
          }
        }))
        .toList();

    // Ожидаем завершения всех отправок
    CompletableFuture<Void> allFutures = CompletableFuture.allOf(
        futures.toArray(new CompletableFuture[0])
    );

    try {
      allFutures.get(KAFKA_TIMEOUT_MS * records.size(), TimeUnit.MILLISECONDS);
    } catch (ExecutionException | TimeoutException e) {
      throw new KafkaException("Failed to send batch to Kafka", e);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new KafkaException("Kafka send interrupted", e);
    }
  }


  @Override
  public void sendAsync(String topic, KafkaMessageDto message) {
    CompletableFuture<SendResult<String, KafkaMessageDto>> sent = kafkaTemplate
        .send(topic, message.key(), message);
    sent.whenComplete((result, exception) -> {
      if (exception == null) {
        log.info("Async Kafka message sent : {} - {}",
            message, result.getRecordMetadata());
      } else {
        log.error("Async Kafka send failed by cause : {}", exception.getMessage());
      }
    });
  }

  @Override
  public void sendSync(String topic, KafkaMessageDto message) throws KafkaException {
    try {
      SendResult<String, KafkaMessageDto> result = kafkaTemplate.send(
          topic, message.key(), message).get();
      log.info("Sync Kafka message sent: {}", result.getRecordMetadata());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new KafkaException("Kafka send interrupted", e);
    } catch (Exception e) {
      log.error("Sync Kafka send failed by cause: {}", e.getMessage());
      throw new KafkaException("Failed to send message synchronously", e);
    }
  }
}
