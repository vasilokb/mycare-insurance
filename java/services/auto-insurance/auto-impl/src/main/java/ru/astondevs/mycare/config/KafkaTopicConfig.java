package ru.astondevs.mycare.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;

/**
 * @author Mikhail Snikhovskii
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class KafkaTopicConfig {

    private final KafkaProperties properties;

    @Bean
    public KafkaAdmin.NewTopics topics() {
        return new KafkaAdmin.NewTopics(
            properties.getProducer().getTopicNames().values().stream()
                .map(topicName -> TopicBuilder
                    .name(topicName)
                    .partitions(1)
                    .replicas(1)
                    .build())
                .toArray(NewTopic[]::new)
        );
    }
}
