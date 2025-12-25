package ru.astondevs.mycare.logging.config;

import static net.logstash.logback.argument.StructuredArguments.keyValue;
import io.micrometer.context.ContextSnapshot;
import io.micrometer.context.ContextSnapshotFactory;
import jakarta.annotation.PostConstruct;
import java.util.concurrent.CancellationException;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Hooks;
import ru.astondevs.mycare.logging.constant.LogKeys;

/**
 * Конфигурация глобальных перехватчиков (Hooks) для Project Reactor.
 * <p>
 * Данный класс загружается только в реактивном стеке и отвечает за обработку ошибок,
 * которые выпадают из стандартного потока выполнения (например, ошибки, возникшие
 * после отмены подписки или после отправки терминального сигнала).
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Slf4j
public class ReactorHooksConfig {

    /**
     * Инициализирует хук {@code Hooks.onErrorDropped}.
     * <p>
     * Реализация обеспечивает сохранность контекста трассировки (TraceID/SpanID)
     * с использованием {@link ContextSnapshot}, что позволяет связывать потерянные
     * ошибки с конкретным запросом в системе логирования.
     */
    @PostConstruct
    public void initReactorHooks() {

        Hooks.onErrorDropped(t -> {
            if (t instanceof CancellationException) {
                return;
            }

            try (ContextSnapshot.Scope contextSnapshot =
                ContextSnapshotFactory.builder()
                    .build()
                    .captureAll()
                    .setThreadLocals()) {

                log.error("Dropped error in Reactor chain",
                    keyValue(LogKeys.ERROR_TYPE, t.getClass().getSimpleName()),
                    keyValue(LogKeys.MESSAGE, t.getMessage() != null ? t.getMessage() : "No message"),
                    t
                );
            }
        });
    }
}
