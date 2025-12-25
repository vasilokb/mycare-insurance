package ru.astondevs.mycare.dto;

import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.BlockingPeriod;

/**
 * Контекст блокировки пользователя, используемый для хранения и обработки информации о временных
 * ограничениях доступа в системе.
 * <p>
 *
 * @author Ruslan Radevich
 */
@Builder
public record BlockContext(
    UUID userId,
    BlockingPeriod period,
    User user) {

    public String redisKeyPrefix() {
        return "user:block:" + userId;
    }

}
