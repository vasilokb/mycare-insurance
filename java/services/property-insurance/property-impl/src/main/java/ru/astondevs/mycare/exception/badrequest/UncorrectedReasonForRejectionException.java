package ru.astondevs.mycare.exception.badrequest;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 *  Выбрасывается когда некорректная причина отказа для заявления
 */
public class UncorrectedReasonForRejectionException extends RuntimeException implements
    LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения.
     *
     * @param message текст сообщения об ошибке
     *
     */
    public UncorrectedReasonForRejectionException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#BAD_REQUEST}
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
