package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import static ru.astondevs.mycare.starterexceptionhandler.service.impl.ExceptionMappingUtils.safelyRegisterExceptionMapping;
import org.springframework.beans.ConversionNotSupportedException;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.context.request.async.AsyncRequestTimeoutException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.NoHandlerFoundException;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Специализированная реализация резолвера статусов для Spring MVC (Servlet API).
 * <p>
 * Данный класс применяет паттерн "Декоратор" (Decorator), оборачивая базовую логику
 * определения статуса и дополняя её обработкой специфичных для сервлетного стека исключений.
 * <p>
 * Это позволяет централизованно обрабатывать стандартные ошибки фреймворка Spring MVC,
 * такие как 405 Method Not Allowed, 415 Unsupported Media Type или ошибки валидации бинов,
 * не заставляя прикладного разработчика писать для них отдельные обработчики.
 *
 * @author Ivan Sergienko
 * @since 1.1.0
 */
public class ServletHttpStatusResolver implements HttpStatusResolver {

    /**
     * Делегат, реализующий базовую стратегию разрешения статусов.
     * Обычно это экземпляр {@link CommonHttpStatusResolver}, который проверяет
     * аннотации и маркерные интерфейсы.
     */
    private final HttpStatusResolver delegate;

    /**
     * Статическая карта маппинга стандартных исключений Spring MVC на HTTP-статусы.
     * Используется как fallback-механизм, если делегат не смог определить статус.
     * <p>
     * Карта неизменяема и инициализируется при загрузке класса.
     */
    private static final Map<Class<? extends Throwable>, HttpStatus> MVC_EXCEPTION_MAPPINGS;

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
        map.put(HttpRequestMethodNotSupportedException.class, HttpStatus.METHOD_NOT_ALLOWED);
        map.put(HttpMediaTypeNotSupportedException.class, HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        map.put(HttpMediaTypeNotAcceptableException.class, HttpStatus.NOT_ACCEPTABLE);
        map.put(MissingPathVariableException.class, HttpStatus.INTERNAL_SERVER_ERROR);
        map.put(MissingServletRequestParameterException.class, HttpStatus.BAD_REQUEST);
        map.put(ServletRequestBindingException.class, HttpStatus.BAD_REQUEST);
        map.put(ConversionNotSupportedException.class, HttpStatus.INTERNAL_SERVER_ERROR);
        map.put(TypeMismatchException.class, HttpStatus.BAD_REQUEST);
        map.put(HttpMessageNotReadableException.class, HttpStatus.BAD_REQUEST);
        map.put(HttpMessageNotWritableException.class, HttpStatus.INTERNAL_SERVER_ERROR);
        map.put(MethodArgumentNotValidException.class, HttpStatus.BAD_REQUEST);
        map.put(MissingServletRequestPartException.class, HttpStatus.BAD_REQUEST);
        map.put(BindException.class, HttpStatus.BAD_REQUEST);
        map.put(NoHandlerFoundException.class, HttpStatus.NOT_FOUND);
        map.put(AsyncRequestTimeoutException.class, HttpStatus.SERVICE_UNAVAILABLE);

        MVC_EXCEPTION_MAPPINGS = Collections.unmodifiableMap(map);
    }

    /**
     * Конструктор для создания декоратора.
     *
     * @param delegate базовый резолвер, которому будет передано управление в первую очередь.
     */
    public ServletHttpStatusResolver(HttpStatusResolver delegate) {
        this.delegate = delegate;
    }

    /**
     * Определяет HTTP-статус для переданного исключения с учетом специфики Servlet API.
     * <p>
     * Алгоритм работы:
     * <ol>
     * <li>Вызывает делегата для проверки наличия явных аннотаций или интерфейсов.</li>
     * <li>Если делегат вернул {@code 500 Internal Server Error} (что означает "не знаю"),
     * выполняется поиск соответствия в карте стандартных исключений Spring MVC.</li>
     * </ol>
     *
     * @param e исключение для анализа.
     * @return наиболее подходящий HTTP-статус.
     */
    @Override
    public HttpStatus determineHttpStatus(Throwable e) {
        HttpStatus status = delegate.determineHttpStatus(e);

        if (status == HttpStatus.INTERNAL_SERVER_ERROR) {

            return MVC_EXCEPTION_MAPPINGS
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
