package ru.astondevs.mycare.service.blockStrategy;

import java.time.LocalDateTime;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.BlockStrategy;

/**
 * Реализация стратегии {@link BlockStrategy} для автоматической разблокировки пользователей.
 * <p>
 * Проверяет, истек ли период блокировки пользователя, и если да — удаляет связанные ключи из Redis,
 * сбрасывает время блокировки и сохраняет обновлённую сущность пользователя.
 * </p>
 *
 * <p><b>Логика разблокировки:</b></p>
 * <ul>
 *   <li>{@code MONTH} — разблокировка, если {@code blockTime} раньше чем месяц назад</li>
 *   <li>{@code YEAR} — разблокировка, если {@code blockTime} раньше чем год назад</li>
 *   <li>{@code INDEFINITELY} — автоматическая разблокировка не применяется</li>
 * </ul>
 *
 * <p><b>Redis cleanup:</b></p>
 * Удаляются ключи:
 * <ul>
 *   <li>{@code user:block:{userId}:status}</li>
 *   <li>{@code user:block:{userId}:time}</li>
 *   <li>{@code user:block:{userId}:period}</li>
 * </ul>
 *
 * @author Ruslan Radevich
 */

@Slf4j
@Component
@RequiredArgsConstructor
public class BlockStrategyImplAutoUnblock implements BlockStrategy {

    private final RedisTemplate<String, String> redisTemplate;
    private final UserRepository userRepository;

    /**
     * Применяет стратегию авто-разблокировки: если срок блокировки истёк, удаляет Redis-ключи и
     * сбрасывает {@code blockTime} у пользователя.
     *
     * @param ctx контекст блокировки, содержащий пользователя, период и идентификатор
     */

    @Override
    public void apply(BlockContext ctx) {
        boolean expired = switch (ctx.period()) {
            case MONTH -> ctx.user().getBlockTime() != null &&
                          ctx.user().getBlockTime().isBefore(LocalDateTime.now().minusMonths(1));
            case YEAR -> ctx.user().getBlockTime() != null &&
                         ctx.user().getBlockTime().isBefore(LocalDateTime.now().minusYears(1));
            case INDEFINITELY -> false;
        };

        if (expired) {
            redisTemplate.delete(Arrays.asList(
                ctx.redisKeyPrefix() + ":status",
                ctx.redisKeyPrefix() + ":time",
                ctx.redisKeyPrefix() + ":period"
            ));

            ctx.user().setBlockTime(null);
            userRepository.save(ctx.user());
            log.info("Auto-unblocked user {} after {}", ctx.userId(), ctx.period());
        } else {
            log.info("User {} not unblocked — blocking period {} not expired", ctx.userId(),
                ctx.period());
        }
    }
}
