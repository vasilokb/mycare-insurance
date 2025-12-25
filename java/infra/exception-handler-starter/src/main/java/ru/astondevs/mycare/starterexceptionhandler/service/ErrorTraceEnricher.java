package ru.astondevs.mycare.starterexceptionhandler.service;

import org.springframework.http.HttpStatus;

/**
 * Контракт для интеграции с системами распределенной трассировки (Distributed Tracing).
 * <p>
 * Реализация должна добавлять семантические атрибуты (Tags) и события (Events)
 * в текущий активный Span, чтобы ошибка была видна на таймлайне запроса в UI
 * (Jaeger, Zipkin, Grafana Tempo).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface ErrorTraceEnricher {

    /**
     * Добавляет метаданные ошибки в текущий контекст трассировки.
     *
     * @param e      перехваченное исключение.
     * @param status HTTP-статус ответа.
     */
    void enrich(Throwable e, HttpStatus status);
}
