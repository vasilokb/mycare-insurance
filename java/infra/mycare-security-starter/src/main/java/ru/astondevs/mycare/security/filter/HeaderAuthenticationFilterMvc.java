package ru.astondevs.mycare.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import ru.astondevs.mycare.security.auth.HeaderAuthenticationToken;

/**
 * Фильтр для аутентификации через HTTP-заголовки.
 * <p>
 * Ожидает заголовки:
 * <ul>
 *   <li>X-User-Id — идентификатор пользователя (UUID)</li>
 *   <li>X-User-Roles — роли пользователя через запятую (например, "ROLE_USER,ROLE_ADMIN")</li>
 *   <li>X-Keycloak-Id — идентификатор пользователя в Keycloak (UUID)</li>
 * </ul>
 * Устанавливает {@link Authentication} в {@link SecurityContextHolder}.
 */
public class HeaderAuthenticationFilterMvc extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain)
        throws ServletException, IOException {

        String userIdHeader = request.getHeader("X-User-Id");
        String rolesHeader = request.getHeader("X-User-Roles");
        String keycloakIdHeader = request.getHeader("X-Keycloak-Id");

        if (userIdHeader != null && rolesHeader != null && keycloakIdHeader != null) {
            try {
                UUID userId = UUID.fromString(userIdHeader);
                UUID keycloakId = UUID.fromString(keycloakIdHeader);

                List<GrantedAuthority> authorities = Arrays.stream(rolesHeader.split(","))
                    .map(String::trim)
                    .filter(role -> !role.isEmpty())
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());

                Authentication auth = new HeaderAuthenticationToken(userId, authorities,
                    keycloakId);
                SecurityContextHolder.getContext().setAuthentication(auth);

            } catch (IllegalArgumentException e) {

                logger.error("Invalid X-User-Id or X-User-Roles header: {}", e);

                SecurityContextHolder.clearContext();
            }
        }

        filterChain.doFilter(request, response);
    }
}
