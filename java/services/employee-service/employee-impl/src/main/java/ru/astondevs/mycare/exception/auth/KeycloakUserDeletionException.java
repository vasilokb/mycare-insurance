package ru.astondevs.mycare.exception.auth;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Исключение, выбрасываемое при неудачной попытке удалить пользователя из Keycloak.
 *
 * <p>Содержит идентификатор пользователя, которого не удалось удалить, для более детальной информации
 * об ошибке.</p>
 */
public class KeycloakUserDeletionException extends RuntimeException implements LoggableAsWarning {

    /**
     * Идентификатор пользователя, удаление которого не удалось.
     */
    private final String userId;

    /**
     * Создаёт исключение с указанным сообщением и идентификатором пользователя.
     *
     * @param message текст сообщения об ошибке
     * @param userId  идентификатор пользователя, которого не удалось удалить
     */
    public KeycloakUserDeletionException(String message, String userId) {
        super(message);
        this.userId = userId;
    }

    /**
     * Возвращает идентификатор пользователя, удаление которого не удалось.
     *
     * @return идентификатор пользователя
     */
    public String getUserId() {
        return userId;
    }

    /**
     * Возвращает HTTP-статус, связанный с данным исключением.
     *
     * @return {@link HttpStatus#INTERNAL_SERVER_ERROR} (код 500)
     */
    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
