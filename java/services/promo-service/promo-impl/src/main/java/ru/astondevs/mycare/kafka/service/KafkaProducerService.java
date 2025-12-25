package ru.astondevs.mycare.kafka.service;

import reactor.core.publisher.Mono;

public interface KafkaProducerService {
    Mono<Void> sendMessage(String topic, String key, String message);
}
