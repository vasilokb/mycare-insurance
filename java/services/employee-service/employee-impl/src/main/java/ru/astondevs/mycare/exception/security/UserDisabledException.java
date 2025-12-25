package ru.astondevs.mycare.exception.security;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке доступа пользователя,
 * если его аккаунт отключён (disabled).
 */
public class UserDisabledException extends RuntimeException implements LoggableAsWarning {

    public UserDisabledException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.FORBIDDEN; // 403
    }
}
