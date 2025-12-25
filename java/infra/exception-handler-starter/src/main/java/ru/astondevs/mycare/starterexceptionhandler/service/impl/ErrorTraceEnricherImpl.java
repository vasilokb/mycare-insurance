package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorTraceEnricher;

/**
 * Реализация обогатителя трассировки (Distributed Tracing).
 * <p>
 * Отвечает за интеграцию ошибок в текущий контекст наблюдения (Observability).
 * Добавляет в активный Span семантические атрибуты (Tags) в соответствии с конвенциями
 * OpenTelemetry, что позволяет визуализировать ошибки в системах типа Jaeger или Grafana Tempo.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class ErrorTraceEnricherImpl implements ErrorTraceEnricher {

    /**
     * Трейсер Micrometer, предоставляющий доступ к текущему контексту трассировки.
     */
    private final Tracer tracer;

    /**
     * Обогащает текущий активный Span данными о произошедшем исключении.
     * <p>
     * Выполняет следующие действия:
     * <ol>
     * <li>Устанавливает тег {@code error=true}.</li>
     * <li>Добавляет HTTP-статус и тип исключения.</li>
     * <li>Безопасно извлекает точку возникновения ошибки (класс и метод) из стектрейса.</li>
     * <li>Фиксирует само исключение в спане для детального анализа.</li>
     * </ol>
     *
     * @param e      перехваченное исключение.
     * @param status HTTP-статус, соответствующий ошибке.
     */
    @Override
    public void enrich(Throwable e, HttpStatus status) {
        if (tracer == null) {
            return;
        }

        Span currentSpan = tracer.currentSpan();
        if (currentSpan != null) {
            currentSpan.tag("http.status_code", String.valueOf(status.value()));
            currentSpan.tag("error", "true");
            currentSpan.tag("error.type", e.getClass().getSimpleName());
            currentSpan.error(e);

            StackTraceElement[] stackTrace = e.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                StackTraceElement element = stackTrace[0];
                currentSpan.tag("exception.class", element.getClassName());
                currentSpan.tag("exception.method", element.getMethodName());
            }
        }
    }
}
