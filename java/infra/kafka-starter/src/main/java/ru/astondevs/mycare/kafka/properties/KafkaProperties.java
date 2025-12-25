package ru.astondevs.mycare.kafka.properties;


import java.util.List;
import java.util.Map;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Бин с конфигурационными свойствами Kafka
 *
 * <p>
 * Этот класс сопоставляет относящиеся к Kafka конфигурационные свойства из application.properties
 * (application.yml) к полям класса. Актуальные значения сканируются по префиксу "mycare.kafka".
 * </p>
 *
 * @author Mikhail Snikhovskii
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "mycare.kafka")
public class KafkaProperties {

    private String bootstrapServers;
    private Producer producer;
    private Consumer consumer;
    private ErrorHandling errorHandling;

    @Data
    public static class Producer {

        private Map<String, String> topicNames;

    }

    @Data
    public static class Consumer {

        private Map<String, String> topicNames;

    }

    @Data
    public static class ErrorHandling {

        private boolean enable = false;
        private List<Class<? extends Exception>> notRetryableExceptions;
        private List<Class<? extends Exception>> retryableExceptions;
        private DeadLetterQueue deadLetterQueue;
        private int maxAttempts = 3;
        private long interval = 3000;

        @Data
        public static class DeadLetterQueue {

            private String topicName;
            private int partition = 0;
        }
    }

}
