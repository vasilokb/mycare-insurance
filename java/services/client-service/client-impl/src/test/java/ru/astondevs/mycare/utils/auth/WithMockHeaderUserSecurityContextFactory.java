package ru.astondevs.mycare.utils.auth;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.test.context.support.WithSecurityContextFactory;
import ru.astondevs.mycare.security.auth.HeaderAuthenticationToken;

public class WithMockHeaderUserSecurityContextFactory implements
    WithSecurityContextFactory<WithMockHeaderUser> {

    @Override
    public SecurityContext createSecurityContext(WithMockHeaderUser annotation) {
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        List<GrantedAuthority> authorities = Arrays.stream(annotation.roles())
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toList());
        Authentication auth = new HeaderAuthenticationToken(
            UUID.fromString(annotation.userId()),
            authorities,
            UUID.fromString(annotation.keycloakId())
        );
        context.setAuthentication(auth);
        return context;
    }
}
