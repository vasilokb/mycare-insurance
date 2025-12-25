package ru.astondevs.mycare.starterexceptionhandler.service.impl;

import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.HasHttpStatus;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/**
 * Базовый сервис для определения HTTP-статуса, реализующий безопасный итеративный алгоритм.
 * <p>
 * Отвечает за анализ цепочки исключений в поисках информации о статусе ответа.
 * Алгоритм защищен от переполнения стека и бесконечных циклов.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public class CommonHttpStatusResolver implements HttpStatusResolver {

    /**
     * Максимальная глубина поиска причины в цепочке исключений.
     * <p>
     * Ограничение необходимо для предотвращения деградации производительности
     * при обработке аномально глубоких стеков исключений.
     */
    private static final int MAX_DEPTH = 10;

    /**
     * Определяет HTTP-статус для переданного исключения.
     * <p>
     * Метод использует итеративный подход для обхода цепочки причин ({@code getCause()}).
     * Для предотвращения зацикливания используется {@link IdentityHashMap}.
     *
     * @param e перехваченное исключение, для которого требуется определить статус.
     * @return {@link HttpStatus}, найденный в цепочке, или {@link HttpStatus#INTERNAL_SERVER_ERROR},
     * если статус не удалось определить.
     */
    @Override
    public HttpStatus determineHttpStatus(Throwable e) {
        if (e == null) {
            return HttpStatus.INTERNAL_SERVER_ERROR;
        }

        Set<Throwable> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        Throwable current = e;
        int depth = 0;

        while (current != null && depth < MAX_DEPTH) {
            if (!visited.add(current)) {
                break;
            }

            HttpStatus status = findStatusInThrowable(current);
            if (status != null) {
                return status;
            }

            current = current.getCause();
            depth++;
        }

        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    /**
     * Анализирует конкретный экземпляр исключения на наличие метаданных о статусе.
     * <p>
     * Проверка выполняется в следующем порядке:
     * <ol>
     * <li>Реализация интерфейса {@link HasHttpStatus}.</li>
     * <li>Наличие аннотации {@link ResponseStatus} (в том числе мета-аннотации).</li>
     * </ol>
     *
     * @param t исключение для локальной проверки.
     * @return {@link HttpStatus}, если он явно задан для этого класса исключения, иначе {@code null}.
     */
    private HttpStatus findStatusInThrowable(Throwable t) {

        if (t instanceof HasHttpStatus hasHttpStatus) {
            return hasHttpStatus.getStatus();
        }

        ResponseStatus responseStatus = AnnotatedElementUtils.findMergedAnnotation(
            t.getClass(), ResponseStatus.class
        );

        if (responseStatus != null) {
            return responseStatus.code();
        }

        return null;
    }
}
