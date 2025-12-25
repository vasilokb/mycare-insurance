package ru.astondevs.mycare.util.constants;

import lombok.experimental.UtilityClass;

/**
 * Константы, определяющие контракт работы механизма Transactional Outbox.
 * <p>
 * Содержит специфические ключи заголовков, имена метрик и значения тегов,
 * используемые исключительно в консьюмерах и листенерах Outbox-процесса.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class OutboxConstants {

    /**
     * Ключ заголовка Kafka, содержащий уникальный ID события из таблицы outbox.
     * Критически важен для обеспечения идемпотентности и связи с БД.
     */
    public static final String HEADER_OUTBOX_ID = "outbox_id";

    /**
     * Лимит длины Stack Trace (в символах), сохраняемого в БД при ошибке.
     * <p>
     * Значение <b>500</b> выбрано как компромисс между информативностью для отладки
     * и экономией места в колонке таблицы (а также в логах).
     */
    public static final int MAX_STACK_TRACE_LENGTH = 500;

    /** Реестр имен бизнес-метрик для Outbox. */
    public static final class Metrics {

        /**
         * Имя счетчика успешных изоляций "отравленных" сообщений.
         * Сигнализирует о том, что бизнес-ошибка локализована и не влияет на поток.
         */
        public static final String EVENT_ISOLATED = "business.outbox.event.isolated";

        /**
         * Имя счетчика фатальных сбоев механизма DLT.
         * Сигнализирует о невозможности даже зафиксировать ошибку (например, отказ БД).
         */
        public static final String DLT_FAILURE = "business.outbox.dlt.system_failure";

        /**
         * Имя счетчика успешных подтверждений (Acknowledgments).
         * <p>
         * Инкрементируется, когда событие успешно найдено по ID и переведено в статус SENT.
         */
        public static final String EVENT_ACKNOWLEDGED = "business.outbox.event.acknowledged";

        /**
         * Имя счетчика критических ошибок при подтверждении.
         * <p>
         * Сигнализирует о сбоях в логике Acknowledger'а (неконсистентность данных, падение БД, баги).
         */
        public static final String ACK_FAILURE = "business.outbox.ack.failure";
    }

    /**
     * Стандартизированные значения тегов (Tag Values).
     * Используются для классификации ошибок в системах мониторинга.
     */
    public static final class TagValues {

        /**
         * Значение тега, указывающее на логическую ошибку обработки сообщения ("Poison Pill").
         */
        public static final String POISON_PILL = "PoisonPill";

        /**
         * Значение тега, указывающее на отсутствие обязательных метаданных (заголовков).
         */
        public static final String MISSING_HEADER = "MissingHeaderError";

        /**
         * Значение тега 'reason', указывающее на нарушение логической целостности данных.
         * <p>
         * Возникает в ситуации "Зомби-события": заголовок Kafka содержит ID,
         * который физически отсутствует в таблице outbox или находится в недопустимом статусе.
         */
        public static final String DB_INCONSISTENCY = "db_inconsistency";

        /**
         * Значение тега 'reason' для всех непредвиденных исключений (Runtime Exceptions).
         * <p>
         * Используется как категория по умолчанию (Catch-All) для ошибок,
         * которые не были классифицированы как бизнес-логические (например, NPE или SQL Exception).
         */
        public static final String UNEXPECTED_EXCEPTION = "exception";

        /**
         * Значение-заглушка для отсутствующих метаданных.
         * <p>
         * Используется в тегах метрик, чтобы избежать значения {@code null} или пустой строки,
         * если, например, не удалось извлечь имя исходного топика из заголовков.
         */
        public static final String UNKNOWN = "unknown";
    }
}
