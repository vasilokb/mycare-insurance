package ru.astondevs.mycare.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.dto.redis.RedisEntryDto;
import ru.astondevs.mycare.service.RedisInspectorService;

public interface RedisDebugController {

    /**
     * REST-контроллер для отладки и инспекции ключей в Redis.
     * <p>
     * Предоставляет HTTP GET endpoint для сканирования ключей Redis по заданному шаблону.
     * Используется в основном для диагностики, мониторинга и отладки deduplication-логики.
     * </p>
     *
     * @author Ruslan Radevich
     * @see RedisInspectorService
     * @see RedisEntryDto
     */

    Mono<List<RedisEntryDto>> inspect(
        @RequestParam(defaultValue = "dedup:*") String pattern,
        @RequestParam(defaultValue = "100") int count
    );

}
