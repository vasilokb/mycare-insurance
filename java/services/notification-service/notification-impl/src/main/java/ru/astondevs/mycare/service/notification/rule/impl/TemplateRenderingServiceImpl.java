package ru.astondevs.mycare.service.notification.rule.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.IContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import ru.astondevs.mycare.dto.notification.RenderedTemplate;
import ru.astondevs.mycare.exception.notification.channel.FatalChannelException;
import ru.astondevs.mycare.exception.notification.rule.RuleProcessingException;
import ru.astondevs.mycare.model.entity.NotificationTask;
import ru.astondevs.mycare.model.entity.NotificationTemplate;
import ru.astondevs.mycare.repository.NotificationTemplateRepository;
import ru.astondevs.mycare.service.notification.context.NotificationTemplateContextFactory;
import ru.astondevs.mycare.service.notification.rule.TemplateRenderingService;

/**
 * Реализация {@link TemplateRenderingService}.
 * <p>
 * Оркестрирует процесс "рендеринга" (преобразования
 * "сырого" шаблона и JSON-данных в готовый контент).
 * <p>
 * <b>Логика работы:</b>
 * <ol>
 * <li>Получает (кэшированный) шаблон из
 * {@link NotificationTemplateRepository}.</li>
 * <li>Получает {@link IContext} (данные) от
 * {@link NotificationTemplateContextFactory}.</li>
 * <li>Рендерит Тему и Тело с помощью
 * {@link SpringTemplateEngine}.</li>
 * </ol>
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TemplateRenderingServiceImpl implements TemplateRenderingService {

    /**
     * Репозиторий для доступа к {@link NotificationTemplate}.
     * (Вызовы кэшируются на уровне репозитория).
     */
    private final NotificationTemplateRepository templateRepository;

    /**
     * Фабрика для создания "контекста" (данных) для Thymeleaf
     * из JSON-payload задачи.
     */
    private final NotificationTemplateContextFactory contextFactory;

    /**
     * Инжектированный бин Thymeleaf, выполняющий
     * фактический рендеринг.
     */
    private final SpringTemplateEngine templateEngine;

    /**
     * {@inheritDoc}
     *
     * @throws RuleProcessingException если шаблон не найден в БД
     * или если JSON в 'eventPayload' задачи поврежден.
     */
    @Override
    public RenderedTemplate render(String templateKey, NotificationTask task) {

        NotificationTemplate template = getTemplate(templateKey);

        IContext context;
        try {
            context = contextFactory.createContext(task);
        } catch (JsonProcessingException e) {
            throw new RuleProcessingException(
                "Фатальная ошибка: Не удалось распарсить eventPayload (task: " +
                task.getId() + ") при рендеринге", e);
        }

        String renderedSubject = templateEngine.process(
            template.getSubjectTemplate(),
            context
        );

        String renderedBody = templateEngine.process(
            template.getBodyTemplate(),
            context
        );

        return new RenderedTemplate(renderedSubject, renderedBody);
    }

    /**
     * Вспомогательный метод для получения шаблона из БД.
     * <p>
     * Вызов {@code findByTemplateKeyAndIsActiveTrue} кэшируется
     * на уровне {@link NotificationTemplateRepository}.
     *
     * @param templateKey Ключ шаблона.
     * @return Найденный {@link NotificationTemplate}.
     * @throws RuleProcessingException если шаблон не найден
     * (это фатальная ошибка конфигурации).
     */
    private NotificationTemplate getTemplate(String templateKey) {

        return templateRepository.findByTemplateKeyAndIsActiveTrue(templateKey)
            .orElseThrow(() -> new FatalChannelException(
                "Ошибка конфигурации: Не найден активный шаблон с ключом: " + templateKey)
            );
    }
}
