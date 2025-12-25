package ru.astondevs.mycare.kafkastarter.properties.topic;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;

/**
 * Определяет конфигурационные свойства для одного топика Kafka,
 * который может быть создан автоматически при старте приложения.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
public class TopicProperties {

    /**
     * Флаг для включения/выключения создания этого конкретного топика.
     * Позволяет временно отключать создание отдельных топиков, не удаляя их из конфигурации.
     */
    private boolean enabled = true;

    /**
     * Имя создаваемого топика.
     */
    private String name;

    /**
     * Количество партиций для топика.
     * Если не указано ({@code null}), будет использовано значение по умолчанию брокера Kafka.
     */
    private Integer partitions;

    /**
     * Фактор репликации для топика.
     * Определяет, на скольких брокерах будет храниться каждая партиция.
     * Если не указано ({@code null}), будет использовано значение по умолчанию брокера.
     */
    private Short replicas;

    /**
     * Карта с дополнительными конфигурационными параметрами топика.
     * Позволяет задавать любые нативные свойства Kafka, например, {@code 'retention.ms'}
     * или {@code 'min.insync.replicas'}.
     * <p>
     * Пример в .yml:
     * <pre>{@code
     * configs:
     * retention.ms: "604800000"
     * min.insync.replicas: "2"
     * }</pre>
     */
    private Map<String, String> configs = new HashMap<>();
}
