package ru.astondevs.mycare.config;

import lombok.Data;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ConfigurationProperties(prefix = "keycloak")
public class KeycloakConfig {

    private String url;

    private String realm;

    private String clientId;

    private String clientSecret;

    private String tokenUrl;

    private String userInfoUrl;

    private String callbackAuthUrl;

    @Bean
    public Keycloak keycloak(@Value("${keycloak.admin.username}") String adminUsername,
        @Value("${keycloak.admin.password}") String adminPassword) {
        return KeycloakBuilder.builder()
            .serverUrl(url)
            .realm("master")
            .clientId("admin-cli")
            .username(adminUsername)
            .password(adminPassword)
            .grantType(OAuth2Constants.PASSWORD)
            .build();
    }

    public Keycloak authorize(String username, String password) {
        return KeycloakBuilder.builder()
            .serverUrl(getUrl())
            .realm(getRealm())
            .username(username)
            .password(password)
            .clientId(getClientId())
            .clientSecret(getClientSecret())
            .grantType("password")
            .scope("offline_access")
            .build();
    }
}
