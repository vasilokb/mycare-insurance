package ru.astondevs.mycare.kafka.config;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;

@Configuration
@RequiredArgsConstructor
public class KafkaTopicConfig {

    private final KafkaProperties kafkaProperties;

    /**
     * Создаёт топики Kafka на основании конфигурации, указанной в {@link KafkaProperties}.
     * <p>
     * Каждый топик создаётся с одной партицией и одним реплицированием. Топики берутся из карты
     * {@code kafkaProperties.getProducer().getTopicNames()}, где значения представляют собой имена
     * топиков.
     * </p>
     *
     * @return объект {@link KafkaAdmin.NewTopics}, содержащий все сконфигурированные топики Kafka
     */

    @Bean
    public KafkaAdmin.NewTopics topics() {
        return new KafkaAdmin.NewTopics(
            kafkaProperties.getProducer().getTopicNames().values().stream()
                .map(topicName -> TopicBuilder
                    .name(topicName)
                    .partitions(1)
                    .replicas(1)
                    .build())
                .toArray(NewTopic[]::new)
        );
    }
}