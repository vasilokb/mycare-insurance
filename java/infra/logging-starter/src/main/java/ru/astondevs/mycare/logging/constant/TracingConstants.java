package ru.astondevs.mycare.logging.constant;

import lombok.experimental.UtilityClass;

/**
 * Константы, связанные с распределенной трассировкой и контекстом запроса.
 * Определяют контракты HTTP-взаимодействия и тегирования Span'ов.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class TracingConstants {

    /**
     * Имя обязательного HTTP-заголовка для сквозной трассировки (Correlation ID).
     */
    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";

    /** Тег, указывающий наличие ошибки в спане. */
    public static final String TAG_ERROR = "error";

    /** Тег типа ошибки для спана (например, "UncaughtException"). */
    public static final String TAG_ERROR_TYPE = "error.type";

    /** Тег сообщения об ошибке для спана. */
    public static final String TAG_ERROR_MESSAGE = "error.message";
}
