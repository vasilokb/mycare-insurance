package ru.astondevs.mycare.util;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.security.model.CurrentUser;
import ru.astondevs.mycare.security.utils.SecurityUtils;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

@Slf4j
@Component
public class FeignClientInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            CurrentUser user = SecurityUtils.getCurrentUser();

            if (user.keycloakId() != null && user.userId() != null) {
                template.header("X-Keycloak-Id", user.keycloakId().toString());
                template.header("X-User-Id", user.userId().toString());

                if (user.roles() != null && !user.roles().isEmpty()) {
                    String rolesHeader = String.join(",", user.roles());
                    template.header("X-User-Roles", rolesHeader);
                }

                log.debug("Added headers for user",
                        keyValue("userId", user.userId()),
                        keyValue("keycloakId", user.keycloakId())
                );
            } else {
                log.debug("CurrentUser or required fields are null",
                        keyValue("keycloakId", user.keycloakId() != null ? "present" : "null"),
                        keyValue("userId", user.userId() != null ? "present" : "null")
                );
            }
        } else {
            log.debug("No authentication found");
        }
    }
}
