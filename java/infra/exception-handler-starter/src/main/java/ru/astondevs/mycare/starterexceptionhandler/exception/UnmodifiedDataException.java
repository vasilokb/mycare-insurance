package ru.astondevs.mycare.starterexceptionhandler.exception;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * После рефакторинга исключений во всех микросервисах этот класс нужно полностью удалить.
 */
public class UnmodifiedDataException extends RuntimeException implements LoggableAsWarning {

    public UnmodifiedDataException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
