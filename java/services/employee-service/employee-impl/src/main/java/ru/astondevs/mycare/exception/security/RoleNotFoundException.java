package ru.astondevs.mycare.exception.security;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при попытке найти роль, если такая роль отсутствует в системе.
 */
public class RoleNotFoundException extends RuntimeException implements LoggableAsWarning {

    private final String roleName;

    /**
     * Создаёт исключение с указанием сообщения и имени роли, которая не найдена.
     *
     * @param message  текст сообщения об ошибке
     * @param roleName имя роли, которая не найдена
     */
    public RoleNotFoundException(String message, String roleName) {
        super(message);
        this.roleName = roleName;
    }

    /**
     * Возвращает имя роли, которая не была найдена.
     *
     * @return имя роли
     */
    public String getRoleName() {
        return roleName;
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
