package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при неуспешной проверке данных (verification failed).
 */
public class VerificationFailedException extends RuntimeException implements LoggableAsWarning {

    public VerificationFailedException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
