package ru.astondevs.mycare.logging.filter;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import ru.astondevs.mycare.logging.constant.ErrorResponseKeys;
import ru.astondevs.mycare.logging.constant.LogKeys;
import ru.astondevs.mycare.logging.constant.TracingConstants;

/**
 * Фильтр строгого контроля Correlation ID для Servlet-приложений (MVC).
 * <p>
 * Проверяет наличие обязательного заголовка во входящих HTTP-запросах.
 * Если заголовок отсутствует, возвращает 400 Bad Request и прерывает обработку.
 * <p>
 * Исключение: запросы с методом OPTIONS пропускаются без проверки.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@RequiredArgsConstructor
public class ServletStrictCorrelationFilter implements Filter {

    /**
     * Экземпляр Jackson ObjectMapper для сериализации объектов ошибок в формат JSON.
     * Используется при формировании HTTP-ответа 400 Bad Request в случае отсутствия заголовка.
     */
    private final ObjectMapper objectMapper;

    /**
     * Выполняет фильтрацию входящего запроса.
     *
     * @param request  входящий запрос.
     * @param response исходящий ответ.
     * @param chain    цепочка фильтров.
     * @throws IOException      в случае ошибок ввода-вывода.
     * @throws ServletException в случае ошибок сервлета.
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException {

        if (request instanceof HttpServletRequest httpRequest &&
            response instanceof HttpServletResponse httpResponse) {

            if (HttpMethod.OPTIONS.matches(httpRequest.getMethod())) {
                chain.doFilter(request, response);
                return;
            }

            String correlationId = httpRequest.getHeader(TracingConstants.CORRELATION_ID_HEADER);

            if (correlationId == null || correlationId.isBlank()) {
                handleMissingHeader(httpRequest, httpResponse);
                return;
            }
        }

        chain.doFilter(request, response);
    }

    /**
     * Обрабатывает ситуацию отсутствия заголовка: логирует ошибку и пишет JSON-ответ.
     *
     * @param request  HTTP-запрос.
     * @param response HTTP-ответ.
     * @throws IOException при ошибке записи в поток ответа.
     */
    private void handleMissingHeader(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {

        log.warn("Request rejected: missing mandatory correlation header",
            keyValue(LogKeys.HTTP_STATUS, HttpStatus.BAD_REQUEST.value()),
            keyValue(LogKeys.REQUEST_URI, request.getRequestURI()),
            keyValue(LogKeys.METHOD, request.getMethod())
        );

        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        Map<String, Object> errorResponse = Map.of(
            ErrorResponseKeys.TIMESTAMP, Instant.now().toString(),
            ErrorResponseKeys.STATUS, HttpStatus.BAD_REQUEST.value(),
            ErrorResponseKeys.ERROR, "Bad Request",
            ErrorResponseKeys.MESSAGE, "Missing mandatory header: " +
                                       TracingConstants.CORRELATION_ID_HEADER,
            ErrorResponseKeys.PATH, request.getRequestURI()
        );

        objectMapper.writeValue(response.getOutputStream(), errorResponse);
    }
}
