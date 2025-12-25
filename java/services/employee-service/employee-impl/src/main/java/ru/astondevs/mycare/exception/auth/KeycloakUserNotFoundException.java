package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке найти пользователя в keycloak по email, если такой пользователь
 * отсутствует в системе.
 */
public class KeycloakUserNotFoundException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения.
     *
     * @param message  текст сообщения об ошибке
     */
    public KeycloakUserNotFoundException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
