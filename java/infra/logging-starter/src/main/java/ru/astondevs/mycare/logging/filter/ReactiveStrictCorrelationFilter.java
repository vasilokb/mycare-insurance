package ru.astondevs.mycare.logging.filter;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.lang.NonNull;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.logging.constant.ErrorResponseKeys;
import ru.astondevs.mycare.logging.constant.LogKeys;
import ru.astondevs.mycare.logging.constant.TracingConstants;

/**
 * Фильтр строгого контроля Correlation ID для Reactive-приложений (WebFlux).
 * <p>
 * Блокирует выполнение запроса с кодом 400 Bad Request, если отсутствует обязательный
 * заголовок трассировки.
 * <p>
 * Исключение: запросы с методом OPTIONS пропускаются без проверки.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@RequiredArgsConstructor
public class ReactiveStrictCorrelationFilter implements WebFilter {

    /**
     * Экземпляр Jackson ObjectMapper для асинхронной записи JSON-ответа в DataBuffer.
     * Необходим для формирования структурированного сообщения об ошибке при нарушении контракта трассировки.
     */
    private final ObjectMapper objectMapper;

    /**
     * Реализует основную логику валидации входящего запроса на соответствие контракту трассировки.
     * <p>
     * Метод выполняет следующие действия:
     * <ol>
     * <li>Пропускает без проверки запросы с методом {@code OPTIONS}, так как браузеры
     * технически не могут передавать кастомные заголовки на этом этапе.</li>
     * <li>Проверяет наличие обязательного заголовка {"X-Correlation-Id"}.</li>
     * <li>Если заголовок отсутствует — прерывает цепочку выполнения и возвращает клиенту ошибку 400 Bad Request.</li>
     * <li>Если заголовок присутствует — делегирует управление следующему фильтру в цепочке ({@code chain.filter}).</li>
     * </ol>
     *
     * @param exchange контекст текущего HTTP-обмена, предоставляющий доступ к запросу и ответу.
     * @param chain    цепочка веб-фильтров для продолжения обработки запроса.
     * @return {@link Mono}, сигнализирующий о завершении обработки (либо передача управления дальше, либо запись ошибки).
     */
    @Override
    @NonNull
    public Mono<Void> filter(@NonNull ServerWebExchange exchange, @NonNull WebFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        if (request.getMethod() == HttpMethod.OPTIONS) {
            return chain.filter(exchange);
        }

        String correlationId = request.getHeaders().getFirst(TracingConstants.CORRELATION_ID_HEADER);

        if (correlationId == null || correlationId.isBlank()) {
            return handleMissingHeader(exchange);
        }

        return chain.filter(exchange);
    }

    /**
     * Формирует ответ с ошибкой при отсутствии заголовка.
     *
     * @param exchange текущий обмен.
     * @return Mono<Void> после записи ответа.
     */
    private Mono<Void> handleMissingHeader(ServerWebExchange exchange) {
        log.warn("Request rejected: missing mandatory correlation header",
            keyValue(LogKeys.HTTP_STATUS, HttpStatus.BAD_REQUEST.value()),
            keyValue(LogKeys.REQUEST_URI, exchange.getRequest().getURI().toString()),
            keyValue(LogKeys.METHOD_NAME, exchange.getRequest().getMethod().name())
        );

        exchange.getResponse().setStatusCode(HttpStatus.BAD_REQUEST);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> errorResponse = Map.of(
            ErrorResponseKeys.TIMESTAMP, Instant.now().toString(),
            ErrorResponseKeys.STATUS, HttpStatus.BAD_REQUEST.value(),
            ErrorResponseKeys.ERROR, "Bad Request",
            ErrorResponseKeys.MESSAGE, "Missing mandatory header: " +
                                       TracingConstants.CORRELATION_ID_HEADER,
            ErrorResponseKeys.PATH, exchange.getRequest().getPath().toString()
        );

        try {
            byte[] bytes = objectMapper.writeValueAsBytes(errorResponse);
            DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
            return exchange.getResponse().writeWith(Mono.just(buffer));
        } catch (JsonProcessingException e) {
            log.error("Failed to write error response JSON", e);
            return exchange.getResponse().setComplete();
        }
    }
}
