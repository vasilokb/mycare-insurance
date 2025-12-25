package ru.astondevs.mycare.controller.impl;

import static net.logstash.logback.argument.StructuredArguments.keyValue;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import ru.astondevs.mycare.controller.RedisDebugController;
import ru.astondevs.mycare.dto.redis.RedisEntryDto;
import ru.astondevs.mycare.service.RedisInspectorService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/debug/redis")
public class RedisDebugControllerImpl implements RedisDebugController {

    private final RedisInspectorService redisInspectorService;

    /**
     * Сканирует ключи Redis по заданному шаблону.
     *
     * @param pattern шаблон ключей Redis (например, {@code dedup:*}). По умолчанию —
     *                {@code dedup:*}.
     * @param count   максимальное количество возвращаемых ключей. По умолчанию — {@code 100}.
     * @return список DTO с информацией о найденных ключах, включая TTL и значение.
     */

    @GetMapping
    public Mono<List<RedisEntryDto>> inspect(
        @RequestParam(defaultValue = "dedup:*") String pattern,
        @RequestParam(defaultValue = "100") int count
    ) {
        log.info("Запрос на инспекцию ключей Redis",
            keyValue("pattern", pattern),
            keyValue("count", count));

        return redisInspectorService.scanKeysReactive(pattern, count);
    }

}
