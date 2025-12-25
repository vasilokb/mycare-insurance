package ru.astondevs.mycare.config.template;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.StringTemplateResolver;

/**
 * Конфигурация шаблонизатора Thymeleaf для "не-web" задач.
 * <p>
 * Основная задача - предоставить бин {@link SpringTemplateEngine},
 * настроенный на рендеринг шаблонов из обычных Java-строк,
 * которые мы будем получать из {@code NotificationTemplate} в БД.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Configuration
public class TemplateConfig {

    /**
     * Создает основной бин TemplateEngine.
     *
     * @return Сконфигурированный {@link SpringTemplateEngine}.
     */
    @Bean
    public SpringTemplateEngine stringTemplateEngine() {
        SpringTemplateEngine templateEngine = new SpringTemplateEngine();
        templateEngine.addTemplateResolver(stringTemplateResolver());
        return templateEngine;
    }

    /**
     * Создает "резолвер", который указывает Thymeleaf,
     * что в качестве шаблона нужно воспринимать саму входящую строку.
     *
     * @return {@link StringTemplateResolver}.
     */
    private StringTemplateResolver stringTemplateResolver() {
        StringTemplateResolver resolver = new StringTemplateResolver();
        resolver.setTemplateMode(TemplateMode.HTML);

        resolver.setCacheable(false);
        return resolver;
    }
}
