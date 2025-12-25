package ru.astondevs.mycare.kafkastarter.properties.producer;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import ru.astondevs.mycare.kafkastarter.properties.validator.ProducerValidationGroup;

/**
 * Определяет конфигурационные свойства для "строгого" Kafka-продюсера.
 * <p>
 * Этот класс содержит настройки, обеспечивающие максимальные гарантии доставки сообщений
 * ("exactly-once" семантика), включая идемпотентность и возможность участия в транзакциях.
 * Предназначен для критически важных бизнес-операций.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
public class StrictProducerProperties {

    /**
     * Включает или отключает создание бинов для этого продюсера.
     */
    private boolean enabled;

    /**
     * Список хостов и портов брокеров Kafka (bootstrap servers). Обязательное поле.
     */
    @NotBlank(
        message = "starter.kafka.strict-producer.bootstrap-servers must be provided",
        groups = ProducerValidationGroup.class
    )
    private String bootstrapServers;

    /**
     * Класс-сериализатор для ключей сообщений.
     */
    private String keySerializer = "org.apache.kafka.common.serialization.StringSerializer";

    /**
     * Класс-сериализатор для значений сообщений.
     */
    private String valueSerializer = "org.springframework.kafka.support.serializer.JsonSerializer";

    /**
     * Уровень подтверждения. 'all' означает, что лидер дождется подтверждения от всех
     * синхронизированных реплик, обеспечивая максимальную надежность.
     */
    private String acks = "all";

    /**
     * Максимальное время, которое продюсер будет пытаться доставить сообщение,
     * включая повторные попытки.
     */
    private String deliveryTimeoutMs = "120000";

    /**
     * Задержка перед отправкой батча. '0' минимизирует задержку для каждой отправки,
     * что оптимально для сценариев "запрос-ответ".
     */
    private String lingerMs = "0";

    /**
     * Таймаут для одного запроса к брокеру.
     * Должен быть меньше, чем deliveryTimeoutMs.
     */
    private String requestTimeoutMs = "30000";

    /**
     * Включает идемпотентность продюсера, что гарантирует, что сообщения не будут
     * дублироваться в Kafka при повторных отправках. Включено по умолчанию.
     */
    private boolean enableIdempotence = true;

    /**
     * Максимальное количество "неподтвержденных" запросов на одно соединение.
     * Для идемпотентности это значение ОБЯЗАНО быть '1' для сохранения порядка сообщений.
     */
    private int maxInFlightRequestsPerConnection = 1;

    /**
     * Префикс для уникального транзакционного ID. Если это свойство задано,
     * продюсер будет способен участвовать в Kafka-транзакциях.
     * Разработчик должен обеспечить уникальность итогового ID для каждого экземпляра сервиса.
     */
    private String transactionIdPrefix;

    /**
     * Количество повторных попыток отправки. При включенной идемпотентности,
     * Kafka-клиент по умолчанию устанавливает это значение в Integer.MAX_VALUE.
     */
    private Integer retries;
}
