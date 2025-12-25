package ru.astondevs.mycare.outbox;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxScheduler {

    @Value("${APPLICATION_NAME}:${SERVER_PORT}")
    private String instanceInfo;

    private static final String SHEDLOCK_NAME= "outboxProcessLock";

    private final OutboxService outboxService;

    @Scheduled(fixedDelayString = "${outbox.scheduled.fixedDelayMs}")
    @SchedulerLock(
        name = SHEDLOCK_NAME,
        lockAtLeastFor = "${outbox.scheduler.lock-at-least-for}",
        lockAtMostFor = "${outbox.scheduler.lock-at-most-for}"
    )
    public void processOutbox(){
        log.info("Outbox processing started - {}", instanceInfo);
        outboxService.processAll();
        log.info("Outbox processing completed - {}", instanceInfo);
    }
}
