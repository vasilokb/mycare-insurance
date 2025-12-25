package ru.astondevs.mycare.util.constants;

import lombok.experimental.UtilityClass;

/**
 * Утилитарный класс, содержащий общие константы для работы с Apache Kafka.
 * <p>
 * Определяет ключи стандартных заголовков, используемых фреймворком (Spring Kafka)
 * при обработке ошибок и маршрутизации сообщений в Dead Letter Topic (DLT).
 *
 * @author Ivan Sakharov
 * @since 12/18/2025
 */
@UtilityClass
public class KafkaConstants {

    /** Заголовки, автоматически добавляемые Kafka при перекладке сообщения в DLT. */
    public static final class DltHeaders {

        /** Заголовок, содержащий имя топика, в котором возникла ошибка. */
        public static final String ORIGINAL_TOPIC = "kafka_dlt-original-topic";

        /** Заголовок, содержащий сообщение исключения. */
        public static final String EXCEPTION_MESSAGE = "kafka_dlt-exception-message";

        /** Заголовок, содержащий полный стек-трейс ошибки (может быть усечен). */
        public static final String EXCEPTION_STACKTRACE = "kafka_dlt-exception-stacktrace";
    }
}
