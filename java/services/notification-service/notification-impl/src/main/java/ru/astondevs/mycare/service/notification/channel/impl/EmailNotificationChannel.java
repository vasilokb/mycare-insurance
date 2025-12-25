package ru.astondevs.mycare.service.notification.channel.impl;

import com.mailersend.sdk.MailerSend;
import com.mailersend.sdk.MailerSendResponse;
import com.mailersend.sdk.emails.Email;
import com.mailersend.sdk.exceptions.MailerSendException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.config.mail.MailersendProperties;
import ru.astondevs.mycare.dto.notification.NotificationPayload;
import ru.astondevs.mycare.exception.notification.channel.FatalChannelException;
import ru.astondevs.mycare.exception.notification.channel.TemporaryChannelException;
import ru.astondevs.mycare.model.enums.ChannelType;
import ru.astondevs.mycare.service.notification.channel.NotificationChannel;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Реализация {@link NotificationChannel} для канала {@link ChannelType#EMAIL}.
 * <p>
 * Инкапсулирует логику взаимодействия с внешним
 * Email Service Provider (ESP), в данном случае - {@link MailerSend}.
 * <p>
 * <b>Архитектурное решение:</b>
 * Этот класс не использует "серверные" шаблоны MailerSend.
 * Он отправляет "сырой" HTML, который был подготовлен
 * (отрендерен) {@link ru.astondevs.mycare.service.notification.rule.TemplateRenderingService}.
 * Это позволяет хранить все шаблоны в нашей системе.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmailNotificationChannel implements NotificationChannel {

    /**
     * SDK-клиент, инкапсулирующий HTTP-вызовы к MailerSend API.
     * <p>Этот бин конфигурируется в {@link ru.astondevs.mycare.config.ApplicationConfig}.</p>
     */
    private final MailerSend mailerSendClient;

    /**
     * "Тайп-сейф" конфигурационные свойства (api-token, from-email, etc.).
     */
    private final MailersendProperties mailersendProperties;

    /**
     * {@inheritDoc}
     * <p>
     * Возвращает константу {@link ChannelType#EMAIL},
     * регистрируя эту "Стратегию" для email-канала.
     */
    @Override
    public ChannelType getChannelType() {
        return ChannelType.EMAIL;
    }

    /**
     * {@inheritDoc}
     * <p>
     * Оркестрирует 3 шага:
     * <ol>
     * <li>Построение DTO-запроса для MailerSend ({@link #buildMailerSendRequest}).</li>
     * <li>Выполнение HTTP-вызова ({@link #executeSend}).</li>
     * <li>Трансляция исключений SDK ({@link #handleSdkException}).</li>
     * </ol>
     */
    @Override
    public void send(NotificationPayload payload)
        throws TemporaryChannelException, FatalChannelException {

        try {
            Email emailRequest = buildMailerSendRequest(payload);
            executeSend(emailRequest, payload);
        } catch (MailerSendException e) {
            handleSdkException(e, payload);
        }
    }

    /**
     * Вспомогательный метод для создания DTO-запроса
     * для MailerSend SDK.
     *
     * @param payload Наши внутренние данные для отправки.
     * @return {@link Email} DTO из MailerSend SDK.
     */
    private Email buildMailerSendRequest(NotificationPayload payload) {
        Email email = new Email();

        email.setFrom(
            mailersendProperties.getFromName(),
            mailersendProperties.getFromEmail()
        );

        email.addRecipient(
            payload.attempt().getRecipientAddress(),
            payload.attempt().getRecipientAddress()
        );

        email.setSubject(payload.renderedSubject());
        email.setHtml(payload.renderedBody());

        return email;
    }

    /**
     * Выполняет фактический вызов SDK и обрабатывает 2xx ответ.
     *
     * @param emailRequest DTO, готовое для SDK.
     * @param payload      Наши внутренние данные (для логирования).
     * @throws MailerSendException если SDK бросает исключение
     * (сетевая ошибка или 4xx/5xx).
     */
    private void executeSend(Email emailRequest, NotificationPayload payload)
        throws MailerSendException {

        MailerSendResponse response = mailerSendClient.emails().send(emailRequest);

        log.info("Email успешно принят MailerSend (2xx)",
            keyValue("taskId", payload.attempt().getTaskId()),
            keyValue("attemptId", payload.attempt().getId()),
            keyValue("externalMessageId", response.messageId)
        );
    }

    /**
     * "Транслирует" (translates) исключения MailerSend SDK
     * в нашу доменную иерархию исключений
     * ({@link TemporaryChannelException} или {@link FatalChannelException}).
     * <p>
     * <b>Важно:</b> Анализирует {@code e.code} (HTTP-статус)
     * для принятия решения о ретрае.
     *
     * @param e       Перехваченное {@link MailerSendException}.
     * @param payload Наши внутренние данные (для логирования).
     * @throws TemporaryChannelException (5xx или сетевой сбой, нужен ретрай).
     * @throws FatalChannelException     (4xx, ретрай бессмыслен).
     */
    private void handleSdkException(MailerSendException e, NotificationPayload payload)
        throws TemporaryChannelException, FatalChannelException {

        if (e.code == 0) {
            throw new TemporaryChannelException("Сбой сети или SDK", e);
        }

        HttpStatus status;

        try {
            status = HttpStatus.valueOf(e.code);
        } catch (IllegalArgumentException ex) {
            throw new TemporaryChannelException("Неизвестный HTTP-статус: " + e.code, e);
        }

        if (status.is5xxServerError()) {
            throw new TemporaryChannelException(
                "Mailersend API вернул 5xx (Код: " + status.value(), e);
        }

        if (status.is4xxClientError()) {
            throw new FatalChannelException(
                "Mailersend API вернул 4xx (Код: " + status.value(), e);
        }

        throw new TemporaryChannelException(
            "Неожиданный HTTP-статус: " + status.value(), e);
    }
}
