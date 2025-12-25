package ru.astondevs.mycare.exception.notfound;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 *  Выбрасывается когда не найдено заявления на страхование пользователя
 */
public class InsuranceNotFoundException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения.
     *
     * @param message текст сообщения об ошибке
     *
     */
    public InsuranceNotFoundException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#NOT_FOUND}
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
