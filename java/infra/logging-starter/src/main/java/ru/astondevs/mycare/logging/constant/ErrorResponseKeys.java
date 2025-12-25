package ru.astondevs.mycare.logging.constant;

import lombok.experimental.UtilityClass;

/**
 * Константы имен полей для JSON-ответа при ошибке.
 * <p>
 * Используются для формирования стандартизированного тела ответа (например, при 400 Bad Request)
 * в фильтрах валидации. Централизация этих ключей гарантирует, что все ошибки, возвращаемые
 * стартером, будут иметь единую структуру JSON.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@UtilityClass
public class ErrorResponseKeys {

    /** Ключ для временной метки возникновения ошибки. */
    public static final String TIMESTAMP = "timestamp";

    /** Ключ для числового HTTP-кода статуса (например, 400, 404, 500). */
    public static final String STATUS = "status";

    /** Ключ для краткого, канонического описания типа ошибки (например, "Bad Request"). */
    public static final String ERROR = "error";

    /** Ключ для подробного сообщения об ошибке. */
    public static final String MESSAGE = "message";

    /** Ключ для URI пути запроса, на котором произошла ошибка. */
    public static final String PATH = "path";
}
