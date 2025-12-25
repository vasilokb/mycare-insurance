package ru.astondevs.mycare.exception.security;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при передаче некорректного refresh-токена.
 */
public class InvalidRefreshTokenException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием некорректного значения refresh-токена.
     *
     * @param message текст сообщения об ошибке
     */
    public InvalidRefreshTokenException(String message) {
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
