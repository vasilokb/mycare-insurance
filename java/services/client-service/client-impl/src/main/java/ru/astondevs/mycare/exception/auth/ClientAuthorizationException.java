package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при ошибках во время аутентификации клиента */
@ResponseStatus(value = HttpStatus.UNAUTHORIZED)
public class ClientAuthorizationException extends RuntimeException implements
    LoggableAsWarning {

    /**
     * Создаёт исключение с указанием сообщения.
     *
     * @param message текст сообщения об ошибке
     *
     */
    public ClientAuthorizationException(String message) {
        super(message);
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#UNAUTHORIZED}
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.UNAUTHORIZED;
    }
}
