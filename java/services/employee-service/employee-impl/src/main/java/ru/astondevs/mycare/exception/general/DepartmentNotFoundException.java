package ru.astondevs.mycare.exception.general;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке найти департамент по идентификатору, если такой департамент
 * отсутствует в системе.
 *
 */
public class DepartmentNotFoundException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения и идентификатора департамента.
     *
     * @param message сообщение об ошибке
     */
    public DepartmentNotFoundException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#NOT_FOUND} (код 404)
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
