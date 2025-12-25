package ru.astondevs.mycare.logging.constant;

import lombok.experimental.UtilityClass;

/**
 * Глобальные константы ключей для структурированного логирования.
 * <p>
 * Централизованное хранение ключей гарантирует единообразие логов во всех микросервисах
 * и упрощает построение дашбордов в системе агрегации логов (ELK).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class LogKeys {

    /** Ключ для HTTP статуса ответа */
    public static final String HTTP_STATUS = "http_status";

    /** Ключ для URI запроса. */
    public static final String REQUEST_URI = "request_uri";

    /** Ключ для HTTP метода (GET, POST и т.д.). */
    public static final String METHOD = "method";

    /** Ключ для имени класса, где произошло событие. */
    public static final String CLASS_NAME = "class_name";

    /** Ключ для имени метода. */
    public static final String METHOD_NAME = "method_name";

    /** Ключ для времени выполнения в мс. */
    public static final String EXECUTION_TIME_MS = "execution_time_ms";

    /** Ключ для типа ошибки (имя класса исключения). */
    public static final String ERROR_TYPE = "error_type";

    /** Ключ для текстового сообщения об ошибке. */
    public static final String MESSAGE = "message";

    /** Ключ для имени потока (важно при фатальных ошибках). */
    public static final String THREAD_NAME = "thread_name";

    /** Ключ для полного дампа потоков JVM. */
    public static final String THREAD_DUMP = "thread_dump";
}
