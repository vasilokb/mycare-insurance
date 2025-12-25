package ru.astondevs.mycare.config;

import lombok.Getter;
import lombok.Setter;
import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

/**
 * Конфигурация Keycloak для реактивного Gateway.
 * <p>
 * - Все блокирующие вызовы Keycloak Admin Client выполняются реактивно через Mono.fromCallable(). -
 * Настройки подтягиваются через application.yml.
 */
@Configuration
@ConfigurationProperties(prefix = "keycloak")
@Getter
@Setter
public class KeycloakConfig {

    private String url;
    private String realm;
    private String clientId;
    private String clientSecret;
    private String tokenUrl;
    private String userInfoUrl;
    private String callbackAuthUrl;

    private Admin admin;

    @Getter
    @Setter
    public static class Admin {

        private String username;
        private String password;
    }

    /**
     * Создает реактивный Keycloak Admin Client для операций с realm "master". Используется только
     * при необходимости управлять пользователями и ролями.
     *
     * @return Mono<Keycloak>
     */
    public Mono<Keycloak> reactiveAdminClient() {
        return Mono.fromCallable(() -> KeycloakBuilder.builder()
            .serverUrl(url)
            .realm("master")
            .clientId("admin-cli")
            .username(admin.getUsername())
            .password(admin.getPassword())
            .grantType(OAuth2Constants.PASSWORD)
            .build()
        );
    }

    /**
     * Создает реактивный Keycloak Client для конкретного пользователя через password grant.
     *
     * @param username логин пользователя
     * @param password пароль пользователя
     * @return Mono<Keycloak>
     */
    public Mono<Keycloak> reactiveUserClient(String username, String password) {
        return Mono.fromCallable(() -> KeycloakBuilder.builder()
            .serverUrl(url)
            .realm(realm)
            .clientId(clientId)
            .clientSecret(clientSecret)
            .username(username)
            .password(password)
            .grantType(OAuth2Constants.PASSWORD)
            .build()
        );
    }
}