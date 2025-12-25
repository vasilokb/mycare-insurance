package ru.astondevs.mycare.exception.general;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке найти контакты сотрудника если они отсутствуют в системе
 *
 */
public class ContactsNotFoundException extends RuntimeException implements LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения.
     *
     * @param message текст сообщения об ошибке
     *
     */
    public ContactsNotFoundException(String message) {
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
