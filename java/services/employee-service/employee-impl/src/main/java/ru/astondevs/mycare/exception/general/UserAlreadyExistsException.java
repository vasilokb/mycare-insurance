package ru.astondevs.mycare.exception.general;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке создать пользователя,
 * если пользователь с таким email или телефоном уже существует.
 */
public class UserAlreadyExistsException extends RuntimeException implements LoggableAsWarning {

    public UserAlreadyExistsException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.CONFLICT; // 409
    }
}
