package ru.astondevs.mycare.logging.constant;

import lombok.experimental.UtilityClass;

/**
 * Глобальные константы для имен метрик и тегов.
 * <p>
 * Определяют контракт мониторинга приложения. Любое изменение этих ключей
 * потребует синхронного обновления дашбордов в Grafana и алертов в Prometheus.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class MetricKeys {

    /**
     * Счетчик общего количества исключений в приложении.
     * Критически важная метрика для оценки здоровья сервиса.
     */
    public static final String METRIC_EXCEPTIONS_TOTAL = "application.exceptions.total";

    /** Тег имени приложения (из spring.application.name). */
    public static final String TAG_APP_NAME = "app_name";

    /** Тег типа исключения (SimpleClassName). */
    public static final String TAG_EXCEPTION_TYPE = "exception_type";

    /** Тег HTTP статуса (если применимо) или N/A. */
    public static final String TAG_STATUS_CODE = "status_code";

    /** Тег исхода операции (например, fatal, error, success). */
    public static final String TAG_OUTCOME = "outcome";

    /** Значение тега, когда данные недоступны или неприменимы. */
    public static final String VALUE_NA = "N/A";

    /** Значение тега outcome для фатальных ошибок, требующих внимания. */
    public static final String VALUE_FATAL = "fatal";

    /** Значение типа ошибки для перехваченных необработанных исключений. */
    public static final String VALUE_UNCAUGHT_EXCEPTION = "UncaughtException";
}
