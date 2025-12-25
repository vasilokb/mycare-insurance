package ru.astondevs.mycare.security.utils;

import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import ru.astondevs.mycare.security.auth.HeaderAuthenticationToken;
import ru.astondevs.mycare.security.model.CurrentUser;

public final class SecurityUtils {

    private SecurityUtils() {
        throw new UnsupportedOperationException(
            "Создание экземпляра утилитарного класса запрещено");
    }

    /**
     * Получает текущую аутентификацию.
     */
    public static Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    /**
     * Возвращает объект {@link CurrentUser}, содержащий userId, keycloakId и роли текущего
     * пользователя.
     * Метод использует {@link SecurityContextHolder} для получения аутентификации. Если
     * пользователь не аутентифицирован или тип токена отличается от
     * {@link HeaderAuthenticationToken}, выбрасывается {@link IllegalStateException}.
     *
     * @return объект {@link CurrentUser} с информацией о текущем пользователе
     * @throws IllegalStateException если пользователь не аутентифицирован
     */
    public static CurrentUser getCurrentUser() {
        Authentication auth = getAuthentication();
        if (auth instanceof HeaderAuthenticationToken token) {
            List<String> roles = token.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
            return new CurrentUser(token.getUserId(), token.getKeycloakId(), roles);
        }
        throw new IllegalStateException("Доступ ограничен: выполните вход");
    }
}
