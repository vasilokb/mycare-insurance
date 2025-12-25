package ru.astondevs.mycare.logging.logger;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import ru.astondevs.mycare.logging.constant.LogKeys;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsError;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * Аспект для обеспечения сквозного логирования в приложениях на базе Servlet API (Spring MVC).
 * <p>
 * Реализует синхронный подход к перехвату вызовов. Обертывает выполнение методов контроллеров
 * в блок {@code try-catch}, замеряя время выполнения.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 * @see ReactiveAspectLogger
 */
@Aspect
@Slf4j
public class ServletAspectLogger {

    /**
     * Определяет срез (Pointcut) для всех публичных методов контроллеров.
     * Охватывает все классы в пакете {@code ru.astondevs.*.controller} и его подпакетах.
     */
    @Pointcut("within(ru.astondevs.*.controller..*)")
    public void controllerPointcut() {}

    /**
     * Обертывает выполнение метода контроллера для логирования результата и времени выполнения.
     * <p>
     * В случае успеха логирует событие на уровне INFO. В случае исключения классифицирует его
     * (Business Error vs System Error) и логирует на уровне ERROR/WARN, после чего пробрасывает дальше.
     *
     * @param joinPoint контекст точки соединения AOP.
     * @return результат выполнения исходного метода.
     * @throws Throwable любое исключение, возникшее в ходе выполнения бизнес-логики.
     */
    @Around("controllerPointcut()")
    public Object logControllerExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
        long executionStartTime = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();
            logSuccessfulExecution(className, methodName, executionStartTime);
            return result;
        } catch (Throwable e) {
            logExecutionFailure(className, methodName, executionStartTime, e);
            throw e;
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
