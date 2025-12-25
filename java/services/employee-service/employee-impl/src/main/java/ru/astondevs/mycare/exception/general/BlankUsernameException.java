package ru.astondevs.mycare.exception.general;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при передаче пустого или некорректного имени пользователя (username).
 *
 * <p>Используется, если при выполнении операции с пользователем не было передано имя пользователя
 * или оно оказалось пустым.</p>
 */
public class BlankUsernameException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанным сообщением.
     *
     * @param message текст сообщения об ошибке
     */
    public BlankUsernameException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#BAD_REQUEST} (код 400)
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
