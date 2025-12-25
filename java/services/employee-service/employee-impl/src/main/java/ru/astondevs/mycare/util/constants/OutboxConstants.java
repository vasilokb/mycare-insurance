package ru.astondevs.mycare.util.constants;

import lombok.experimental.UtilityClass;

/**
 * Утилитарный класс, содержащий константы для реализации и мониторинга паттерна <b>Transactional
 * Outbox</b>.
 * <p>
 * Данный класс централизует конфигурационные параметры, имена метрик и стандартизированные коды
 * ошибок, обеспечивая согласованность между компонентами отправки (Publisher), подтверждения
 * (Acknowledger) и обработки ошибок (DLT/Retry).
 *
 * @author Ivan Sakharov
 * @since 12/18/2025
 */
@UtilityClass
public class OutboxConstants {

    /**
     * Имя заголовка Kafka (Header Key), содержащего уникальный идентификатор события (UUID) из
     * таблицы Outbox.
     * <p>
     * <b>Назначение:</b>
     * <ul>
     * <li>Обеспечение идемпотентности на стороне потребителя (дедупликация).</li>
     * <li>Связывание асинхронного события Kafka с конкретной записью в реляционной БД.</li>
     * <li>Использование в механизме подтверждения (Ack) для обновления статуса записи.</li>
     * </ul>
     */
    public static final String HEADER_OUTBOX_ID = "outbox_id";

    /**
     * Максимальная длина Stack Trace (в символах), сохраняемого в БД или логах при ошибке
     * обработки.
     * <p>
     * Значение <b>500</b> выбрано как компромисс:
     * <ul>
     * <li>Достаточно для сохранения типа исключения и места возникновения (верхние строки стека).</li>
     * <li>Предотвращает переполнение колонок типа VARCHAR/TEXT в БД.</li>
     * <li>Экономит место в хранилищах логов (ELK/Loki).</li>
     * </ul>
     */
    public static final int MAX_STACK_TRACE_LENGTH = 500;

    /**
     * Реестр имен бизнес-метрик (Metric Names) для мониторинга Outbox-процессов.
     * <p>
     * Используются для регистрации счетчиков (Counter) в системе Micrometer/Prometheus.
     */
    public static final class Metrics {

        /**
         * Имя счетчика успешных изоляций "отравленных" сообщений. Сигнализирует о том, что
         * бизнес-ошибка локализована и не влияет на поток.
         */
        public static final String EVENT_ISOLATED = "business.outbox.event.isolated";

        /**
         * Имя счетчика фатальных сбоев механизма DLT. Сигнализирует о невозможности даже
         * зафиксировать ошибку (например, отказ БД).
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
         * Сигнализирует о сбоях в логике Acknowledger'а (неконсистентность данных, падение БД,
         * баги).
         */
        public static final String ACK_FAILURE = "business.outbox.ack.failure";

        /**
         * Имя счетчика нефатальных сбоев механизма DLT. Когда мы не можем обратиться к БД,
         * но логируем и обрабатываем событие.
         */
        public static final String DLT_DISCARDED = "business.outbox.dlt.discarded";
    }

    /**
     * Стандартизированные значения тегов (Tag Values) для метрик.
     * <p>
     * Используются для категоризации ошибок (Labeling) в системах мониторинга (Grafana). Позволяют
     * группировать метрики по типу проблемы, а не по конкретному тексту ошибки.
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
         * Возникает в ситуации "Зомби-события": заголовок Kafka содержит ID, который физически
         * отсутствует в таблице outbox или находится в недопустимом статусе.
         */
        public static final String DB_INCONSISTENCY = "db_inconsistency";

        /**
         * Значение тега 'reason' для всех непредвиденных исключений (Runtime Exceptions).
         * <p>
         * Используется как категория по умолчанию (Catch-All) для ошибок, которые не были
         * классифицированы как бизнес-логические (например, NPE или SQL Exception).
         */
        public static final String UNEXPECTED_EXCEPTION = "exception";

        /**
         * Значение-заглушка для отсутствующих метаданных.
         * <p>
         * Используется в тегах метрик, чтобы избежать значения {@code null} или пустой строки,
         * если, например, не удалось извлечь имя исходного топика из заголовков.
         */
        public static final String UNKNOWN = "unknown";

        /**
         * Имя таблицы shedlock
         */
        public static final String SHEDLOCK_TABLE = "employee_service.shedlock";

        public static final String SHEDULERLOCK_NAME = "OutboxCleanupScheduler_cleanProcessedEvents";

        public static final String MISSING_OUTBOX_ID = "Missing outbox id";

        /**
         * Размер пакета для удаления записей за один запрос.
         */
        public static final int ITEMS_PER_BATCH = 500;

        /**
         * Срок хранения обработанных (SENT) событий (в днях).
         */
        public static final int TTL_DAYS = 7;
    }
}
