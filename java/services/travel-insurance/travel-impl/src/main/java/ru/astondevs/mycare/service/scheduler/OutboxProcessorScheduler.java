package ru.astondevs.mycare.service.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.astondevs.mycare.kafka.service.KafkaSender;

/**
 * Планировщик для периодической обработки событий Outbox.
 * <p>
 * Запускается каждые 60 секунд, извлекает события со статусом PENDING или ERROR и отправляет их в
 * Kafka через {@link KafkaSender}.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OutboxProcessorScheduler {

    private final OutboxProcessorService outboxEventService;

    @Scheduled(fixedDelay = 60000) // интервал в миллисекундах (60 000 = 1 минута)
    public void scheduledProcess() {
        outboxEventService.processOutboxEvents(); // вызов через бин Spring, @Transactional сработает
    }
}
