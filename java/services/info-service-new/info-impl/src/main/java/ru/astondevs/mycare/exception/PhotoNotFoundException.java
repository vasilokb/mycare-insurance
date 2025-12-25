package ru.astondevs.mycare.exception;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке найти фото.
 *
 * <p>Используется, если фото не найдено.</p>
 */
public class PhotoNotFoundException extends RuntimeException implements LoggableAsWarning {
    /**
     * Создаёт исключение с указанным сообщением.
     *
     * @param message текст сообщения об ошибке
     */
    public PhotoNotFoundException(String message) {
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
