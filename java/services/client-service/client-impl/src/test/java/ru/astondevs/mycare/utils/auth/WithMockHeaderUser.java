package ru.astondevs.mycare.utils.auth;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.security.test.context.support.WithSecurityContext;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@WithSecurityContext(factory = WithMockHeaderUserSecurityContextFactory.class)
public @interface WithMockHeaderUser {
    String userId() default "677a8313-7f65-41d9-bc01-bda289d049f3";
    String keycloakId() default "677a8313-7f65-41d9-bc01-bda289d048f3";
    String[] roles() default {"ROLE_ADMIN"};
}
