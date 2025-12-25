package ru.astondevs.mycare.starterexceptionhandler.handler;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * После рефакторинга исключений во всех микросервисах этот класс нужно полностью удалить.
 */
@Getter
@Setter
@NoArgsConstructor
public class ErrorResponse {
    private String message;
    private int status;

    public ErrorResponse(String message, int status) {
        this.message = message;
        this.status = status;
    }
}
