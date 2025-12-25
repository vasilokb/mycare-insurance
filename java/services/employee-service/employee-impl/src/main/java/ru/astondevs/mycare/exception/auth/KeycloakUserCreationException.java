package ru.astondevs.mycare.exception.auth;

import java.util.UUID;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при невозможности создать пользователя в Keycloak.
 */
public class KeycloakUserCreationException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения и имени пользователя.
     *
     * @param message  текст сообщения об ошибке
     */
    public KeycloakUserCreationException(String message) {
        super(message);;
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
