package ru.astondevs.mycare.util.constants;

import lombok.experimental.UtilityClass;

/**
 * Глобальный реестр ключей метрик для Micrometer.
 * <p>
 * Обеспечивает единый контракт именования тегов во всех микросервисах экосистемы.
 * Это позволяет строить агрегированные дашборды в Grafana, используя общие фильтры
 * (например, по 'topic' или 'error_type').
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class MetricConstants {

    /** Стандартные ключи тегов. */
    public static final class Tags {

        /** Имя топика Kafka, к которому относится событие. */
        public static final String TOPIC = "topic";

        /** Номер партиции Kafka. */
        public static final String PARTITION = "partition";

        /** Оффсет сообщения Kafka. */
        public static final String OFFSET = "offset";

        /** Текст сообщения об ошибке (для логов). */
        public static final String ERROR_MESSAGE = "errorMessage";

        /** Статус обработки или сущности. */
        public static final String STATUS = "status";

        /** Тип ошибки (класс исключения или бизнес-код). */
        public static final String ERROR_TYPE = "error_type";

        /** Человекочитаемая причина ошибки или действия. */
        public static final String REASON = "reason";

        /** Имя исходного топика (используется в DLT для трассировки источника проблемы). */
        public static final String ORIGINAL_TOPIC = "original_topic";
    }
}
