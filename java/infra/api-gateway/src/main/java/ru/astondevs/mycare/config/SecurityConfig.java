package ru.astondevs.mycare.config;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import ru.astondevs.mycare.config.handlers.CustomAccessDeniedHandler;
import ru.astondevs.mycare.config.handlers.CustomAuthenticationEntryPoint;

/**
 * Конфигурационный класс для настройки безопасности в Spring Cloud Gateway.
 * <p>
 * Этот класс отвечает за конфигурацию аутентификации и авторизации на основе JWT-токенов, настройку
 * фильтров безопасности, обработчиков исключений и глобальных фильтров для добавления заголовков.
 * Использует OAuth2 Resource Server для валидации JWT-токенов и извлечения ролей из них. Также
 * настраивает доступ к различным путям на основе ролей, определенных в
 * {@link GatewayAccessProperties}.
 * </p>
 * <p>
 * Класс аннотирован {@link Configuration} для регистрации в контексте Spring и
 * {@link EnableWebFluxSecurity} для включения безопасности в реактивном веб-приложении.
 * </p>
 *
 * @author Aleksandr Zuev
 * @version 1.0
 */
@Slf4j
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    /**
     * Свойства доступа к шлюзу, содержащие конфигурацию ролей и путей для различных сервисов.
     * <p>
     * Используется для динамической настройки авторизации на основе внешней конфигурации.
     * Внедряется через конструктор для обеспечения неизменности и тестируемости.
     * </p>
     */
    private final GatewayAccessProperties gatewayAccessProperties;

    /**
     * ObjectMapper для сериализации/десериализации JSON.
     * <p>
     * Используется в {@link CustomAccessDeniedHandler} для преобразования ошибок в JSON. Внедряется
     * через конструктор.
     * </p>
     */
    private final ObjectMapper objectMapper;

    /**
     * Имя заголовка для передачи идентификатора пользователя из Keycloak.
     * <p>
     * Значение по умолчанию: {@code "X-Keycloak-Id"}. Может быть переопределено через свойство
     * {@code gateway.header.keycloak-id}.
     * </p>
     */
    @Value("${gateway.header.keycloak-id:X-Keycloak-Id}")
    private String keycloakIdHeader;

    /**
     * Имя заголовка для передачи ролей пользователя.
     * <p>
     * Значение по умолчанию: {@code "X-User-Roles"}. Может быть переопределено через свойство
     * {@code gateway.header.user-roles}.
     * </p>
     */
    @Value("${gateway.header.user-roles:X-User-Roles}")
    private String userRolesHeader;

    /**
     * Имя заголовка для передачи идентификатора пользователя.
     * <p>
     * Значение по умолчанию: {@code "X-User-Id"}. Может быть переопределено через свойство
     * {@code gateway.header.user-id}.
     * </p>
     */
    @Value("${gateway.header.user-id:X-User-Id}")
    private String userIdHeader;

    /**
     * Имя заголовка для передачи JWT-токена аутентификации.
     * <p>
     * Значение по умолчанию: {@code "X-Auth-Token"}. Может быть переопределено через свойство
     * {@code gateway.header.auth-token}.
     * </p>
     */
    @Value("${gateway.header.auth-token:X-Auth-Token}")
    private String authTokenHeader;

    /**
     * Конструктор для инициализации конфигурации безопасности Gateway.
     * <p>
     * Принимает свойства доступа Gateway и ObjectMapper для сериализации/десериализации JSON.
     *
     * @param gatewayAccessProperties свойства доступа Gateway {@link GatewayAccessProperties}
     * @param objectMapper            маппер для работы с JSON {@link ObjectMapper}
     */
    public SecurityConfig(
        GatewayAccessProperties gatewayAccessProperties,
        ObjectMapper objectMapper
    ) {
        this.gatewayAccessProperties = gatewayAccessProperties;
        this.objectMapper = objectMapper;
    }

    /**
     * Создает бин для пользовательского обработчика точки входа аутентификации.
     * <p>
     * Этот обработчик вызывается, когда запрос не аутентифицирован. Возвращает экземпляр
     * {@link CustomAuthenticationEntryPoint}.
     * </p>
     *
     * @return экземпляр {@link CustomAuthenticationEntryPoint} для обработки ошибок аутентификации.
     */
    @Bean
    public CustomAuthenticationEntryPoint customAuthenticationEntryPoint() {
        return CustomAuthenticationEntryPoint.create(objectMapper);
    }

    /**
     * Создает бин для обработчика ошибок доступа (HTTP 403 Forbidden).
     * <p>
     * Возвращает экземпляр {@link CustomAccessDeniedHandler}, инициализированный с
     * {@link ObjectMapper} для сериализации JSON-ответов об ошибках.
     *
     * @return экземпляр {@link CustomAccessDeniedHandler}
     */
    @Bean
    public CustomAccessDeniedHandler customAccessDeniedHandler() {
        return CustomAccessDeniedHandler.create(objectMapper);
    }

    /**
     * Настраивает цепочку фильтров безопасности для веб-сервера.
     * <p>
     * Отключает CSRF, настраивает правила авторизации для различных путей, включая публичные,
     * аутентифицированные и защищенные роли, а также настраивает обработчики исключений и OAuth2
     * Resource Server. Использует {@link GatewayAccessProperties} для динамической конфигурации
     * доступа.
     * </p>
     *
     * @param http объект {@link ServerHttpSecurity} для конфигурации безопасности. Не может быть
     *             {@code null}.
     * @return настроенная цепочка фильтров безопасности {@link SecurityWebFilterChain}.
     */
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        http.csrf(ServerHttpSecurity.CsrfSpec::disable)
            .authorizeExchange(exchanges -> {

                exchanges.pathMatchers(HttpMethod.OPTIONS).permitAll()
                    .pathMatchers("/api/v1/*/auth", "/api/v1/*/auth/**").permitAll()
                    .pathMatchers("/api/v1/*/registration", "/api/v1/*/registration/**").permitAll()

                    .pathMatchers("/api/v1/info-service/**").permitAll()
                    .pathMatchers("/api/v1/info-service-new/**").permitAll()

                    .pathMatchers("/actuator/**").permitAll();

                gatewayAccessProperties.getServices().forEach((serviceName, serviceAccess) -> {
                    if (serviceAccess.getRoles() == null || serviceAccess.getRoles().isEmpty() ||
                        serviceAccess.getRoles().contains("PUBLIC")) {

                        exchanges.pathMatchers(serviceAccess.getPath())
                            .permitAll();
                    } else if (serviceAccess.getRoles().contains("AUTHENTICATED")) {
                        exchanges.pathMatchers(serviceAccess.getPath())
                            .authenticated();
                    } else {
                        exchanges.pathMatchers(serviceAccess.getPath())
                            .hasAnyAuthority(
                                serviceAccess.getRoles().stream()
                                    .map(role -> role.startsWith("ROLE_") ? role : "ROLE_" + role)
                                    .toArray(String[]::new)
                            );
                    }
                });

                exchanges.anyExchange().authenticated();
            })
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(customAuthenticationEntryPoint())
                .accessDeniedHandler(customAccessDeniedHandler()))
            .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwtSpec -> jwtSpec
                .jwtAuthenticationConverter(jwtAuthenticationConverter())));

        return http.build();
    }

    /**
     * Создает конвертер для преобразования JWT-токена в объект аутентификации.
     * <p>
     * Настраивает {@link ReactiveJwtAuthenticationConverter} для извлечения полномочий из JWT.
     * Использует {@link #convertJwtToAuthorities(Jwt)} для преобразования ролей.
     * </p>
     *
     * @return экземпляр {@link ReactiveJwtAuthenticationConverter} для обработки JWT.
     */
    @Bean
    public ReactiveJwtAuthenticationConverter jwtAuthenticationConverter() {
        ReactiveJwtAuthenticationConverter converter = new ReactiveJwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            Collection<GrantedAuthority> authorities = convertJwtToAuthorities(jwt);
            return reactor.core.publisher.Flux.fromIterable(authorities);
        });
        return converter;
    }

    /**
     * Извлекает роли из claims {@code "realm_access"} и {@code "resource_access"}, добавляет
     * префикс {@code "ROLE_"} если необходимо, и создает {@link SimpleGrantedAuthority}.
     * </p>
     *
     * @param jwt объект {@link Jwt}-токена, из которого извлекаются роли. Не может быть
     *            {@code null}.
     * @return коллекция {@link GrantedAuthority}, представляющая роли пользователя.
     */
    private Collection<GrantedAuthority> convertJwtToAuthorities(Jwt jwt) {
        Set<String> roles = new HashSet<>();
        extractRolesFromRealmAccess(jwt.getClaim("realm_access"), roles);
        extractRolesFromResourceAccess(jwt.getClaim("resource_access"), roles);

        return roles.stream()
            .map(r -> r.startsWith("ROLE_") ? r : "ROLE_" + r)
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toList());
    }

    /**
     * Проверяет, является ли claim картой ({@link Map}), и если да, извлекает список ролей из ключа
     * {@code "roles"}. Добавляет извлеченные роли в предоставленный набор.
     * </p>
     *
     * @param realmAccessObj объект realm_access claim (обычно {@link Map}). Может быть
     *                       {@code null}.
     * @param roles          набор ({@link Set}), в который добавляются извлеченные роли. Не может
     *                       быть {@code null}.
     */
    private void extractRolesFromRealmAccess(Object realmAccessObj, Set<String> roles) {
        if (realmAccessObj instanceof Map<?, ?> realmAccess) {
            Object rolesObj = realmAccess.get("roles");
            if (rolesObj instanceof List<?> list) {
                list.stream()
                    .filter(String.class::isInstance)
                    .map(String.class::cast)
                    .forEach(roles::add);
            }
        }
    }

    /**
     * Проходит по всем клиентам в {@code resource_access} и извлекает их роли с помощью
     * {@link #extractRolesFromRealmAccess(Object, Set)}.
     * </p>
     *
     * @param resourceAccessObj объект {@code resource_access}, содержащий роли для клиентов. Может
     *                          быть {@code null}.
     * @param roles             набор ({@link Set}), в который добавляются извлеченные роли. Не
     *                          может быть {@code null}.
     */
    private void extractRolesFromResourceAccess(Object resourceAccessObj, Set<String> roles) {
        if (resourceAccessObj instanceof Map<?, ?> resourceAccess) {
            resourceAccess.values().forEach(clientObj -> {
                if (clientObj instanceof Map<?, ?> clientMap) {
                    extractRolesFromRealmAccess(clientMap.get("roles"), roles);
                }
            });
        }
    }

    /**
     * Глобальный фильтр для добавления заголовков JWT в запросы.
     * <p>
     * Извлекает информацию из {@link JwtAuthenticationToken} (keycloakId, userId, roles, token) и
     * добавляет их в заголовки запроса для передачи downstream сервисам. Логирует добавление
     * заголовков для отладки с использованием {@link Slf4j}.
     * </p>
     *
     * @return {@link GlobalFilter}, который модифицирует запросы, добавляя JWT-заголовки.
     */
    @Bean
    public GlobalFilter jwtHeadersFilter() {
        return (exchange, chain) -> exchange.getPrincipal()
            .flatMap(principal -> {

                if (!(principal instanceof JwtAuthenticationToken auth)) {
                    return chain.filter(exchange);
                }

                try {
                    Jwt token = auth.getToken();

                    String keycloakId = safeClaim(token, "sub");
                    String userId = safeClaim(token, "userId");

                    String roles = auth.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.joining(","));

                    String jwtToken = token.getTokenValue();

                    log.info("Добавление заголовков JWT",
                        keyValue("keycloakId", keycloakId),
                        keyValue("userId", userId),
                        keyValue("roles", roles));

                    return chain.filter(
                        exchange.mutate()
                            .request(r -> r.headers(headers -> {
                                headers.set(keycloakIdHeader, keycloakId);
                                headers.set(userIdHeader, userId);
                                headers.set(userRolesHeader, roles);
                                headers.set(authTokenHeader, jwtToken != null ? jwtToken : "");
                            }))
                            .build()
                    );

                } catch (Exception e) {
                    log.error("Ошибка фильтра заголовка JWT",
                        keyValue("path", exchange.getRequest().getPath()),
                        keyValue("error", e.getMessage()),
                        e);
                    return chain.filter(exchange);
                }
            })
            .switchIfEmpty(chain.filter(exchange));
    }

    /**
     * Безопасно извлекает значение claim из JWT-токена как строку.
     * <p>
     * Если claim отсутствует или {@code null}, возвращает пустую строку.
     * </p>
     *
     * @param token     объект {@link Jwt}-токена. Не может быть {@code null}.
     * @param claimName имя claim для извлечения. Не может быть {@code null}.
     * @return значение claim как {@link String} или пустая строка, если claim не найден.
     */
    private String safeClaim(Jwt token, String claimName) {
        try {
            String val = token.getClaimAsString(claimName);
            return val != null ? val : "";
        } catch (Exception e) {
            log.warn("Не удалось извлечь претензию",
                keyValue("claimName", claimName),
                e);
            return "";
        }
    }

    /**
     * Очищает JWT-токен от пробелов и других нежелательных символов.
     * <p>
     * Если токен {@code null}, возвращает пустую строку. (Примечание: этот метод не используется в
     * текущей реализации, но может быть полезен для будущих расширений.)
     * </p>
     *
     * @param token строка JWT-токена для очистки. Может быть {@code null}.
     * @return очищенная строка токена или пустая строка, если токен {@code null}.
     */
    private String sanitizeToken(String token) {
        return token == null ? "" : token.replaceAll("\\s+", "");
    }
}