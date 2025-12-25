package ru.astondevs.mycare.util.constants;

import lombok.experimental.UtilityClass;

/**
 * Инфраструктурные константы для взаимодействия с Apache Kafka.
 * <p>
 * Содержит зарезервированные ключи заголовков, используемые фреймворком Kafka.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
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
