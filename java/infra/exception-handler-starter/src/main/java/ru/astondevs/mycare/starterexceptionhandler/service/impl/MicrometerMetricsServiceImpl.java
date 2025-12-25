package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.service.MetricsService;

/**
 * Реализация сервиса метрик на базе Micrometer.
 * <p>
 * Данный класс отвечает за регистрацию бизнес-метрик, связанных с обработкой исключений.
 * Сервис корректно внедряет {@link MeterRegistry}, что обеспечивает тестируемость и совместимость
 * с различными системами мониторинга (Prometheus и др.).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RequiredArgsConstructor
public class MicrometerMetricsServiceImpl implements MetricsService {

    /**
     * Реестр метрик, предоставляемый Spring Boot Actuator.
     * Используется для регистрации и хранения счетчиков событий.
     */
    private final MeterRegistry meterRegistry;

    /**
     * Инкрементирует счетчик ошибок с набором детализирующих тегов.
     * <p>
     * Метрика {@code application.exceptions.total} позволяет строить дашборды с разбивкой по:
     * <ul>
     * <li><b>app_name</b>: имя микросервиса (важно в распределенной системе).</li>
     * <li><b>exception_type</b>: класс исключения (например, {@code NullPointerException}).</li>
     * <li><b>status_code</b>: HTTP-код ответа (например, 500).</li>
     * <li><b>outcome</b>: группа статусов (например, {@code SERVER_ERROR} или {@code CLIENT_ERROR}).</li>
     * </ul>
     *
     * @param e               перехваченное исключение (используется для получения имени класса).
     * @param applicationName имя текущего приложения (для фильтрации в агрегаторе метрик).
     * @param status          финальный HTTP-статус, определенный для этого исключения.
     */
    @Override
    public void incrementErrorMetrics(
        Throwable e,
        String applicationName,
        HttpStatus status
    ) {
        if (meterRegistry == null) {
            return;
        }

        Counter.builder("application.exceptions.total")
            .tag("app_name", applicationName != null ? applicationName : "unknown")
            .tag("exception_type", e.getClass().getSimpleName())
            .tag("status_code", String.valueOf(status.value()))
            .tag("outcome", status.series().name())
            .description("Total number of exceptions handled by global handler")
            .register(meterRegistry)
            .increment();
    }
}
