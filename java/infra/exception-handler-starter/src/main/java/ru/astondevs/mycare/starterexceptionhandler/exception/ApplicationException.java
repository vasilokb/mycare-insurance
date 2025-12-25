package ru.astondevs.mycare.starterexceptionhandler.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.CommonHttpStatusResolver;

/**
 * После рефакторинга исключений во всех микросервисах этот класс нужно полностью удалить.
 */
@Builder
@Getter
@Setter
@AllArgsConstructor
public class ApplicationException extends RuntimeException implements LoggableAsWarning {
    private HttpStatus status;
    private String errorMessage;

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
