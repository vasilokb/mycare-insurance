package ru.astondevs.mycare.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;


@ResponseStatus(HttpStatus.NOT_FOUND)
public class AgreementNotFoundException extends RuntimeException implements LoggableAsWarning {

    public AgreementNotFoundException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
