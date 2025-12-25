package ru.astondevs.mycare.starterexceptionhandler.exception;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * После рефакторинга исключений во всех микросервисах этот класс нужно полностью удалить.
 */
public class NotFoundException extends RuntimeException implements LoggableAsWarning {

    public NotFoundException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
