package ru.astondevs.mycare.logging.config;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import io.micrometer.context.ContextSnapshot;
import io.micrometer.context.ContextSnapshotFactory;
import io.micrometer.core.instrument.Metrics;
import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import jakarta.annotation.PostConstruct;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import ru.astondevs.mycare.logging.constant.LogKeys;
import ru.astondevs.mycare.logging.constant.MetricKeys;
import ru.astondevs.mycare.logging.constant.TracingConstants;

/**
 * Базовая конфигурация механизмов защиты JVM и обработки фатальных ошибок.
 * <p>
 * Перехватывает исключения, которые
 * не были обработаны приложением (включая ошибки в пуле потоков), и обеспечивает:
 * <ul>
 * <li>Структурированное логирование фатальных ошибок с TraceID.</li>
 * <li>Снятие дампа потоков (Thread Dump) для диагностики зависаний.</li>
 * <li>Безопасную обработку {@link OutOfMemoryError} с попыткой сброса логов на диск/сеть.</li>
 * </ul>
 * Не зависит от типа стека (Servlet/Reactive) и загружается всегда.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@RequiredArgsConstructor
public class LoggerConfig {

    /**
     * Трейсер Micrometer для обогащения логов идентификаторами трассировки (TraceID, SpanID).
     */
    private final Tracer tracer;

    /**
     * Константа значения конфигурации для режима жесткого завершения работы ('halt').
     * <p>
     * В этом режиме вызывается {@link Runtime#halt(int)}, что приводит к немедленной
     * остановке процесса операционной системой без вызова shutdown hooks.
     */
    private static final String HALT_SHUTDOWN_MODE = "halt";

    /**
     * Константа значения конфигурации для режима мягкого завершения работы ('exit').
     * <p>
     * В этом режиме вызывается {@link System#exit(int)}, что позволяет Spring
     * и JVM выполнить зарегистрированные shutdown hooks (закрытие пулов соединений и т.д.).
     */
    private static final String EXIT_SHUTDOWN_MODE = "exit";

    /**
     * Константа значения конфигурации для режима отсутствия реакции ('none').
     * <p>
     * При выборе этого режима приложение продолжит работу даже после обнаружения
     * критической ошибки.
     */
    private static final String NONE_SHUTDOWN_MODE = "none";

    /**
     * Имя приложения, используемое для метрик и логов.
     * Значение по умолчанию 'unknown' позволяет избежать NPE при отсутствии свойства.
     */
    @Value("${spring.application.name:unknown}")
    private String applicationName;

    /**
     * Начальный размер буфера для построения дампа потоков.
     * Значение 16384 подобрано эмпирически для среднего микросервиса.
     */
    @Value("${logging.thread-dump-initial-capacity:16384}")
    private int threadDumpInitialCapacity;

    /**
     * Режим завершения работы JVM при фатальной ошибке.
     * <p>
     * Допустимые значения:
     * <ul>
     * <li>'halt' — жесткое убийство процесса через Runtime.halt().</li>
     * <li>'exit' — мягкое завершение через System.exit().</li>
     * <li>'none' — продолжение работы (опасно при OOM).</li>
     * </ul>
     */
    @Value("${logging.fatal-error-shutdown:halt}")
    private String shutdownMode;

    /**
     * Время ожидания (в мс) для отправки логов в асинхронные аппендеры
     * перед завершением процесса при OOM.
     */
    @Value("${logging.oom-flush-timeout-ms:1000}")
    private long oomFlushTimeoutMs;

    /**
     * Проверяет корректность настроек безопасности при запуске контекста.
     * Гарантирует, что приложение не запустится с невалидной конфигурацией аварийного завершения.
     *
     * @throws IllegalArgumentException если задан некорректный режим shutdownMode.
     */
    @PostConstruct
    public void validateConfig() {
        if (!HALT_SHUTDOWN_MODE.equalsIgnoreCase(shutdownMode) &&
            !EXIT_SHUTDOWN_MODE.equalsIgnoreCase(shutdownMode) &&
            !NONE_SHUTDOWN_MODE.equalsIgnoreCase(shutdownMode)) {

            throw new IllegalArgumentException(
                "Invalid logging.fatal-error-shutdown: " + shutdownMode +
                ". Must be 'halt', 'exit', or 'none'."
            );
        }
    }

    /**
     * Регистрирует глобальный {@link Thread.UncaughtExceptionHandler}.
     * <p>
     * Использование {@link CommandLineRunner} гарантирует, что обработчик будет установлен
     * на финальной стадии запуска, не конфликтуя с ранней инициализацией фреймворка.
     *
     * @return раннер для регистрации обработчика.
     */
    @Bean
    public CommandLineRunner uncaughtExceptionHandlerInitializer() {

        return args -> Thread.setDefaultUncaughtExceptionHandler(this::handleFatalError);
    }

    /**
     * Центральный метод обработки необработанных исключений из любого потока JVM.
     * <p>
     * Выполняет последовательность действий для максимальной информативности инцидента:
     * <ol>
     * <li>Захват контекста трассировки (TraceID).</li>
     * <li>Обогащение текущего спана (Span) деталями ошибки.</li>
     * <li>Логирование ошибки в структурированном виде.</li>
     * <li>Для критических ошибок (Error) — снятие дампа потоков и отправка метрик.</li>
     * <li>Для {@link OutOfMemoryError} — инициация аварийного завершения.</li>
     * </ol>
     * Метод защищен от рекурсивных ошибок внутри себя (блок catch Throwable).
     *
     * @param thread поток, в котором возникла ошибка.
     * @param e возникшее исключение.
     */
    private void handleFatalError(Thread thread, Throwable e) {

        try (ContextSnapshot.Scope contextSnapshot =
            ContextSnapshotFactory.builder()
                .build()
                .captureAll()
                .setThreadLocals()) {

            enrichSpanWithErrorDetails(e);
            logFatalError(thread, e);

            if (e instanceof Error) {
                logThreadDumpForCriticalError();
                incrementErrorMetrics(e, applicationName);
            }

            if (e instanceof OutOfMemoryError) {
                waitForLogFlush();
                performShutdown();
            }

        } catch (Throwable loggingFailure) {
            handleLoggingFailure(thread, e, loggingFailure);
        }
    }

    /**
     * Обогащает текущий Span трассировки информацией об ошибке.
     * <p>
     * Позволяет системе APM (например, Jaeger/Tempo) визуализировать трейс как ошибочный
     * и показать сообщение об ошибке прямо в интерфейсе трассировки.
     *
     * @param e исключение, данные которого нужно добавить в спан.
     */
    private void enrichSpanWithErrorDetails(Throwable e) {
        if (tracer != null) {
            Span currentSpan = tracer.currentSpan();

            if (currentSpan != null) {
                currentSpan.tag(TracingConstants.TAG_ERROR, "true");
                currentSpan.tag(TracingConstants.TAG_ERROR_TYPE, MetricKeys.VALUE_UNCAUGHT_EXCEPTION);
                currentSpan.tag(TracingConstants.TAG_ERROR_MESSAGE, e.getMessage());
                currentSpan.error(e);
            }
        }
    }

    /**
     * Выполняет структурированное логирование фатальной ошибки.
     *
     * @param thread поток, в котором произошел сбой.
     * @param e исключение для логирования.
     */
    private void logFatalError(Thread thread, Throwable e) {
        log.error("Uncaught fatal JVM error detected",
            keyValue(LogKeys.THREAD_NAME, thread.getName()),
            keyValue(LogKeys.ERROR_TYPE, e.getClass().getSimpleName()),
            keyValue(LogKeys.MESSAGE, e.getMessage()),
            e
        );
    }

    /**
     * Формирует и логирует полный дамп всех потоков приложения.
     * <p>
     * Критически важно для посмертной диагностики состояний гонки (Race Conditions)
     * или взаимных блокировок (Deadlocks), приведших к критической ошибке.
     * Операция ресурсоемкая, выполняется только при {@link Error}.
     */
    private void logThreadDumpForCriticalError() {
        try {
            String threadDump = createThreadDump();
            log.error("Thread Dump for critical error",
                keyValue(LogKeys.THREAD_DUMP, threadDump)
            );
        } catch (Throwable t) {
            log.error("Failed to create thread dump during fatal error", t);
        }
    }

    /**
     * Инкрементирует счетчик фатальных ошибок в системе метрик.
     * <p>
     * Позволяет настроить алертинг в Grafana/Prometheus на факт возникновения
     * необработанных исключений (application.exceptions.total).
     *
     * @param e исключение.
     * @param applicationName имя приложения.
     */
    private void incrementErrorMetrics(Throwable e, String applicationName) {
        try {
            Metrics.counter(MetricKeys.METRIC_EXCEPTIONS_TOTAL,
                MetricKeys.TAG_APP_NAME, applicationName,
                MetricKeys.TAG_EXCEPTION_TYPE, e.getClass().getSimpleName(),
                MetricKeys.TAG_STATUS_CODE, MetricKeys.VALUE_NA,
                MetricKeys.TAG_OUTCOME, MetricKeys.VALUE_FATAL
            ).increment();
        } catch (Throwable t) {}
    }

    /**
     * Блокирует текущий поток на заданное время, чтобы дать шанс асинхронным логгерам отправить данные.
     * <p>
     * Logback AsyncAppender работает в отдельном потоке. Если убить JVM мгновенно,
     * последние логи могут остаться в буфере памяти и не попасть в файл/консоль.
     */
    private void waitForLogFlush() {
        try {
            Thread.sleep(oomFlushTimeoutMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Выполняет завершение работы JVM согласно выбранной стратегии.
     * <p>
     * <ul>
     * <li><b>exit</b>: Вызывает System.exit(1).
     * Позволяет выполниться Shutdown Hooks (закрытие пулов БД и т.д.).</li>
     * <li><b>halt</b>: Вызывает Runtime.halt(1). Мгновенное убийство процесса ОС.
     * Используется, когда надежда на корректное завершение нет (тяжелый OOM).</li>
     * <li><b>none</b>: Только логирование.
     * Опасно, так как приложение может остаться в непредсказуемом состоянии.</li>
     * </ul>
     */
    private void performShutdown() {
        switch (shutdownMode.toLowerCase()) {
            case EXIT_SHUTDOWN_MODE -> System.exit(1);
            case HALT_SHUTDOWN_MODE -> Runtime.getRuntime().halt(1);
            case NONE_SHUTDOWN_MODE -> log.error("OOM detected but shutdown disabled");
            default -> Runtime.getRuntime().halt(1);
        }
    }

    /**
     * Аварийный вывод ошибки в стандартный поток ошибок (System.err).
     * <p>
     * Используется как самый последний резерв, если система логирования (Slf4j/Logback)
     * сама вышла из строя или выбросила исключение при попытке записи.
     *
     * @param thread поток с исходной ошибкой.
     * @param originalError исходная ошибка приложения.
     * @param loggingFailure ошибка, возникшая внутри логгера.
     */
    private void handleLoggingFailure(
        Thread thread,
        Throwable originalError,
        Throwable loggingFailure
    ) {
        System.err.println("FATAL ERROR: Could not write to log in thread " + thread.getName());
        originalError.printStackTrace(System.err);

        System.err.println("Logging system failure details:");
        loggingFailure.printStackTrace(System.err);
    }

    /**
     * Генерирует строковое представление дампа потоков.
     *
     * @return строка с дампом потоков, включая мониторы и блокировки.
     */
    private String createThreadDump() {

        StringBuilder threadsDump = new StringBuilder(threadDumpInitialCapacity);
        ThreadInfo[] threadInfos =
            ManagementFactory
                .getThreadMXBean()
                .dumpAllThreads(true, true);

        for (ThreadInfo info : threadInfos) {
            threadsDump.append(info.toString());
        }
        return threadsDump.toString();
    }
}
