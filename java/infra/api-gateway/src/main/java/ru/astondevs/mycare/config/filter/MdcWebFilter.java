package ru.astondevs.mycare.config.filter;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import io.micrometer.tracing.BaggageInScope;
import io.micrometer.tracing.Tracer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;
import reactor.core.publisher.SignalType;
import ru.astondevs.mycare.utils.HttpUtils;

/**
 * Web-фильтр для инициализации и управления контекстом распределенной трассировки (Baggage) в
 * асинхронной реактивной среде Spring WebFlux.
 * <p>
 * Этот фильтр является единой точкой входа в систему для всех внешних запросов. Его основная задача
 * — извлечь ключевую бизнес-информацию из HTTP-заголовков, создать на ее основе Baggage и
 * гарантировать его корректную передачу и очистку на протяжении всего жизненного цикла запроса.
 * <p>
 * <b>Ключевые архитектурные решения:</b>
 * <ul>
 * <li>Используется современное API Micrometer Tracing ({@code .makeCurrent()}).</li>
 * <li>Вся логика обернута в {@link Mono#defer(java.util.function.Supplier)} для корректной работы
 * в реактивном контексте и интеграции с библиотекой 'context-propagation'.</li>
 * <li>Применяется явное ручное управление жизненным циклом {@link BaggageInScope} с гарантированной
 * LIFO-очисткой в блоке {@link Mono#doFinally(java.util.function.Consumer)} для максимальной надежности.</li>
 * <li>Реализована защита от синхронных ошибок на этапе создания контекста для предотвращения утечек.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 2.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MdcWebFilter implements WebFilter {

    /**
     * Карта для сопоставления имен HTTP-заголовков с именами полей в Baggage. Имена полей в Baggage
     * принято писать в kebab-case для совместимости со стандартом W3C.
     */
    private static final Map<String, String> HEADER_TO_BAGGAGE_MAP = Map.of(
        "X-Correlation-Id", "correlation-id",
        "X-Client-Id", "client-id",
        "User-Agent", "user-agent"
    );

    /**
     * Основной бин Micrometer Tracing для взаимодействия с трейсами и Baggage.
     */
    private final Tracer tracer;

    /**
     * Основной метод фильтра, который перехватывает каждый входящий запрос, обогащает контекст
     * трассировки через Baggage и передает управление дальше по цепочке.
     *
     * @param exchange предоставляет доступ к HTTP-запросу и ответу.
     * @param chain    позволяет передать управление следующему фильтру в цепочке.
     * @return {@code Mono<Void>}, который завершается сигналом onComplete после того, как вся
     * цепочка фильтров и обработчиков будет выполнена.
     */
    @Override
    @NonNull
    public Mono<Void> filter(@NonNull ServerWebExchange exchange, @NonNull WebFilterChain chain) {

        return Mono.defer(() -> {

            List<BaggageInScope> baggageScopes = new ArrayList<>();

            try {
                HEADER_TO_BAGGAGE_MAP.forEach((header, baggageKey) ->
                    createAndTrackScope(
                        baggageScopes,
                        baggageKey,
                        exchange.getRequest().getHeaders().getFirst(header)
                    )
                );

                if (tracer.getBaggage("correlation-id").get() == null) {
                    createAndTrackScope(
                        baggageScopes,
                        "correlation-id",
                        UUID.randomUUID().toString()
                    );
                }

                return HttpUtils.returnValidClientIp(exchange.getRequest())
                    .doOnNext(ip -> {
                        if (ip != null && !ip.isBlank()) {
                            createAndTrackScope(
                                baggageScopes,
                                "ip-address",
                                ip
                            );
                        }
                    })
                    .onErrorResume(e -> {
                        log.warn("Failed to get client IP",
                            keyValue("error", e.getMessage()));

                        return Mono.empty();
                    })
                    .then(chain.filter(exchange))
                    .doFinally(signal -> closeScopes(baggageScopes, signal));

            } catch (Throwable t) {
                log.error("Synchronous error during Baggage creation",
                    keyValue("error_type", t.getClass().getSimpleName()),
                    keyValue("message", t.getMessage()),
                    t
                );

                closeScopes(baggageScopes, null);

                if (t instanceof Error) {
                    throw (Error) t;
                }

                return Mono.error(t);
            }
        });
    }

    /**
     * Создает и активирует {@link BaggageInScope} для указанной пары ключ-значение и добавляет его
     * в список для последующей очистки.
     *
     * @param baggageInScopes список для отслеживания активных scope'ов.
     * @param baggageKey      ключ поля Baggage (например, "correlation-id").
     * @param baggageValue    значение поля Baggage.
     */
    private void createAndTrackScope(
        List<BaggageInScope> baggageInScopes,
        String baggageKey,
        String baggageValue) {

        if (baggageValue != null && !baggageValue.isBlank()) {
            baggageInScopes.add(
                tracer.getBaggage(baggageKey).makeCurrent(baggageValue)
            );
        }
    }

    /**
     * Выполняет закрытие всех отслеживаемых {@link BaggageInScope} в обратном порядке (LIFO) и
     * выполняет "хирургическую" очистку MDC.
     *
     * @param baggageInScopes список активных scope'ов для закрытия.
     * @param signal          сигнал завершения реактивной цепочки (onComplete, onError, cancel).
     */
    private void closeScopes(List<BaggageInScope> baggageInScopes, SignalType signal) {
        log.trace("Cleaning up baggage scopes",
            keyValue("scope_count", baggageInScopes.size()),
            keyValue("termination_signal", signal != null ? signal.name() : "UNKNOWN")
        );

        for (int i = baggageInScopes.size() - 1; i >= 0; i--) {
            try {
                baggageInScopes.get(i).close();
            } catch (Exception e) {
                log.warn("Failed to close BaggageInScope. This might indicate a context leak.",
                    keyValue("error_type", e.getClass().getSimpleName()),
                    keyValue("message", e.getMessage())
                );
            }
        }

        HEADER_TO_BAGGAGE_MAP.values().forEach(MDC::remove);
        MDC.remove("ip-address");
    }
}
