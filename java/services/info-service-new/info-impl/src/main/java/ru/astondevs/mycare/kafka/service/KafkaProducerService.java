package ru.astondevs.mycare.kafka.service;

public interface KafkaProducerService {
    void sendMessage(String topic, String key, String message);
}
