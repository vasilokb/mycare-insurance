package ru.astondevs.mycare.exception;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;


/**
 * Исключение, выбрасываемое при попытке найти модератора.
 *
 * <p>Используется, если модератор не найден.</p>
 */
public class ModeratorNotFoundException extends RuntimeException implements LoggableAsWarning {
    /**
     * Создаёт исключение с указанным сообщением.
     *
     * @param message текст сообщения об ошибке
     */
    public ModeratorNotFoundException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#NOT_FOUND} (код 404)
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
