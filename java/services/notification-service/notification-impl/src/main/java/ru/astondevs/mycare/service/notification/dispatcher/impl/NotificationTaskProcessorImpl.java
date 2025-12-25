package ru.astondevs.mycare.service.notification.dispatcher.impl;

import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.astondevs.mycare.config.dispatcher.DispatcherProperties;
import ru.astondevs.mycare.dto.notification.NotificationPayload;
import ru.astondevs.mycare.dto.notification.RenderedTemplate;
import ru.astondevs.mycare.exception.notification.channel.FatalChannelException;
import ru.astondevs.mycare.exception.notification.channel.TemporaryChannelException;
import ru.astondevs.mycare.exception.notification.rule.RuleProcessingException;
import ru.astondevs.mycare.model.entity.ClientChannelPreference;
import ru.astondevs.mycare.model.entity.NotificationAttempt;
import ru.astondevs.mycare.model.entity.NotificationTask;
import ru.astondevs.mycare.model.enums.AttemptStatus;
import ru.astondevs.mycare.model.enums.ChannelType;
import ru.astondevs.mycare.model.enums.TaskStatus;
import ru.astondevs.mycare.repository.NotificationAttemptRepository;
import ru.astondevs.mycare.repository.NotificationTaskRepository;
import ru.astondevs.mycare.service.notification.channel.NotificationChannel;
import ru.astondevs.mycare.service.notification.dispatcher.NotificationTaskProcessor;
import ru.astondevs.mycare.service.notification.factory.NotificationChannelFactory;
import ru.astondevs.mycare.service.notification.rule.ChannelSelectionService;
import ru.astondevs.mycare.service.notification.rule.TemplateRenderingService;
import ru.astondevs.mycare.service.notification.rule.TemplateSelectionService;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Реализация {@link NotificationTaskProcessor}.
 * <p>
 * Инкапсулирует всю бизнес-логику по обработке одной задачи
 * в одной новой транзакции ({@code PROPAGATION_REQUIRES_NEW}).
 * <p>
 * Этот класс является главным "оркестратором" для Этапа 2
 * (отправка уведомлений).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationTaskProcessorImpl implements NotificationTaskProcessor {

    /**
     * Репозиторий для обновления статуса {@link NotificationTask}.
     */
    private final NotificationTaskRepository taskRepository;

    /**
     * Репозиторий для аудита (создания) {@link NotificationAttempt}.
     */
    private final NotificationAttemptRepository attemptRepository;

    /**
     * Сервис, определяющий куда отправлять (e.g., [EMAIL: "a@b.c"]).
     */
    private final ChannelSelectionService channelSelectionService;

    /**
     * Сервис, определяющий что отправлять (e.g., "application_approved_email").
     */
    private final TemplateSelectionService templateSelectionService;

    /**
     * Сервис, готовящий шаблон (e.g., Thymeleaf -> HTML).
     */
    private final TemplateRenderingService templateRenderingService;

    /**
     * Фабрика, предоставляющая "Стратегию" ({@link NotificationChannel})
     * для {@link ru.astondevs.mycare.model.enums.ChannelType}.
     */
    private final NotificationChannelFactory channelFactory;

    /**
     * Инжектированный бин {@link Clock} (UTC) для всех операций со временем.
     */
    private final Clock clock;

    /**
     * Типобезопасная конфигурация для Диспетчера
     * (e.g., {@code retry.maxAttempts}).
     */
    private final DispatcherProperties dispatcherProperties;

    /**
     * {@inheritDoc}
     * <p>
     * <b>Критически Важно:</b> {@code @Transactional(propagation = Propagation.REQUIRES_NEW)}.
     * <p>
     * Это гарантирует, что сбой при обработке одной задачи (e.g., taskId=1)
     * не откатит весь батч (захваченный {@code NotificationDispatcher}).
     * Успех или сбой каждой задачи полностью атомарен.
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void processTask(NotificationTask notificationTask) {

        log.info("Начинаем обработку задачи",
            keyValue("taskId", notificationTask.getId())
        );
        try {
            markAsProcessing(notificationTask);

            ProcessingResult processingResult = executeProcessingLogic(notificationTask);

            if (processingResult.needsRetry()) {
                scheduleRetry(
                    notificationTask,
                    "Один или несколько каналов запросили повтор (TemporaryChannelException)"
                );
            } else if (processingResult.successfulAttempts() > 0) {
                markAsCompleted(notificationTask);
            } else {
                markAsError(
                    notificationTask,
                    "Все каналы завершились с фатальной ошибкой",
                    null
                );
            }

        } catch (FatalChannelException | RuleProcessingException e) {
            markAsError(notificationTask, e.getMessage(), e);

        } catch (OptimisticLockingFailureException e) {
            log.warn("Optimistic Lock: Задача была обработана конкурентной транзакцией. Откат.",
                keyValue("taskId", notificationTask.getId())
            );
        } catch (Exception e) {
            log.error("Неожиданная системная ошибка при обработке задачи. Запуск ретрая.",
                keyValue("taskId", notificationTask.getId()),
                e
            );
            scheduleRetry(
                notificationTask,
                "Неожиданная системная ошибка: " + e.getMessage()
            );
        }
    }

    /**
     * Внутренний record для передачи сложного
     * результата из {@link #executeProcessingLogic}.
     *
     * @param needsRetry         {@code true}, если хотя бы один канал
     * выбросил {@link TemporaryChannelException}.
     * @param successfulAttempts Количество каналов,
     * завершившихся {@link AttemptStatus#SENT}.
     */
    private record ProcessingResult(
        boolean needsRetry,
        int successfulAttempts
    ) {}

    /**
     * Оркестрирует основной путь удачной обработки (Шаги 2-4).
     *
     * @param notificationTask Задача для обработки.
     * @return {@link ProcessingResult} с итогами обработки.
     * @throws FatalChannelException   (если шаблон/канал не найден)
     * @throws RuleProcessingException (если JSON поврежден)
     */
    private ProcessingResult executeProcessingLogic(NotificationTask notificationTask) {

        String templateKey = templateSelectionService.selectTemplateKey(notificationTask);

        List<ClientChannelPreference> channels =
            channelSelectionService.getActiveChannels(notificationTask.getClientId());

        if (channels.isEmpty()) {
            throw new FatalChannelException(
                "Ошибка конфигурации: Для клиента " + notificationTask.getClientId() +
                " не настроено ни одного канала."
            );
        }

        RenderedTemplate renderedTemplate =
            templateRenderingService.render(templateKey, notificationTask);

        Set<ChannelType> successfulChannelTypes = attemptRepository
            .findAllByTaskIdAndAttemptStatus(notificationTask.getId(), AttemptStatus.SENT)
            .stream()
            .map(NotificationAttempt::getChannelType)
            .collect(Collectors.toSet());

        if (!successfulChannelTypes.isEmpty()) {
            log.info("Задача выполняется в режиме ретрая. " +
                     "Пропускаем уже успешные каналы.",
                keyValue("taskId", notificationTask.getId()),
                keyValue("successfulChannels", successfulChannelTypes)
            );
        }

        boolean requestRetry = false;
        int successCount = 0;

        for (ClientChannelPreference channelPref : channels) {

            if (successfulChannelTypes.contains(channelPref.getChannelType())) {
                log.warn("Канал уже успешно отработал, пропускаем.",
                    keyValue("taskId", notificationTask.getId()),
                    keyValue("channelType", channelPref.getChannelType())
                );
                successCount++;
                continue;
            }

            try {
                if (sendToChannel(notificationTask, channelPref, templateKey, renderedTemplate)) {
                    successCount++;
                }
            } catch (TemporaryChannelException e) {
                requestRetry = true;
            }
        }

        return new ProcessingResult(requestRetry, successCount);
    }

    /**
     * Инкапсулирует логику отправки по одному каналу
     * (Шаги 5, 6, 7 - Аудит).
     *
     * @param notificationTask             Родительская задача (для taskId).
     * @param clientChannelPreference      Настройка канала (для recipientAddress).
     * @param templateKey      Ключ шаблона (для аудита).
     * @param renderedTemplate Отрендеренный контент (для отправки).
     * @return {@code true} если отправка УСПЕШНА (SENT).
     * @throws TemporaryChannelException если {@link NotificationChannel#send}
     * сообщает о временном сбое.
     */
    private boolean sendToChannel(
        NotificationTask notificationTask,
        ClientChannelPreference clientChannelPreference,
        String templateKey,
        RenderedTemplate renderedTemplate
    ) throws TemporaryChannelException {

        NotificationChannel notificationChannel = channelFactory
            .getChannel(clientChannelPreference.getChannelType())
            .orElseThrow(() -> new FatalChannelException(
                "Не найдена реализация (Bean) для канала: " + clientChannelPreference.getChannelType())
            );

        NotificationAttempt notificationAttempt =
            createAttempt(notificationTask, clientChannelPreference, templateKey);

        try {
            notificationChannel.send(new NotificationPayload(
                notificationAttempt,
                renderedTemplate.subject(),
                renderedTemplate.body())
            );

            markAttempt(notificationAttempt, AttemptStatus.SENT, null);
            return true;

        } catch (TemporaryChannelException e) {
            log.warn("Временная ошибка отправки по каналу",
                keyValue("channelType", notificationChannel.getChannelType()),
                keyValue("taskId", notificationTask.getId()),
                keyValue("attemptId", notificationAttempt.getId()),
                keyValue("error", e.getMessage())
            );

            markAttempt(notificationAttempt, AttemptStatus.ERROR, e.getMessage());
            throw e;

        } catch (FatalChannelException e) {
            log.error("Фатальная ошибка отправки по каналу",
                keyValue("channelType", notificationChannel.getChannelType()),
                keyValue("taskId", notificationTask.getId()),
                keyValue("attemptId", notificationAttempt.getId()),
                e
            );

            markAttempt(notificationAttempt, AttemptStatus.ERROR, e.getMessage());
            return false;
        }
    }

    /**
     * Шаг 1: Выставление статуса PROCESSING.
     * <p>
     * Выполняет {@code saveAndFlush()} для немедленной
     * фиксации статуса {@code PROCESSING} в БД.
     * Это защищает от гонки состояний (race condition)
     * и позволяет Диспетчеру находить зависшие (zombie) задачи.
     *
     * @param notificationTask Задача для обновления.
     */
    private void markAsProcessing(NotificationTask notificationTask) {
        notificationTask.setTaskStatus(TaskStatus.PROCESSING);
        notificationTask.setProcessingStartedAt(clock.instant());
        notificationTask.setLastError(null);
        taskRepository.saveAndFlush(notificationTask);
    }

    /**
     * Шаг 8 (Успех): Устанавливает статус COMPLETED.
     *
     * @param notificationTask Задача для обновления.
     */
    private void markAsCompleted(NotificationTask notificationTask) {
        notificationTask.setTaskStatus(TaskStatus.COMPLETED);
        notificationTask.setCompletedAt(clock.instant());
        notificationTask.setLastError(null);

        taskRepository.save(notificationTask);

        log.info("Задача успешно ЗАВЕРШЕНА",
            keyValue("taskId", notificationTask.getId())
        );
    }

    /**
     * Шаг 8 (Ретрай): Устанавливает статус RETRY
     * и вычисляет время следующей попытки.
     *
     * @param notificationTask         Задача для обновления.
     * @param errorMessage Причина, по которой требуется ретрай.
     */
    private void scheduleRetry(NotificationTask notificationTask, String errorMessage) {

        int newRetryCount = notificationTask.getRetryCount() + 1;
        DispatcherProperties.RetryProperties retryProps = dispatcherProperties.getRetry();

        if (newRetryCount > retryProps.getMaxAttempts()) {
            log.error("Исчерпаны все попытки ретрая. Перевод в ERROR.",
                keyValue("taskId", notificationTask.getId()),
                keyValue("maxAttempts", retryProps.getMaxAttempts())
            );

            markAsError(
                notificationTask,
                "Исчерпаны попытки ретрая. Последняя ошибка: " + errorMessage,
                null
            );
            return;
        }

        long delayMinutes =
            (long) (retryProps.getInitialDelayMinutes() *
                    Math.pow(retryProps.getMultiplier(), newRetryCount - 1)
            );

        Instant nextRetryTime = clock.instant().plus(Duration.ofMinutes(delayMinutes));

        notificationTask.setTaskStatus(TaskStatus.RETRY);
        notificationTask.setRetryCount(newRetryCount);
        notificationTask.setLastError(errorMessage);
        notificationTask.setNextRetryAt(nextRetryTime);
        taskRepository.save(notificationTask);

        log.warn("Задача отправлена на ретрай",
            keyValue("taskId", notificationTask.getId()),
            keyValue("attempt", newRetryCount),
            keyValue("maxAttempts", retryProps.getMaxAttempts()),
            keyValue("nextRetryAt", nextRetryTime),
            keyValue("reason", errorMessage)
        );
    }

    /**
     * Шаг 8 (Провал): Устанавливает статус ERROR.
     *
     * @param notificationTask         Задача для обновления.
     * @param errorMessage Причина фатальной ошибки.
     * @param e            Исключение (может быть null), вызвавшее ошибку.
     */
    private void markAsError(
        NotificationTask notificationTask,
        String errorMessage,
        Throwable e
    ) {
        log.error("ФАТАЛЬНАЯ ОШИБКА ЗАДАЧИ. Ретраи прекращены.",
            keyValue("taskId", notificationTask.getId()),
            keyValue("reason", errorMessage),
            e
        );

        notificationTask.setTaskStatus(TaskStatus.ERROR);
        notificationTask.setErrorAt(clock.instant());
        notificationTask.setLastError(errorMessage);
        taskRepository.save(notificationTask);
    }

    /**
     * Создает (и сохраняет) {@link NotificationAttempt} в начале отправки
     * со статусом по умолчанию {@code ERROR}.
     *
     * @param notificationTask        Родительская задача.
     * @param clientChannelPreference Настройка канала (адрес).
     * @param templateKey Ключ шаблона.
     * @return Сохраненная сущность {@link NotificationAttempt}.
     */
    private NotificationAttempt createAttempt(
        NotificationTask notificationTask,
        ClientChannelPreference clientChannelPreference,
        String templateKey
    ) {
        NotificationAttempt notificationAttempt = NotificationAttempt
            .builder()
            .taskId(notificationTask.getId())
            .channelType(clientChannelPreference.getChannelType())
            .recipientAddress(clientChannelPreference.getRecipientAddress())
            .templateKeyUsed(templateKey)
            .attemptStatus(AttemptStatus.ERROR)
            .build();

        return attemptRepository.save(notificationAttempt);
    }

    /**
     * Обновляет (и сохраняет) {@link NotificationAttempt}
     * в конце отправки (успех или провал).
     *
     * @param notificationAttempt        Сущность для обновления.
     * @param attemptStatus         Финальный статус (SENT или ERROR).
     * @param errorMessage   Сообщение об ошибке (null, если SENT).
     */
    private void markAttempt(
        NotificationAttempt notificationAttempt,
        AttemptStatus attemptStatus,
        String errorMessage
    ) {
        notificationAttempt.setAttemptStatus(attemptStatus);
        notificationAttempt.setErrorMessage(errorMessage);
        attemptRepository.save(notificationAttempt);
    }
}
