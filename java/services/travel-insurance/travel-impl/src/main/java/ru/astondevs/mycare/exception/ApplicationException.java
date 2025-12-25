package ru.astondevs.mycare.exception;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Общее исключение.
 */
public class ApplicationException extends RuntimeException implements LoggableAsWarning {
    /**
     * Создаёт исключение с указанным сообщением.
     *
     * @param message текст сообщения об ошибке
     */
    public ApplicationException(String message) {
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
