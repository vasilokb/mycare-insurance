package ru.astondevs.mycare.starterexceptionhandler.handler;

import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.codec.HttpMessageWriter;
import org.springframework.lang.NonNull;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.reactive.function.server.ServerResponse.Context;
import org.springframework.web.reactive.result.view.ViewResolver;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.starterexceptionhandler.model.ErrorResponse;
import java.util.Collections;
import java.util.List;

/**
 * Глобальный обработчик исключений для реактивного стека Spring WebFlux.
 * <p>
 * Реализует интерфейс {@link ErrorWebExceptionHandler} для перехвата ошибок на низком уровне
 * фильтров Netty/Reactor Netty. В отличие от императивного подхода (ControllerAdvice), здесь используется
 * функциональный API {@link ServerResponse}, что дает следующие архитектурные преимущества:
 * <ol>
 * <li><b>Backpressure:</b> Использование неблокирующих механизмов записи в сокет.</li>
 * <li><b>Performance:</b> Избежание лишних аллокаций памяти за счет потоковой записи.</li>
 * <li><b>Consistency:</b> Переиспользование глобально настроенных кодеков приложения.</li>
 * </ol>
 * <p>
 * <b>Порядок выполнения (Order):</b>
 * Класс помечен аннотацией {@link Order} со значением {@code -2}. Это критически важно для того,
 * чтобы данный обработчик сработал <b>раньше</b> стандартного {@code DefaultErrorWebExceptionHandler}
 * (который имеет порядок {@code -1}) и полностью перехватил управление обработкой ошибок.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@Order(-2)
public class GlobalReactiveExceptionHandler implements ErrorWebExceptionHandler {

    /**
     * Делегат, содержащий инкапсулированную бизнес-логику обработки исключений
     * (определение статуса, структурное логирование, метрики).
     */
    private final ExceptionHandlerDelegate delegate;

    /**
     * Список писателей сообщений (Message Writers), используемых для сериализации ответа.
     * <p>
     * <b>Архитектурный нюанс:</b>
     * Поле инициализируется пустым списком, чтобы избежать NPE, но фактически заполняется
     * через сеттер из конфигурации {@code ReactiveExceptionHandlerAutoConfiguration}.
     * Это позволяет внедрить те же самые кодеки (Jackson, Protobuf и др.), которые
     * использует основное приложение, не создавая отдельный ObjectMapper.
     * <p>
     * Используется {@code List<HttpMessageWriter<?>>}, так как механизм Content Negotiation
     * должен иметь доступ ко всем возможным конвертерам для выбора подходящего (на основе заголовка Accept).
     */
    @Setter
    private List<HttpMessageWriter<?>> messageWriters = Collections.emptyList();

    /**
     * Конструктор для внедрения зависимостей.
     *
     * @param delegate делегат бизнес-логики.
     */
    public GlobalReactiveExceptionHandler(ExceptionHandlerDelegate delegate) {
        this.delegate = delegate;
    }

    /**
     * Обрабатывает перехваченное исключение в реактивном потоке.
     * <p>
     * Метод выполняет полный цикл обработки: от фиксации метрик до записи ответа в сеть.
     *
     * @param exchange текущий контекст обмена данными (запрос-ответ).
     * @param e       перехваченное исключение.
     * @return {@link Mono}, сигнализирующий о завершении обработки запроса (или ошибке записи).
     */
    @NonNull
    @Override
    public Mono<Void> handle(
        @NonNull ServerWebExchange exchange,
        @NonNull Throwable e
    ) {
        HttpStatus status = delegate.determineHttpStatus(e);

        delegate.processLogAndTrace(e, status);

        ErrorResponse errorResponse = delegate.createErrorResponse(e, status);

        return ServerResponse.status(status)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(errorResponse)
            .flatMap(response -> write(exchange, response));
    }

    /**
     * Выполняет физическую запись объекта {@link ServerResponse} в сетевой обмен.
     * <p>
     * Для записи используется специальный контекст {@link ResponseContext}, который
     * предоставляет доступ к настроенным кодекам приложения.
     *
     * @param exchange текущий обмен.
     * @param response сформированный абстрактный ответ.
     * @return Mono<Void> завершения записи.
     */
    private Mono<Void> write(ServerWebExchange exchange, ServerResponse response) {

        return response.writeTo(exchange, new ResponseContext());
    }

    /**
     * Внутренняя реализация контекста для {@link ServerResponse}.
     * <p>
     * Этот класс служит "мостом" между абстрактным желанием записать ответ и
     * конкретными механизмами сериализации (Jackson, Gson и т.д.), доступными в приложении.
     */
    private class ResponseContext implements Context {

        /**
         * Предоставляет список доступных стратегий записи сообщений.
         * <p>
         * Spring WebFlux переберет этот список и выберет подходящий Writer
         * в зависимости от MediaType (application/json) и типа объекта (ErrorResponse).
         */
        @NonNull
        @Override
        public List<HttpMessageWriter<?>> messageWriters() {

            return GlobalReactiveExceptionHandler.this.messageWriters;
        }

        /**
         * Предоставляет список резолверов представлений (ViewResolvers).
         * <p>
         * Возвращает пустой список, так как данный обработчик предназначен исключительно
         * для REST API и возвращает JSON, а не HTML-страницы (Thymeleaf/JSP).
         * Это небольшая оптимизация, исключающая попытки поиска шаблонов.
         */
        @NonNull
        @Override
        public List<ViewResolver> viewResolvers() {
            return Collections.emptyList();
        }
    }
}
