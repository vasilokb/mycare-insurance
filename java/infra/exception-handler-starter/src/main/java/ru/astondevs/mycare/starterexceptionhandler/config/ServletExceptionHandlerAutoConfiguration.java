package ru.astondevs.mycare.starterexceptionhandler.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import ru.astondevs.mycare.starterexceptionhandler.handler.ExceptionHandlerDelegate;
import ru.astondevs.mycare.starterexceptionhandler.handler.GlobalServletExceptionHandler;
import ru.astondevs.mycare.starterexceptionhandler.service.HttpStatusResolver;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.CommonHttpStatusResolver;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.ServletHttpStatusResolver;

/**
 * Специализированная автоконфигурация для классического стека Spring MVC (Servlet API).
 * <p>
 * Данный модуль активируется исключительно в сервлетных веб-приложениях (Tomcat, Jetty, Undertow)
 * и отвечает за интеграцию механизма обработки ошибок в жизненный цикл
 * {@link org.springframework.web.servlet.DispatcherServlet}.
 * <p>
 * <b>Архитектурные особенности:</b>
 * <ul>
 * <li><b>Расширение логики:</b> Декорирует базовый резолвер статусов, добавляя обработку
 * специфичных для MVC исключений (валидация, биндинг, security).</li>
 * <li><b>Приоритет:</b> Использует аннотацию {@link Primary}, чтобы переопределить
 * базовые бины в контексте сервлетного приложения.</li>
 * <li><b>Условная загрузка:</b> Строго подчиняется глобальному флагу {@code mycare.exception-handler.enabled}.</li>
 * </ul>
 *
 * @author Ivan Sergienko
 * @since 1.1.0
 */
@AutoConfiguration
@AutoConfigureAfter(BaseExceptionHandlerAutoConfiguration.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnProperty(
    prefix = "mycare.exception-handler",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class ServletExceptionHandlerAutoConfiguration {

    /**
     * Создает и регистрирует резолвер статусов, адаптированный под Spring MVC.
     * <p>
     * Реализует паттерн "Декоратор" (Decorator): принимает на вход базовый {@link CommonHttpStatusResolver}
     * и оборачивает его, добавляя логику маппинга сервлетных исключений
     * (например, {@code MethodArgumentNotValidException}).
     * <p>
     * Помечен как {@link Primary}, чтобы при внедрении в {@link ExceptionHandlerDelegate}
     * использовалась именно эта, расширенная версия стратегии.
     *
     * @param commonResolver базовый резолвер из {@link BaseExceptionHandlerAutoConfiguration}.
     * @return настроенный декоратор {@link ServletHttpStatusResolver}.
     */
    @Bean
    @Primary
    public HttpStatusResolver httpStatusResolver(CommonHttpStatusResolver commonResolver) {
        return new ServletHttpStatusResolver(commonResolver);
    }

    /**
     * Регистрирует глобальный перехватчик исключений (Controller Advice).
     * <p>
     * Этот бин связывает инфраструктуру Spring MVC с нашей бизнес-логикой обработки ошибок,
     * инкапсулированной в {@link ExceptionHandlerDelegate}.
     *
     * @param delegate делегат, выполняющий основную работу (логирование, метрики, ответ).
     * @return экземпляр {@link GlobalServletExceptionHandler}.
     */
    @Bean
    public GlobalServletExceptionHandler globalServletExceptionHandler(
        ExceptionHandlerDelegate delegate
    ) {
        return new GlobalServletExceptionHandler(delegate);
    }
}
