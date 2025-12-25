package ru.astondevs.mycare.service.blockStrategy;

import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.dto.BlockContext;
import ru.astondevs.mycare.repository.UserRepository;
import ru.astondevs.mycare.service.BlockStrategy;

/**
 * Реализация стратегии {@link BlockStrategy} для ручной разблокировки пользователя.
 * <p>
 * Применяется, если пользователь ранее был заблокирован (т.е. {@code blockTime != null}). Удаляет
 * связанные ключи из Redis и сбрасывает время блокировки в сущности пользователя.
 * </p>
 *
 * <p><b>Удаляемые ключи в Redis:</b></p>
 * <ul>
 *   <li>{@code user:block:{userId}:status}</li>
 *   <li>{@code user:block:{userId}:time}</li>
 *   <li>{@code user:block:{userId}:period}</li>
 * </ul>
 *
 * <p><b>Условия применения:</b></p>
 * <ul>
 *   <li>Разблокировка выполняется только если {@code blockTime} установлен</li>
 *   <li>Если пользователь уже разблокирован — метод не делает ничего</li>
 * </ul>
 *
 * @author Ruslan Radevich
 */

@Component
@RequiredArgsConstructor
public class BlockStrategyImplUnblock implements BlockStrategy {

    private final RedisTemplate<String, String> redisTemplate;
    private final UserRepository userRepository;


    /**
     * Снимает блокировку с пользователя, если она была установлена.
     * <p>
     * Удаляет связанные Redis-ключи и сбрасывает {@code blockTime} в сущности пользователя.
     * </p>
     *
     * @param ctx контекст блокировки, содержащий пользователя, период и идентификатор
     */

    @Override
    public void apply(BlockContext ctx) {
        if (ctx.user().getBlockTime() != null) {
            redisTemplate.delete(Arrays.asList(
                ctx.redisKeyPrefix() + ":status",
                ctx.redisKeyPrefix() + ":time",
                ctx.redisKeyPrefix() + ":period"
            ));

            ctx.user().setBlockTime(null);
            userRepository.save(ctx.user());
        }
    }
}


