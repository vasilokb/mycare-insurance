package ru.astondevs.mycare.kafkastarter.configuration.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mycare.kafka.producer")
@Getter
@Setter
public class KafkaProducerProperties {

    private String bootstrapServers;
    private String topic;
    private String transactionalId;
}
