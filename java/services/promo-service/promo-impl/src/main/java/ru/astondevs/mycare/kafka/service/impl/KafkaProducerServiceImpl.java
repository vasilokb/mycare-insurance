package ru.astondevs.mycare.kafka.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.kafka.service.KafkaProducerService;

@Service
@RequiredArgsConstructor
public class KafkaProducerServiceImpl implements KafkaProducerService {
  private final KafkaTemplate<String, String> kafkaTemplate;

  @Override
  public Mono<Void> sendMessage(String topic, String key, String message) {
    return Mono.fromFuture(()->kafkaTemplate.send(topic, key, message))
        .then()
        .onErrorMap(ex -> new RuntimeException("Ошибка при отправке Kafka-сообщения",ex));

  }
}
