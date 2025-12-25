package ru.astondevs.mycare.logging.logger;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.logging.constant.LogKeys;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Аспект для обеспечения сквозного логирования в реактивных приложениях (Spring WebFlux).
 * <p>
 * Реализует неблокирующий подход. Вместо прямого перехвата выполнения, данный аспект
 * "встраивается" в цепочку операторов {@link reactor.core.publisher.Mono}
 * или {@link reactor.core.publisher.Flux}.
 * <p>
 * Логирование происходит асинхронно по сигналам {@code doOnSuccess/doOnComplete} или {@code doOnError}.
 * Время выполнения замеряется от момента подписки до момента прихода терминального сигнала.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Aspect
@Slf4j
public class ReactiveAspectLogger {

    /**
     * Точка среза для реактивных контроллеров.
     */
    @Pointcut("within(ru.astondevs.*.controller..*)")
    public void controllerPointcut() {}

    /**
     * Интегрирует логику логирования в реактивную цепочку возвращаемого значения контроллера.
     * <p>
     * Метод определяет тип возвращаемого значения (Mono, Flux или обычный объект)
     * и регистрирует соответствующие callback-функции для логирования, не блокируя поток выполнения.
     *
     * @param joinPoint контекст точки соединения.
     * @return модифицированный объект (обычно декоратор над Publisher), содержащий логику логирования.
     * @throws Throwable если исключение произошло синхронно (до создания Publisher).
     */
    @Around("controllerPointcut()")
    public Object logControllerExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        Object result;
        try {
            result = joinPoint.proceed();
        } catch (Throwable e) {
            logExecutionFailure(className, methodName, startTime, e);
            throw e;
        }

        if (result instanceof Mono<?> mono) {
            return mono
                .doOnSuccess(o -> logSuccessfulExecution(
                    className, methodName, startTime)
                )
                .doOnError(e -> logExecutionFailure(
                    className, methodName, startTime, e)
                );
        } else if (result instanceof Flux<?> flux) {
            return flux
                .doOnComplete(() -> logSuccessfulExecution(
                    className, methodName, startTime)
                )
                .doOnError(e -> logExecutionFailure(
                    className, methodName, startTime, e)
                );
        } else {
            logSuccessfulExecution(className, methodName, startTime);
            return result;
        }
    }

    /**
     * Формирует и записывает лог успешного выполнения.
     *
     * @param className полное имя класса контроллера.
     * @param methodName имя вызванного метода.
     * @param startTime метка времени начала выполнения (epoch millis).
     */
    private void logSuccessfulExecution(
        String className,
        String methodName,
        long startTime
    ) {
        long duration = System.currentTimeMillis() - startTime;
        log.info("Controller method executed successfully",
            keyValue(LogKeys.CLASS_NAME, className),
            keyValue(LogKeys.METHOD_NAME, methodName),
            keyValue(LogKeys.EXECUTION_TIME_MS, duration)
        );
    }

    /**
     * Анализирует исключение и записывает структурированный лог ошибки.
     * <p>
     * Различает {@link LoggableAsError}, {@link LoggableAsWarning} и прочие исключения
     * для выбора правильного уровня логирования (WARN или ERROR).
     *
     * @param className полное имя класса контроллера.
     * @param methodName имя вызванного метода.
     * @param startTime метка времени начала выполнения.
     * @param e перехваченное исключение.
     */
    private void logExecutionFailure(
        String className,
        String methodName,
        long startTime,
        Throwable e
    ) {
        long duration = System.currentTimeMillis() - startTime;

        if (e instanceof LoggableAsError) {
            log.error("Business error occurred in controller",
                keyValue(LogKeys.CLASS_NAME, className),
                keyValue(LogKeys.METHOD_NAME, methodName),
                keyValue(LogKeys.EXECUTION_TIME_MS, duration),
                keyValue(LogKeys.ERROR_TYPE, e.getClass().getSimpleName()),
                keyValue(LogKeys.MESSAGE, e.getMessage()),
                e
            );
        } else if (e instanceof LoggableAsWarning) {
            log.warn("Business warning occurred in controller",
                keyValue(LogKeys.CLASS_NAME, className),
                keyValue(LogKeys.METHOD_NAME, methodName),
                keyValue(LogKeys.EXECUTION_TIME_MS, duration),
                keyValue(LogKeys.ERROR_TYPE, e.getClass().getSimpleName()),
                keyValue(LogKeys.MESSAGE, e.getMessage())
            );
        } else {
            log.error("Unexpected error occurred in controller",
                keyValue(LogKeys.CLASS_NAME, className),
                keyValue(LogKeys.METHOD_NAME, methodName),
                keyValue(LogKeys.EXECUTION_TIME_MS, duration),
                keyValue(LogKeys.ERROR_TYPE, e.getClass().getSimpleName()),
                keyValue(LogKeys.MESSAGE, e.getMessage()),
                e
            );
        }
    }
}
