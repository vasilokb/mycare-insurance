package ru.astondevs.mycare.kafkastarter.util;

import lombok.experimental.UtilityClass;
import java.util.Map;

/**
 * Вспомогательный утилитарный класс для работы с конфигурацией Kafka.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class KafkaStarterUtils {

    /**
     * Безопасно добавляет значение в карту конфигурации, только если оно не {@code null}.
     * <p>
     * Этот метод критически важен для предотвращения {@link NullPointerException}
     * или {@link org.apache.kafka.common.config.ConfigException} при инициализации
     * клиентов Kafka (Producer, Consumer, Admin). Стандартные клиенты Kafka часто
     * не допускают {@code null} в качестве значений конфигурации, даже если
     * ключи присутствуют в карте.
     *
     * @param map   Целевая карта свойств (конфигурация), в которую будет добавлена запись.
     * Не должна быть {@code null}.
     * @param key   Ключ конфигурационного свойства (например, из {@link org.apache.kafka.clients.consumer.ConsumerConfig}).
     * @param value Значение свойства. Если {@code null}, действие будет пропущено.
     */
    public static void addIfNotNull(
        Map<String, Object> map,
        String key,
        Object value
    ) {
        if (value != null) {
            map.put(key, value);
        }
    }
}
