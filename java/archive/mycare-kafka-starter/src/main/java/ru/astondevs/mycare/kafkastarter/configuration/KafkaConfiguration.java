package ru.astondevs.mycare.kafkastarter.configuration;

import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import ru.astondevs.mycare.kafkastarter.configuration.properties.KafkaProducerProperties;
import ru.astondevs.mycare.kafkastarter.configuration.serializer.CustomJsonSerializer;
import ru.astondevs.mycare.kafkastarter.service.KafkaProducerServiceApiImpl;
import ru.astondevs.mycare.kafkastarter.service.api.KafkaProducerServiceApi;

@AutoConfiguration
@ComponentScan("ru.astondevs.mycare.kafkastarter")
@EnableConfigurationProperties(KafkaProducerProperties.class)
@RequiredArgsConstructor
public class KafkaConfiguration {

    private final KafkaProducerProperties kafkaProducerProperties;

    @Bean
    @ConditionalOnBean(KafkaProducer.class)
    public KafkaProducer<Object, Object> kafkaIdempotentProducer() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaProducerProperties.getBootstrapServers());
        props.put(ProducerConfig.ENABLE_IDEMPOTENCE_CONFIG, "true");
        props.put(ProducerConfig.ACKS_CONFIG, "all");
        props.put(ProducerConfig.TRANSACTIONAL_ID_CONFIG, kafkaProducerProperties.getTransactionalId());
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, CustomJsonSerializer.class);
        return new KafkaProducer<>(props);
    }

    @Bean
    @ConditionalOnClass(KafkaProducerServiceApi.class)
    public KafkaProducerServiceApi<Object, Object> kafkaProducerServiceApi() {
        return new KafkaProducerServiceApiImpl<>(kafkaIdempotentProducer());
    }

}
