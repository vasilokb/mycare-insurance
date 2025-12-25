package ru.astondevs.mycare.util.constants;

import lombok.experimental.UtilityClass;

/**
 * Утилитарный класс, содержащий константы для системы мониторинга и логирования.
 * <p>
 * Централизует строковые литералы (ключевые слова), используемые для маркировки метрик (Micrometer),
 * обогащения контекста логов (MDC) или атрибутов трассировки (OpenTelemetry).
 * Использование констант предотвращает появление "магических строк" и опечаток в коде инструментов observability.
 */
@UtilityClass
public class MetricConstants {

    /**
     * Стандартные ключи тегов (Labels/Tags).
     * <p>
     * Эти константы представляют собой <i>имена полей</i>, а не их значения.
     * Используются для добавления метаданных к событиям Kafka и ошибкам обработки.
     */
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
