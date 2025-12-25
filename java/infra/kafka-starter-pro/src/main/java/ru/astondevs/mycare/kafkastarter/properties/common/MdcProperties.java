package ru.astondevs.mycare.kafkastarter.properties.common;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import ru.astondevs.mycare.kafkastarter.properties.validator.MdcValidationGroup;

/**
 * Конфигурационные свойства для управления механизмом сквозной трассировки через MDC.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
@Getter
@Setter
public class MdcProperties {

    /**
     * Включает или отключает автоматическую передачу MDC-контекста через заголовки Kafka.
     * По умолчанию выключено.
     */
    private boolean enabled = false;

    /**
     * Список строковых ключей, значения которых будут скопированы из заголовков
     * во входящем сообщении и восстановлены как в MDC (для логов),
     * так и в Baggage (для трассировки).
     * <p>
     * <b>Валидация:</b> Если {@code enabled = true}, этот список
     * не должен быть пустым.
     */
    @NotEmpty(
        message = "starter.kafka.mdc.keys must contain at least one key when mdc.enabled is true",
        groups = MdcValidationGroup.class
    )
    private List<String> keys = new ArrayList<>();
}
