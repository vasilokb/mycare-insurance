package ru.astondevs.mycare.service.impl;

import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.redis.RedisEntryDto;
import ru.astondevs.mycare.service.RedisInspectorService;

/**
 * Реализация {@link RedisInspectorService}, предоставляющая средства для инспекции ключей Redis как
 * в реактивном, так и в императивном стиле.
 *
 * <p><b>Назначение:</b></p>
 * <ul>
 *   <li>Позволяет сканировать ключи Redis по шаблону с ограничением количества.</li>
 *   <li>Предоставляет как реактивный, так и синхронный API для анализа состояния Redis.</li>
 *   <li>Подходит для отладки, мониторинга и анализа данных в Redis без блокировки основного потока.</li>
 * </ul>
 *
 * <p><b>Методы:</b></p>
 * <ul>
 *   <li>{@code scanKeysReactive} — реактивный метод, возвращающий ключи с их значениями и TTL.</li>
 *   <li>{@code scanKeys} — императивный метод, возвращающий список ключей, соответствующих шаблону.</li>
 * </ul>
 *
 * @author Ruslan Radevich
 */
@Service
@RequiredArgsConstructor
public class RedisInspectorServiceImpl implements RedisInspectorService {

    /**
     * Реактивный шаблон для взаимодействия с Redis. Используется для неблокирующего получения
     * ключей, значений и TTL.
     */
    private final ReactiveStringRedisTemplate reactiveStringRedisTemplate;

    /**
     * Императивный шаблон для взаимодействия с Redis. Используется для синхронного сканирования
     * ключей.
     */
    private final StringRedisTemplate stringRedisTemplate;

    /**
     * Сканирует ключи Redis в реактивном стиле, извлекая их значения и TTL.
     *
     * @param pattern шаблон для поиска ключей (например, {@code user:*})
     * @param count   максимальное количество ключей, возвращаемых за одну итерацию SCAN
     * @return {@code Mono<List<RedisEntryDto>>} — список DTO с ключом, значением и TTL
     */
    @Override
    public Mono<List<RedisEntryDto>> scanKeysReactive(String pattern, int count) {
        ScanOptions options = ScanOptions.scanOptions().match(pattern).count(100).build();
        return reactiveStringRedisTemplate.scan(options)
            .take(count)
            .flatMap(key -> Mono.zip(
                Mono.just(key),
                reactiveStringRedisTemplate.opsForValue().get(key),
                reactiveStringRedisTemplate.getExpire(key)
            ))
            .map(tuple -> RedisEntryDto.builder()
                .key(tuple.getT1())
                .value(tuple.getT2())
                .ttlSeconds(tuple.getT3())
                .build())
            .collectList();
    }


    /**
     * Императивный метод сканирования ключей Redis по заданному шаблону.
     * <p>
     * Использует команду {@code SCAN} через {@link RedisConnection}, возвращая только имена ключей.
     * Подходит для отладочных целей, когда не требуется значение или TTL.
     * </p>
     *
     * @param pattern шаблон для поиска ключей (например, {@code session:*})
     * @param count   максимальное количество ключей, возвращаемых за одну итерацию SCAN
     * @return список ключей, соответствующих шаблону
     */
    public List<String> scanKeys(String pattern, int count) {
        return stringRedisTemplate.execute((RedisConnection connection) -> {
            List<String> keys = new ArrayList<>();
            try (Cursor<byte[]> cursor = connection.scan(
                ScanOptions.scanOptions().match(pattern).count(count).build())) {
                while (cursor.hasNext()) {
                    keys.add(stringRedisTemplate.getStringSerializer().deserialize(cursor.next()));
                }
            }
            return keys;
        });
    }
}


