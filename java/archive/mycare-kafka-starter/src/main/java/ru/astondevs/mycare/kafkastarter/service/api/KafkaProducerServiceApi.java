package ru.astondevs.mycare.kafkastarter.service.api;

public interface KafkaProducerServiceApi<K, V> {

    void sendIdempotentMessage(String topic, V message);
}
