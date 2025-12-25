package ru.astondevs.mycare.starterexceptionhandler.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.codec.ServerCodecConfigurer;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalReactiveExceptionHandler;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.CommonHttpStatusResolver;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.ReactiveHttpStatusResolver;

/**
 * Специализированная автоконфигурация для реактивного стека Spring WebFlux.
 * <p>
 * Данный модуль активируется только в неблокирующих приложениях (на базе Netty/Project Reactor)
 * и отвечает за регистрацию {@link org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler}.
 * <p>
 * <b>Архитектурные особенности:</b>
 * <ul>
 * <li><b>Асинхронность:</b> Все компоненты работают в неблокирующем режиме, используя Mono/Flux.</li>
 * <li><b>Интеграция кодеков:</b> Обработчик ошибок переиспользует {@link ServerCodecConfigurer} приложения,
 * гарантируя единый стиль сериализации JSON (включая настройки Jackson, JavaTimeModule и т.д.).</li>
 * <li><b>Приоритет:</b> Переопределяет базовые стратегии разрешения статусов через {@link Primary}.</li>
 * <li><b>Условная загрузка:</b> Подчиняется глобальному флагу {@code mycare.exception-handler.enabled}.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.1.0
 */
@AutoConfiguration
@AutoConfigureAfter(BaseExceptionHandlerAutoConfiguration.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
@ConditionalOnProperty(
    prefix = "mycare.exception-handler",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class ReactiveExceptionHandlerAutoConfiguration {

    /**
     * Создает и регистрирует резолвер статусов, адаптированный под WebFlux.
     * <p>
     * Реализует паттерн "Декоратор" (Decorator): оборачивает базовый {@link CommonHttpStatusResolver},
     * добавляя обработку специфичных реактивных исключений (например, ошибки декодирования
     * {@code DecodingException} или биндинга {@code WebExchangeBindException}).
     *
     * @param commonResolver базовый резолвер из {@link BaseExceptionHandlerAutoConfiguration}.
     * @return настроенный декоратор {@link ReactiveHttpStatusResolver}.
     */
    @Bean
    @Primary
    public HttpStatusResolver httpStatusResolver(CommonHttpStatusResolver commonResolver) {
        return new ReactiveHttpStatusResolver(commonResolver);
    }

    /**
     * Регистрирует глобальный обработчик ошибок (Low-level WebExceptionHandler).
     * <p>
     * В отличие от Servlet-стека, здесь мы внедряем {@link ServerCodecConfigurer}.
     * Это позволяет передать в обработчик список {@code HttpMessageWriter}, настроенных
     * в приложении, что исключает необходимость создания собственного "голого" ObjectMapper
     * и повышает производительность за счет переиспользования инфраструктуры.
     *
     * @param delegate            делегат, выполняющий бизнес-логику обработки.
     * @param serverCodecConfigurer конфигуратор кодеков WebFlux для сериализации ответа.
     * @return экземпляр {@link GlobalReactiveExceptionHandler}.
     */
    @Bean
    public GlobalReactiveExceptionHandler globalReactiveExceptionHandler(
        ExceptionHandlerDelegate delegate,
        ServerCodecConfigurer serverCodecConfigurer
    ) {
        GlobalReactiveExceptionHandler handler =
            new GlobalReactiveExceptionHandler(delegate);

        handler.setMessageWriters(serverCodecConfigurer.getWriters());

        return handler;
    }
}
