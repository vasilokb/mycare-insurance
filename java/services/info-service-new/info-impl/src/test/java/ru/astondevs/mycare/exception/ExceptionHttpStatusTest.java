package ru.astondevs.mycare.exception;


import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Constructor;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning;

/**
 * @author Ivan Sakharov
 * @since 10/14/2025
 */

public class ExceptionHttpStatusTest {

    @Test
    @DisplayName("Все NotFoundException возвращают HttpStatus.NOT_FOUND")
    void allNotFoundExceptionsReturnNotFoundStatus() throws Exception {
        List<Class<? extends LoggableAsWarning>> exceptions = List.of(
            ContactNotFoundException.class,
            DocumentNotFoundException.class,
            FaqNotFoundException.class,
            FeedbackNotFoundException.class,
            ModeratorNotFoundException.class,
            NewsNotFoundException.class,
            OfficeNotFoundException.class,
            PhotoNotFoundException.class,
            VacancyNotFoundException.class
        );

        for (Class<? extends LoggableAsWarning> clazz : exceptions) {
            LoggableAsWarning ex = newInstance(clazz, "test message");

            assertThat(ex.getStatus())
                .as(clazz.getSimpleName() + " должен возвращать NOT_FOUND")
                .isEqualTo(HttpStatus.NOT_FOUND);

            assertThat(((RuntimeException) ex).getMessage()).isEqualTo("test message");
        }
    }

    @Test
    @DisplayName("Все InternalServerErrorException возвращают HttpStatus.INTERNAL_SERVER_ERROR")
    void allInternalServerErrorExceptionsReturnInternalServerErrorStatus() throws Exception {
        List<Class<? extends LoggableAsWarning>> exceptions = List.of(
            ApplicationException.class,
            SerializationException.class
        );

        for (Class<? extends LoggableAsWarning> clazz : exceptions) {
            LoggableAsWarning ex = newInstance(clazz, "test message");
            assertThat(ex.getStatus())
                .as(clazz.getSimpleName() + " должен возвращать INTERNAL_SERVER_ERROR")
                .isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);

            assertThat(((RuntimeException) ex).getMessage()).isEqualTo("test message");
        }
    }


    private static LoggableAsWarning newInstance(Class<? extends LoggableAsWarning> cls,
        String message) throws Exception {
        Constructor<? extends LoggableAsWarning> ctor = cls.getDeclaredConstructor(String.class);
        ctor.setAccessible(true);
        return ctor.newInstance(message);
    }
}
