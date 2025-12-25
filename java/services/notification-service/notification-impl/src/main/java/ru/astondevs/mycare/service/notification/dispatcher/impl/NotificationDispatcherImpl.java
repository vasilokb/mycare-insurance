package ru.astondevs.mycare.service.notification.dispatcher.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.config.dispatcher.DispatcherProperties;
import ru.astondevs.mycare.model.entity.NotificationTask;
import ru.astondevs.mycare.repository.NotificationTaskRepository;
import ru.astondevs.mycare.service.notification.dispatcher.NotificationDispatcher;
import ru.astondevs.mycare.service.notification.dispatcher.NotificationTaskProcessor;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import static net.logstash.logback.argument.StructuredArguments.keyValue;

/**
 * Реализация {@link NotificationDispatcher} ("Планировщик").
 * <p>
 * Запускается по {@link Scheduled} и отвечает только за
 * захват пачки задач из БД (используя "SELECT ... SKIP LOCKED")
 * и делегирование их {@link NotificationTaskProcessor}.
 * <p>
 * <b>Архитектурное решение:</b>
 * Этот класс намеренно не является транзакционным.
 * Транзакция для поиска управляется на
 * уровне {@link NotificationTaskRepository}, а транзакция
 * для обработки — на уровне
 * {@link NotificationTaskProcessor}.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
@ConditionalOnProperty(
    prefix = "app.dispatcher",
    name = "enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class NotificationDispatcherImpl implements NotificationDispatcher {

    /**
     * "Тайп-сейф" конфигурация для Диспетчера
     * (e.g., poll-delay-ms, batchSize).
     */
    private final DispatcherProperties properties;

    /**
     * Репозиторий для выполнения "блокирующего" запроса
     * {@code findAndLockPendingTasks}.
     */
    private final NotificationTaskRepository taskRepository;

    /**
     * Воркер, которому делегируется фактическая
     * обработка каждой задачи.
     */
    private final NotificationTaskProcessor taskProcessor;

    /**
     * Инжектированный бин {@link Clock} (UTC) для передачи
     * "текущего времени" в запрос {@code findAndLockPendingTasks}.
     */
    private final Clock clock;

    /**
     * {@inheritDoc}
     * <p>
     * Запускается по {@link Scheduled} (интервал задан в
     * {@code app.dispatcher.poll-delay-ms}).
     */
    @Override
    @Scheduled(fixedDelayString = "${app.dispatcher.poll-delay-ms:5000}")
    public void dispatchPendingNotifications() {

        final Instant now = clock.instant();
        final Pageable pageable = PageRequest.of(0, properties.getBatchSize());

        List<NotificationTask> tasksToProcess = fetchAndLockTasks(now, pageable);

        if (tasksToProcess.isEmpty()) {
            return;
        }

        tasksToProcess.forEach(this::processTaskSafely);
    }

    /**
     * Вспомогательный метод, оборачивающий вызов репозитория
     * в {@code try-catch}.
     *
     * @param now      Текущее время.
     * @param pageable Лимит выборки (Pageable).
     * @return Список заблокированных задач.
     */
    private List<NotificationTask> fetchAndLockTasks(Instant now, Pageable pageable) {
        try {
            Instant zombieTimeout = now.minusMillis(properties.getZombieTaskTimeoutMs());

            return taskRepository.findAndLockPendingTasks(
                now,
                zombieTimeout,
                pageable
            );
        } catch (Exception e) {
            log.error("Критическая ошибка: Диспетчер не смог захватить задачи из БД.",
                keyValue("message", e.getMessage()),
                e
            );

            return List.of();
        }
    }

    /**
     * Безопасный вызов {@link NotificationTaskProcessor}.
     * <p>
     * Этот {@code try-catch} блок существует как "последний
     * рубеж обороны" для перехвата не-транзакционных ошибок
     * (e.g., {@code OutOfMemoryError} или баг в Spring AOP).
     * <p>
     * Вся бизнес-логика (Fatal/Temporary exceptions)
     * обрабатывается внутри {@code taskProcessor}.
     *
     * @param task Задача для обработки.
     */
    private void processTaskSafely(NotificationTask task) {
        try {
            taskProcessor.processTask(task);
        } catch (Exception e) {
            log.error("Критическая, неперехваченная ошибка при обработке." +
                      "Транзакция (REQUIRES_NEW) должна была быть откатана.",
                keyValue("taskId", task.getId()),
                e
            );
        }
    }
}
