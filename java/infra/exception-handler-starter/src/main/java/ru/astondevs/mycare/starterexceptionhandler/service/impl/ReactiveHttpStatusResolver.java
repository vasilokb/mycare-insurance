package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import static ru.astondevs.mycare.starterexceptionhandler.service.impl.ExceptionMappingUtils.safelyRegisterExceptionMapping;
import org.springframework.core.codec.DecodingException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.MethodNotAllowedException;
import org.springframework.web.server.NotAcceptableStatusException;
import org.springframework.web.server.ServerWebInputException;
import org.springframework.web.server.UnsupportedMediaTypeStatusException;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Специализированная реализация резолвера статусов для Spring WebFlux (Reactive Stack).
 * <p>
 * Реализует паттерн "Декоратор" (Decorator) над базовым
 * {@link ru.astondevs.mycare.starterexceptionhandler.service.impl.CommonHttpStatusResolver}.
 * Отвечает за маппинг специфичных для Netty и Project Reactor исключений, которые не встречаются
 * в классическом Servlet API.
 * <p>
 * Поддерживает безопасную работу с опциональными зависимостями (Spring Security) через Reflection,
 * что позволяет использовать стартер в микросервисах без подключенного модуля безопасности.
 *
 * @author Ivan Sergienko
 * @since 1.1.0
 */
public class ReactiveHttpStatusResolver implements HttpStatusResolver {

    /**
     * Делегат, реализующий базовую стратегию разрешения статусов.
     */
    private final HttpStatusResolver delegate;

    /**
     * Статическая карта маппинга реактивных исключений на HTTP-статусы.
     * Инициализируется один раз при загрузке класса.
     */
    private static final Map<Class<? extends Throwable>, HttpStatus> REACTIVE_EXCEPTION_MAPPINGS;

    static {
        Map<Class<? extends Throwable>, HttpStatus> map = new HashMap<>();

        safelyRegisterExceptionMapping(
            map,
            "org.springframework.security.access.AccessDeniedException",
            HttpStatus.FORBIDDEN
        );
        safelyRegisterExceptionMapping(
            map,
            "org.springframework.security.core.AuthenticationException",
            HttpStatus.UNAUTHORIZED
        );
        map.put(DecodingException.class, HttpStatus.BAD_REQUEST);
        map.put(WebExchangeBindException.class, HttpStatus.BAD_REQUEST);
        map.put(ServerWebInputException.class, HttpStatus.BAD_REQUEST);
        map.put(UnsupportedMediaTypeStatusException.class, HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        map.put(NotAcceptableStatusException.class, HttpStatus.NOT_ACCEPTABLE);
        map.put(MethodNotAllowedException.class, HttpStatus.METHOD_NOT_ALLOWED);

        REACTIVE_EXCEPTION_MAPPINGS = Collections.unmodifiableMap(map);
    }

    /**
     * Создает резолвер-декоратор.
     *
     * @param delegate базовый резолвер, которому делегируется первоначальная проверка.
     */
    public ReactiveHttpStatusResolver(HttpStatusResolver delegate) {
        this.delegate = delegate;
    }

    /**
     * Определяет HTTP-статус для переданного исключения с учетом специфики WebFlux.
     * <p>
     * Алгоритм:
     * 1. Вызывается базовый резолвер.
     * 2. Если результат 500 (UNKNOWN), происходит поиск в специфичной карте реактивных исключений.
     *
     * @param e исключение для анализа.
     * @return подходящий HTTP-статус.
     */
    @Override
    public HttpStatus determineHttpStatus(Throwable e) {

        HttpStatus status = delegate.determineHttpStatus(e);

        if (status == HttpStatus.INTERNAL_SERVER_ERROR) {
            return REACTIVE_EXCEPTION_MAPPINGS
                .entrySet()
                .stream()
                .filter(entry -> entry.getKey().isInstance(e))
                .findFirst()
                .map(Map.Entry::getValue)
                .orElse(status);
        }
        return status;
    }
}
