package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при неверном пароле пользователя.
 */
public class InvalidPasswordException extends RuntimeException implements LoggableAsWarning {

    public InvalidPasswordException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.UNAUTHORIZED; // 401
    }
}
