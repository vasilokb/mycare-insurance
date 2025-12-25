package ru.astondevs.mycare.service.blockStrategy;

import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.model.enums.BlockingPeriod;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.BlockStrategy;

/**
 * Реализация стратегии {@link BlockStrategy} для установки блокировки пользователя.
 * <p>
 * Применяется, когда пользователь ещё не заблокирован ({@code blockTime == null}). Устанавливает
 * текущее время блокировки, сохраняет статус в Redis и обновляет сущность пользователя.
 * </p>
 *
 * <p><b>Записываемые ключи в Redis:</b></p>
 * <ul>
 *   <li>{@code user:block:{userId}:status} → {@code BLOCK}</li>
 *   <li>{@code user:block:{userId}:time} → текущее время</li>
 *   <li>{@code user:block:{userId}:period} → значение {@link BlockingPeriod} или {@code NONE}</li>
 * </ul>
 *
 * <p><b>Условия применения:</b></p>
 * <ul>
 *   <li>Блокировка применяется только если {@code blockTime} отсутствует</li>
 *   <li>Повторный вызов не приводит к перезаписи Redis или обновлению пользователя</li>
 * </ul>
 *
 * @author Ruslan Radevich
 */

@Component
@RequiredArgsConstructor
public class BlockStrategyImplBlock implements BlockStrategy {

    private final RedisTemplate<String, String> redisTemplate;
    private final UserRepository userRepository;

    /**
     * Устанавливает блокировку пользователя, если она ещё не была установлена.
     * <p>
     * Записывает статус, время и период блокировки в Redis, а также обновляет {@code blockTime} в
     * сущности пользователя.
     * </p>
     *
     * @param ctx контекст блокировки, содержащий пользователя, период и идентификатор
     */

    @Override
    public void apply(BlockContext ctx) {
        if (ctx.user().getBlockTime() == null) {
            LocalDateTime now = LocalDateTime.now();
            String prefix = ctx.redisKeyPrefix();

            redisTemplate.opsForValue().set(prefix + ":status", "BLOCK");
            redisTemplate.opsForValue().set(prefix + ":time", now.toString());
            redisTemplate.opsForValue().set(prefix + ":period",
                ctx.period() != null ? ctx.period().name() : "NONE");

            ctx.user().setBlockTime(now);
            userRepository.save(ctx.user());
        }
    }
}
