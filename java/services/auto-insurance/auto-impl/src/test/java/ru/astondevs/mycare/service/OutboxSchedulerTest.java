package ru.astondevs.mycare.service;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.outbox.OutboxScheduler;
import ru.astondevs.mycare.outbox.OutboxService;

@ExtendWith(MockitoExtension.class)
class OutboxSchedulerTest {

    @Mock
    private OutboxService outboxService;

    @InjectMocks
    private OutboxScheduler outboxScheduler;

    @Test
    @DisplayName("При вызове processOutbox() вызывается ровно один раз метод processAll() у OutboxService")
    void processOutbox_callsProcessAll() {
        // Act
        outboxScheduler.processOutbox();

        // Assert
        verify(outboxService, times(1)).processAll();
    }
}
