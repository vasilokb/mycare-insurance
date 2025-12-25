package ru.astondevs.mycare.starterexceptionhandler.handler;

import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorLogEnricher;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorResponseFactory;
import ru.astondevs.mycare.starterexceptionhandler.service.ErrorTraceEnricher;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import ru.astondevs.mycare.starterexceptionhandler.service.MetricsService;

/**
 * Центральный оркестратор процесса обработки исключений.
 * <p>
 * Этот компонент развязывает глобальные перехватчики (Servlet/Reactive) и конкретные сервисы
 * логики (логирование, метрики, формирование ответа). Такое разделение позволяет менять
 * логику обработки в одном месте, не затрагивая транспортный слой (MVC или WebFlux).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class ExceptionHandlerDelegate {

    /**
     * Сервис для регистрации метрик в системе мониторинга (Micrometer).
     */
    private final MetricsService metricsService;

    /**
     * Сервис для структурного логирования ошибок с контекстом.
     */
    private final ErrorLogEnricher logEnricher;

    /**
     * Сервис для обогащения спанов распределенной трассировки (Tracing).
     */
    private final ErrorTraceEnricher traceEnricher;

    /**
     * Фабрика для создания стандартизированных DTO ответов об ошибках.
     */
    private final ErrorResponseFactory responseFactory;

    /**
     * Стратегия определения HTTP-статуса на основе типа исключения.
     */
    private final HttpStatusResolver httpStatusResolver;

    /**
     * Имя текущего микросервиса (из конфигурации spring.application.name).
     */
    private final String applicationName;

    public ExceptionHandlerDelegate(
        MetricsService metricsService,
        ErrorLogEnricher logEnricher,
        ErrorTraceEnricher traceEnricher,
        ErrorResponseFactory responseFactory,
        HttpStatusResolver httpStatusResolver,
        String applicationName
    ) {
        this.metricsService = metricsService;
        this.logEnricher = logEnricher;
        this.traceEnricher = traceEnricher;
        this.responseFactory = responseFactory;
        this.httpStatusResolver = httpStatusResolver;
        this.applicationName = applicationName;
    }

    /**
     * Определяет HTTP-статус на основе типа исключения.
     *
     * @param e перехваченное исключение.
     * @return определенный {@link HttpStatus}.
     */
    public HttpStatus determineHttpStatus(Throwable e) {
        return httpStatusResolver.determineHttpStatus(e);
    }

    /**
     * Выполняет комплекс действий по observability (наблюдаемости).
     * <p>
     * Гарантирует атомарное выполнение:
     * 1. Записи структурированного лога.
     * 2. Обогащения текущего Span трассировки.
     * 3. Инкрементации бизнес-метрик.
     *
     * @param e      перехваченное исключение.
     * @param status финальный HTTP-статус.
     */
    public void processLogAndTrace(Throwable e, HttpStatus status) {
        logEnricher.enrich(e, status);
        traceEnricher.enrich(e, status);
        metricsService.incrementErrorMetrics(e, applicationName, status);
    }

    /**
     * Формирует финальный объект ответа для клиента.
     *
     * @param e      перехваченное исключение (источник деталей ошибки).
     * @param status HTTP-статус (источник заголовка ошибки).
     * @return DTO {@link ErrorResponse}.
     */
    public ErrorResponse createErrorResponse(Throwable e, HttpStatus status) {
        return responseFactory.create(e, status);
    }
}
