package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при общей ошибке аутентификации пользователя.
 *
 * <p>Используется, если во время процесса аутентификации произошла непредвиденная ошибка,
 * которая не связана с конкретным неверным паролем или токеном.</p>
 */
public class AuthenticationFailedException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанным сообщением.
     *
     * @param message текст сообщения об ошибке
     */
    public AuthenticationFailedException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#INTERNAL_SERVER_ERROR} (код 500)
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
