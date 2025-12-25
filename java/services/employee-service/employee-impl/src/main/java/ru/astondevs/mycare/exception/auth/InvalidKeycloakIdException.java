package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при передаче некорректного UUID Keycloak.
 */
public class InvalidKeycloakIdException extends RuntimeException implements LoggableAsWarning {

    private final String invalidValue;

    /**
     * Создаёт исключение с указанием некорректного значения UUID Keycloak.
     *
     * @param invalidValue строка, которая не смогла быть преобразована в UUID
     */
    public InvalidKeycloakIdException(String message, String invalidValue) {
        super(message);
        this.invalidValue = invalidValue;
    }

    /**
     * Возвращает строку, которая не является валидным UUID.
     *
     * @return строка с некорректным UUID
     */
    public String getInvalidValue() {
        return invalidValue;
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
