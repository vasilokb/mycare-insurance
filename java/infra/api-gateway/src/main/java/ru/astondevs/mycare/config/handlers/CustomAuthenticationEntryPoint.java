package ru.astondevs.mycare.config.handlers;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.server.ServerAuthenticationEntryPoint;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import ru.astondevs.mycare.utils.ErrorResponseDto;

/**
 * Кастомный обработчик для ошибок аутентификации (HTTP 401 Unauthorized) в Spring Security для
 * WebFlux.
 * <p>
 * Этот класс реализует интерфейс {@link ServerAuthenticationEntryPoint} и используется для
 * обработки ситуаций, когда запрос не содержит валидных учетных данных (например, отсутствующий или
 * недействительный токен). В ответ возвращается JSON-сообщение с кодом 401 и описанием ошибки.
 * <p>
 * Лог обогащается трассировочными данными: userId, keycloakId, метод и URI запроса.
 * <p>
 * Пример использования: Регистрируется в конфигурации безопасности для обработки исключений
 * {@link AuthenticationException}.
 *
 * @author Александр Зуев
 * @since 1.0
 */
@Slf4j
@RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements ServerAuthenticationEntryPoint {

    /**
     * ObjectMapper для сериализации объектов в JSON.
     * <p>
     * Используется для преобразования {@link ErrorResponseDto} в байтовый массив JSON при
     * формировании ответа об ошибке аутентификации.
     */
    private final ObjectMapper objectMapper;

    /**
     * Обрабатывает исключение аутентификации и возвращает кастомный JSON-ответ с кодом 401.
     * <p>
     * Метод извлекает трассировочные данные (userId, keycloakId, метод и URI запроса), логирует их
     * с использованием structured logging, устанавливает статус ответа на 401 Unauthorized и тип
     * контента на application/json. Создает {@link ErrorResponseDto}, сериализует его в JSON на
     * отдельном потоке и записывает в тело ответа. В случае ошибок сериализации вызывает обработчик
     * ошибок. Если ответ уже зафиксирован, логирует предупреждение и возвращает пустой Mono.
     *
     * @param exchange объект {@link ServerWebExchange}, представляющий текущий HTTP-обмен
     * @param exception       исключение {@link AuthenticationException}, вызвавшее ошибку аутентификации
     * @return {@link Mono<Void>} завершающий поток, указывающий на завершение обработки ответа
     */
    @Override
    public Mono<Void> commence(ServerWebExchange exchange, AuthenticationException exception) {
        String userId = getHeaderOrDefault(exchange, "X-User-Id");
        String keycloakId = getHeaderOrDefault(exchange, "X-Keycloak-Id");
        String method = getMethodOrUnknown(exchange);
        String uri = getUriOrUnknown(exchange);

        log.info("Требуется авторизация",
            keyValue("userId", userId),
            keyValue("keycloakId", keycloakId),
            keyValue("method", method),
            keyValue("uri", uri),
            keyValue("error", exception.getMessage())
        );

        ServerHttpResponse response = exchange.getResponse();

        if (response.isCommitted()) {
            log.warn("Ответ уже был отправлен, невозможно записать ошибку 401",
                keyValue("userId", userId));

            return Mono.empty();
        }

        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);

        return Mono.fromCallable(() -> createErrorBody(exception))
            .subscribeOn(Schedulers.boundedElastic())
            .map(bytes -> response.bufferFactory().wrap(bytes))
            .flatMap(buffer ->
                response.writeWith(Mono.just(buffer))
                    .doOnError(err -> DataBufferUtils.release(buffer))
            )
            .onErrorResume(error -> handleSerializationError(exchange, userId, keycloakId, error));
    }

    /**
     * Создает тело ошибки в виде байтового массива.
     * <p>
     * Формирует {@link ErrorResponseDto} для ошибки 401 и сериализует его в JSON. Выполняется в
     * отдельном потоке для избежания блокировки основного потока.
     *
     * @param ex исключение аутентификации {@link AuthenticationException}
     * @return байтовый массив JSON-ответа
     * @throws JsonProcessingException если сериализация не удалась
     */
    private byte[] createErrorBody(AuthenticationException ex) throws JsonProcessingException {
        ErrorResponseDto errorResponse = new ErrorResponseDto(
            HttpStatus.UNAUTHORIZED.value(),
            "UNAUTHORIZED",
            "Требуется авторизация.",
            "Для выполнения запроса необходимо авторизоваться. Убедитесь, что вы вошли в систему."
        );
        return objectMapper.writeValueAsBytes(errorResponse);
    }

    /**
     * Обрабатывает ошибки сериализации JSON.
     * <p>
     * Логирует ошибку и отправляет fallback-ответ "Unauthorized". Освобождает ресурсы в случае
     * ошибки.
     *
     * @param exchange   объект обмена {@link ServerWebExchange}
     * @param userId     идентификатор пользователя
     * @param keycloakId идентификатор Keycloak
     * @param exception  исключение сериализации
     * @return {@link Mono<Void>} завершающий поток
     */
    private Mono<Void> handleSerializationError(ServerWebExchange exchange, String userId,
        String keycloakId, Throwable exception) {
        log.error("Ошибка при сериализации JSON для ответа 401",
            keyValue("userId", userId),
            keyValue("keycloakId", keycloakId),
            exception);

        return exchange.getResponse()
            .writeWith(Mono.fromCallable(() -> {
                DataBuffer buffer = exchange.getResponse().bufferFactory()
                    .wrap("UNAUTHORIZED".getBytes());
                return buffer;
            }))
            .onErrorResume(e -> {
                log.error("Не удалось отправить fallback-ответ об ошибке 401",
                    keyValue("userId", userId),
                    e);
                return Mono.empty();
            });
    }

    /**
     * Извлекает значение заголовка или возвращает значение по умолчанию.
     * <p>
     * Безопасно получает первый заголовок по имени. В случае ошибки логирует и возвращает
     * "UNKNOWN".
     *
     * @param exchange   объект обмена {@link ServerWebExchange}
     * @param headerName имя заголовка
     * @return значение заголовка или "MISSING"/"UNKNOWN"
     */
    private String getHeaderOrDefault(ServerWebExchange exchange, String headerName) {
        try {
            String value = exchange.getRequest().getHeaders().getFirst(headerName);
            return value != null ? value : "MISSING";
        } catch (Exception e) {
            log.debug("Не удалось извлечь заголовок",
                keyValue("headerName", headerName),
                e);
            return "UNKNOWN";
        }
    }

    /**
     * Безопасно извлекает HTTP-метод из запроса.
     * <p>
     * Возвращает строковое представление метода или "UNKNOWN", если метод отсутствует. В случае
     * ошибки логирует исключение и возвращает "UNKNOWN".
     *
     * @param exchange объект обмена {@link ServerWebExchange}
     * @return HTTP-метод или значение по умолчанию
     */
    private String getMethodOrUnknown(ServerWebExchange exchange) {
        try {
            var method = exchange.getRequest().getMethod();
            return method != null ? method.name() : "UNKNOWN";
        } catch (Exception e) {
            log.error("Ошибка при извлечении HTTP метода",
                keyValue("exception", e.getClass().getSimpleName()),
                e);
            return "UNKNOWN";
        }
    }

    /**
     * Безопасно извлекает URI из запроса.
     * <p>
     * Возвращает строковое представление URI или "UNKNOWN", если URI отсутствует. В случае ошибки
     * логирует исключение и возвращает "UNKNOWN".
     *
     * @param exchange объект обмена {@link ServerWebExchange}
     * @return URI запроса или значение по умолчанию
     */
    private String getUriOrUnknown(ServerWebExchange exchange) {
        try {
            return exchange.getRequest().getURI().toString();
        } catch (Exception e) {
            log.error("Ошибка при извлечении URI", e);
            return "UNKNOWN";
        }
    }

    /**
     * Создает экземпляр CustomAuthenticationEntryPoint с заданным ObjectMapper.
     * <p>
     * Статический фабричный метод для инициализации обработчика с маппером JSON.
     *
     * @param objectMapper маппер для сериализации {@link ObjectMapper}
     * @return новый экземпляр {@link CustomAuthenticationEntryPoint}
     */
    public static CustomAuthenticationEntryPoint create(ObjectMapper objectMapper) {
        return new CustomAuthenticationEntryPoint(objectMapper);
    }
}
