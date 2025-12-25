package ru.astondevs.mycare.kafka.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.KafkaException;
import org.springframework.retry.support.RetryTemplate;
import ru.astondevs.mycare.service.impl.KafkaPublisherServiceImpl;


/**
 * Конфигурация шаблона повторных попыток для Kafka-публикации.
 * <p>
 * Определяет {@link RetryTemplate}, используемый при отправке сообщений в Kafka, позволяя
 * обрабатывать временные ошибки, такие как {@link KafkaException} и
 * {@link JsonProcessingException}.
 * </p>
 *
 * <p>
 * Шаблон использует экспоненциальную стратегию ожидания между попытками: начальная задержка — 1000
 * мс, коэффициент увеличения — 2.0, максимальная задержка — 5000 мс. Максимальное количество
 * попыток — 3.
 * </p>
 *
 * <p>
 * Этот бин внедряется в {@link KafkaPublisherServiceImpl} для обеспечения надежной доставки
 * сообщений в Kafka.
 * </p>
 *
 * @author Ruslan Radevich
 */

@Configuration
public class RetryConfig {

    /**
     * Создает {@link RetryTemplate} для повторной отправки Kafka-сообщений.
     * <p>
     * Повторные попытки выполняются при возникновении следующих исключений:
     * <ul>
     *     <li>{@link KafkaException} — ошибка на уровне Kafka-брокера или клиента</li>
     *     <li>{@link JsonProcessingException} — ошибка при сериализации/десериализации JSON</li>
     * </ul>
     * </p>
     *
     * @return настроенный {@link RetryTemplate} с экспоненциальной стратегией ожидания
     */

    @Bean
    public RetryTemplate kafkaRetryTemplate() {
        return RetryTemplate.builder()
            .maxAttempts(3)
            .exponentialBackoff(1000, 2.0, 5000)
            .retryOn(KafkaException.class)
            .retryOn(JsonProcessingException.class)
            .build();
    }

}
