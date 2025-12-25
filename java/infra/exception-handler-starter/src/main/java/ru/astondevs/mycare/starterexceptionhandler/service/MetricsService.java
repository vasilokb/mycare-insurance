package ru.astondevs.mycare.starterexceptionhandler.service;

import org.springframework.http.HttpStatus;

/**
 * Контракт для сервиса сбора бизнес-метрик по ошибкам.
 * <p>
 * Реализация этого интерфейса отвечает за регистрацию фактов возникновения исключений
 * в системах мониторинга (Prometheus, VictoriaMetrics и др.).
 * Метрики должны позволять строить алерты на основе частоты ошибок (Rate) и их типов.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public interface MetricsService {

    /**
     * Регистрирует факт возникновения ошибки.
     *
     * @param e               перехваченное исключение (используется для классификации по типу).
     * @param applicationName имя текущего микросервиса (tag: app_name).
     * @param status          HTTP-статус ответа (tag: status_code).
     */
    void incrementErrorMetrics(
        Throwable e,
        String applicationName,
        HttpStatus status
    );
}
