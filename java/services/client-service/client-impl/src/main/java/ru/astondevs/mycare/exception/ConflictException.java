package ru.astondevs.mycare.exception;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

public class ConflictException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения.
     *
     * @param message текст сообщения об ошибке
     *
     */
    public ConflictException(String message) {
        super(message);
    }


    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#CONFLICT}
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.CONFLICT;
    }
}
