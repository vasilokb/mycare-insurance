package ru.astondevs.mycare.config.ratelimit.limiter;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.security.Principal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Реализация {@link KeyResolver} для определения ключа пользователя при ограничении скорости
 * запросов. Формирует уникальный ключ на основе аутентификационных данных или сетевой информации
 * клиента.
 *
 * <p>Порядок определения ключа:</p>
 * <ol>
 *   <li>Имя аутентифицированного пользователя из контекста безопасности</li>
 *   <li>IP-адрес клиента (если доступен)</li>
 *   <li>Строка "unknown" (в случае ошибок определения)</li>
 * </ol>
 *
 * <p>В случае неудачного определения IP-адреса логируется предупреждение с деталями запроса.</p>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Slf4j
@Component("userKeyResolver")
public class UserKeyResolver implements KeyResolver {

    /**
     * Определяет уникальный ключ (keycloakId/IP-address/unknown) для применения политики
     * ограничения скорости запросов. Ключ используется для идентификации источника запроса в
     * RedisRateLimiter.
     */
    @Override
    public Mono<String> resolve(ServerWebExchange exchange) {
        return ReactiveSecurityContextHolder.getContext()
            .map(SecurityContext::getAuthentication)
            .map(Principal::getName)
            .switchIfEmpty(Mono.defer(() -> {
                var remoteAddress = exchange.getRequest().getRemoteAddress();

                if (remoteAddress != null && remoteAddress.getAddress() != null) {
                    return Mono.just(remoteAddress.getAddress().getHostAddress());
                }

                log.warn("Failed to resolve client IP address for request:",
                    keyValue("path", exchange.getRequest().getPath()),
                    keyValue("method", exchange.getRequest().getMethod())
                );

                return Mono.just("unknown");
            }));
    }
}
