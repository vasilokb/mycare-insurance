package ru.astondevs.mycare.security.auth;

import java.util.Collection;
import java.util.UUID;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

/**
 * Токен аутентификации, содержащий userId и keycloakId в виде UUID.
 */
public class HeaderAuthenticationToken extends UsernamePasswordAuthenticationToken {
    private final UUID userId;
    private final UUID keycloakId;

    public HeaderAuthenticationToken(UUID userId,
        Collection<? extends GrantedAuthority> authorities,
        UUID keycloakId) {
        super(userId, null, authorities);
        this.userId = userId;
        this.keycloakId = keycloakId;
    }

    public UUID getUserId() {
        return userId;
    }

    public UUID getKeycloakId() {
        return keycloakId;
    }
}
