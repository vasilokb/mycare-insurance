package ru.astondevs.mycare.service;

import java.util.List;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.redis.RedisEntryDto;

/**
 * Сервис для инспекции ключей Redis, реализующий {@link RedisInspectorService}.
 * @author Ruslan Radevich
 */

public interface RedisInspectorService {

    Mono<List<RedisEntryDto>> scanKeysReactive(String pattern, int count);

    List<String> scanKeys(String pattern, int count);

}
