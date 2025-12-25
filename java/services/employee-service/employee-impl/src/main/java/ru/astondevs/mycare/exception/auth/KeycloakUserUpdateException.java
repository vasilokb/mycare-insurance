package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при невозможности обновления пользователя в Keycloak.
 */
public class KeycloakUserUpdateException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения и имени пользователя.
     *
     * @param message  текст сообщения об ошибке
     */
    public KeycloakUserUpdateException(String message) {
        super(message);;
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
