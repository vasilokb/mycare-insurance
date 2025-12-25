package ru.astondevs.mycare.starterexceptionhandler.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;

/**
 * Глобальный обработчик исключений для Spring MVC (Servlet-stack).
 * <p>
 * Является центральной точкой входа (AOP advice) для перехвата всех необработанных
 * исключений, возникающих в контроллерах.
 * <p>
 * <b>Важное архитектурное решение:</b>
 * Обработчик перехватывает {@link Exception}, но намеренно игнорирует {@link Throwable}
 * и {@link Error} (например, {@code OutOfMemoryError}). Это гарантирует, что критические
 * сбои JVM не будут замаскированы попыткой логирования или сериализации JSON,
 * а приведут к естественному завершению процесса, что корректно обрабатывается
 * оркестраторами контейнеров (например, Kubernetes).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalServletExceptionHandler {

    /**
     * Делегат, инкапсулирующий всю бизнес-логику обработки:
     * определение статуса, логирование, трейсинг и формирование тела ответа.
     */
    private final ExceptionHandlerDelegate delegate;

    /**
     * Обрабатывает любое исключение типа {@link Exception} и его наследников.
     * <p>
     * Метод выполняет полный цикл обработки ошибки, включая побочные эффекты
     * (метрики, логи) и формирование ответа для клиента.
     *
     * @param e перехваченное исключение.
     * @return {@link ResponseEntity}, содержащий стандартизированное тело ошибки {@link ErrorResponse}
     * и соответствующий HTTP-статус.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {

        HttpStatus status = delegate.determineHttpStatus(e);

        delegate.processLogAndTrace(e, status);

        ErrorResponse responseBody = delegate.createErrorResponse(e, status);

        return ResponseEntity
            .status(status)
            .body(responseBody);
    }
}
