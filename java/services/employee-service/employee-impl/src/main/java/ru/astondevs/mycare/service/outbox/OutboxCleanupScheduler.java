package ru.astondevs.mycare.service.outbox;


import static net.logstash.logback.argument.StructuredArguments.keyValue;
import static ru.astondevs.mycare.util.constants.OutboxConstants.TagValues.ITEMS_PER_BATCH;
import static ru.astondevs.mycare.util.constants.OutboxConstants.TagValues.SHEDULERLOCK_NAME;
import static ru.astondevs.mycare.util.constants.OutboxConstants.TagValues.TTL_DAYS;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.repository.OutboxRepository;

/**
 * Сервис фонового обслуживания (Housekeeping) таблицы Outbox.
 * <p>
 * Отвечает за регулярную очистку базы данных от исторических событий,
 * которые уже были успешно отправлены в Kafka (статус {@code SENT}).
 * Это предотвращает бесконечный рост таблицы, который мог бы привести к деградации
 * производительности индексов и замедлению отправки новых событий.
 * <p>
 * Работает в режиме "один экземпляр на кластер" благодаря интеграции с ShedLock.
 *
 * @author Ivan Sakharov
 * @since 12/18/2025
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxCleanupScheduler {

    /**
     * Размер пакета записей для однократного удаления
     * (защита от долгих транзакций).
     */
    private static final int BATCH_SIZE = ITEMS_PER_BATCH;

    /**
     * Срок хранения выполненных событий в днях (Time To Live).
     */
    private static final int RETENTION_DAYS = TTL_DAYS;

    private final OutboxRepository outboxRepository;

    /**
     * Запускает процедуру пакетного удаления устаревших событий.
     * <p>
     * <b>Расписание:</b> Ежедневно в 03:00 ночи (время наименьшей нагрузки).
     * <p>
     * <b>Алгоритм работы:</b>
     * <ol>
     * <li>Вычисляет пороговую дату: {@code now() - RETENTION_DAYS}.</li>
     * <li>Удаляет записи порциями по {@link #BATCH_SIZE} штук в цикле.</li>
     * <li>Цикл продолжается до тех пор, пока количество удаленных за итерацию записей
     * равно размеру пачки (значит, есть вероятность, что остались еще записи).</li>
     * <li>Если удалено меньше, чем размер пачки — процесс завершается.</li>
     * </ol>
     * <p>
     * Метод защищен аннотацией {@link SchedulerLock}, чтобы в развернутом кластере микросервисов
     * очистку выполнял только один инстанс приложения одновременно.
     */
    @Scheduled(cron = "0 00 03 * * ?")
    @SchedulerLock(
        name = SHEDULERLOCK_NAME,
        lockAtMostFor = "${scheduler.lock.at-most-for}",
        lockAtLeastFor = "${scheduler.lock.at-least-for}"
    )
    public void cleanProcessedEvents() {
        log.info("Starting Outbox cleanup task.");

        Instant retentionDate = Instant.now().minus(RETENTION_DAYS, ChronoUnit.DAYS);
        int totalDeletedCount = 0;
        int inBatchDeletedCount;

        try {
            do {
                inBatchDeletedCount = outboxRepository.deleteSentEventsOlderThan(
                    retentionDate,
                    BATCH_SIZE
                );
                totalDeletedCount += inBatchDeletedCount;

            } while (inBatchDeletedCount == BATCH_SIZE);

        } catch (Exception e) {
            log.error(
                "Error during Outbox cleanup task. Task will be retried on next schedule.",
                keyValue("totalDeletedSoFar", totalDeletedCount),
                keyValue("errorMessage", e.getMessage()),
                e
            );
        }
    }
}
