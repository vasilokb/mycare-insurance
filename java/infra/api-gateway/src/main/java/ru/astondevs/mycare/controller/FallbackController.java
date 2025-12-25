package ru.astondevs.mycare.controller;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.CIRCUITBREAKER_EXECUTION_EXCEPTION_ATTR;
import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.GATEWAY_ORIGINAL_REQUEST_URL_ATTR;

import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.utils.ErrorResponseDto;

/**
 * Контроллер для обработки fallback-ответов при недоступности сервисов. Предоставляет эндпоинты для
 * возврата стандартизированных ошибок, когда целевые сервисы не отвечают или Circuit Breaker
 * переходит в состояние "разомкнуто".
 *
 * <p>Используется в связке с Spring Cloud Gateway для предоставления
 * дружелюбных ответов при сбоях в маршрутизации запросов.</p>
 *
 * @author Aleksandr Zuev
 * @since 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    /**
     * Обработчик fallback для недоступных сервисов. Возвращает стандартизированный ответ со
     * статусом 503 SERVICE_UNAVAILABLE и информационным сообщением на русском языке.
     *
     * <p>Используется в следующих сценариях:</p>
     * <ul>
     *   <li>Сервис временно недоступен</li>
     *   <li>Превышены таймауты ожидания ответа</li>
     *   <li>Circuit Breaker находится в состоянии "разомкнут"</li>
     * </ul>
     *
     * @return {@link Mono} с ResponseEntity, содержащим {@link ErrorResponseDto} и статус HTTP 503
     * SERVICE_UNAVAILABLE
     */
    @RequestMapping("/service")
    public Mono<ResponseEntity<ErrorResponseDto>> serviceFallback(ServerWebExchange exchange) {

        Throwable exception = exchange.getAttribute(CIRCUITBREAKER_EXECUTION_EXCEPTION_ATTR);

        String originalUrl = "unknown";
        Set<String> urls = exchange.getAttribute(GATEWAY_ORIGINAL_REQUEST_URL_ATTR);
        if (urls != null && !urls.isEmpty()) {
            originalUrl = urls.iterator().next();
        }

        log.error("Circuit Breaker fallback triggered",
            keyValue("status", HttpStatus.SERVICE_UNAVAILABLE.value()),
            keyValue("targetUrl", originalUrl),
            keyValue("exceptionClass",
                exception != null ? exception.getClass().getSimpleName() : "none"),
            keyValue("exceptionMessage", exception != null ? exception.getMessage() : "no details")
        );

        ErrorResponseDto error = new ErrorResponseDto(
            HttpStatus.SERVICE_UNAVAILABLE.value(),
            HttpStatus.SERVICE_UNAVAILABLE.getReasonPhrase(),
            "Сервис временно недоступен",
            "Сервис недоступен или перегружен. Пожалуйста, попробуйте позже."
        );

        return Mono.just(ResponseEntity
            .status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(error));
    }
}
