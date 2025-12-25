package ru.astondevs.mycare.config;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Конфигурация Kafka для создания необходимых бинов,
 * которые требуются {@code KafkaConfiguration} из {@code kafka-starter}.
 * Без этого бина приложение не запустится с ошибкой:
 * {@code No qualifying bean of type 'ConsumerFactory<String String>' available}.
 */
@Configuration
@Profile("!test")
public class KafkaConfig {

    /**
     * Создает {@code ConsumerFactory<String String>} для {@code KafkaConfiguration} из {@code kafka-starter}.
     * Этот бин требуется для создания {@code containerFactory} в {@code KafkaConfiguration}.
     */
    @Bean
    @ConditionalOnMissingBean(name = "consumerFactory")
    public ConsumerFactory<String, String> consumerFactory(
            @Value("${spring.kafka.bootstrap-servers:localhost:9092}") String bootstrapServers,
            @Value("${spring.kafka.consumer.group-id:default-group}") String groupId) {

        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        configProps.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);
        configProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "latest");

        return new DefaultKafkaConsumerFactory<>(configProps);
    }
}
