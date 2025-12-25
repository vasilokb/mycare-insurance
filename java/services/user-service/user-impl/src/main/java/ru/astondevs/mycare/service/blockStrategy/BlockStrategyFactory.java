package ru.astondevs.mycare.service.blockStrategy;

import java.util.EnumMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.exception.InvalidLockStatusException;
import ru.astondevs.mycare.model.enums.BlockStatus;
import ru.astondevs.mycare.service.BlockStrategy;
import ru.astondevs.mycare.starterexceptionhandler.exception.ApplicationException;
import ru.astondevs.mycare.util.ConstantsUtil;

/**
 * Фабрика стратегий блокировки пользователей.
 * <p>
 * Реализует паттерн Strategy, позволяя динамически выбирать реализацию {@link BlockStrategy} в
 * зависимости от значения {@link BlockStatus}. Используется для делегирования логики блокировки,
 * разблокировки и авто-разблокировки соответствующим стратегиям.
 * </p>
 *
 * <p><b>Поддерживаемые стратегии:</b></p>
 * <ul>
 *   <li>{@code BLOCK} — {@link BlockStrategyImplBlock}</li>
 *   <li>{@code UNBLOCK} — {@link BlockStrategyImplUnblock}</li>
 *   <li>{@code AUTO_UNBLOCK} — {@link BlockStrategyImplAutoUnblock}</li>
 * </ul>
 *
 * <p><b>Ошибки:</b></p>
 * <ul>
 *   <li>Если передан неподдерживаемый {@link BlockStatus},
 *   выбрасывается {@link ApplicationException}
 *       с кодом {@code HttpStatus.BAD_REQUEST} и сообщением
 *       {@code ConstantsUtil.INVALID_LOCK_STATUS}.</li>
 * </ul>
 *
 * @author Ruslan Radevich
 */

@Component
public class BlockStrategyFactory {

    private final Map<BlockStatus, BlockStrategy> strategyMap = new EnumMap<>(BlockStatus.class);

    public BlockStrategyFactory(
        BlockStrategyImplBlock block,
        BlockStrategyImplUnblock unblock,
        BlockStrategyImplAutoUnblock autoUnblock
    ) {
        strategyMap.put(BlockStatus.BLOCK, block);
        strategyMap.put(BlockStatus.UNBLOCK, unblock);
        strategyMap.put(BlockStatus.AUTO_UNBLOCK, autoUnblock);
    }

    public BlockStrategy getStrategy(BlockStatus status) {
        BlockStrategy strategy = strategyMap.get(status);
        if (strategy == null) {
            throw new InvalidLockStatusException(ConstantsUtil.INVALID_LOCK_STATUS);
        }
        return strategy;
    }
}