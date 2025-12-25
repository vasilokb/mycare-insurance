package ru.astondevs.mycare.kafkastarter.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.errors.AuthorizationException;
import org.apache.kafka.common.errors.OutOfOrderSequenceException;
import org.apache.kafka.common.errors.ProducerFencedException;
import ru.astondevs.mycare.kafkastarter.exception.KafkaProducerException;
import ru.astondevs.mycare.kafkastarter.service.api.KafkaProducerServiceApi;

@Slf4j
@RequiredArgsConstructor
public class KafkaProducerServiceApiImpl<K, V> implements KafkaProducerServiceApi<K, V> {

    private final KafkaProducer<K, V> kafkaIdempotentProducer;

    @Override
    public void sendIdempotentMessage(String topic, V message) {
        try {
            kafkaIdempotentProducer.initTransactions();
            log.info("Begin kafka sending message transaction");
            kafkaIdempotentProducer.beginTransaction();
            log.info("Sending message {} to topic {}", message.toString(), topic);
            kafkaIdempotentProducer.send(new ProducerRecord<>(topic, message));
            log.info("Commit kafka sending message transaction");
            kafkaIdempotentProducer.commitTransaction();
        } catch (ProducerFencedException | OutOfOrderSequenceException | AuthorizationException e) {
            log.error("Kafka can't send message to topic by the reason {}", e.getMessage());
            kafkaIdempotentProducer.close();
        } catch (KafkaProducerException e) {
            log.error("Transactional closed by the reason {}", e.getMessage());
            kafkaIdempotentProducer.abortTransaction();
        }
        kafkaIdempotentProducer.close();
        log.info("Transaction successfully closed, message was sent");
    }
}
