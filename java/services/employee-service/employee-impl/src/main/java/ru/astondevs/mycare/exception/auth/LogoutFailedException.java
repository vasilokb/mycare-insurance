package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при неудачной попытке выхода пользователя (logout).
 *
 * <p>Используется, если Keycloak или другой сервис не смог корректно завершить сессию пользователя.</p>
 */
public class LogoutFailedException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанным сообщением.
     *
     * @param message текст сообщения об ошибке
     */
    public LogoutFailedException(String message) {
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
