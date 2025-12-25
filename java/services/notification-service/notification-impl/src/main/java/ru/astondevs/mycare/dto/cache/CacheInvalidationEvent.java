package ru.astondevs.mycare.dto.cache;

import java.io.Serializable;

/**
 * DTO-событие для инвалидации кэша через Redis Pub/Sub.
 * <p>
 * Используется вместо хрупких строковых протоколов (e.g., "name::key").
 * Гарантирует типобезопасность и удобство расширения (например, можно добавить timestamp или reason).
 *
 * @param cacheName Имя кэша (e.g., "client_channels").
 * @param key       Ключ записи.
 *
 * @author Ivan Sergienko
 * @since 1.0.0
 */
public record CacheInvalidationEvent(
    String cacheName,
    String key
) implements Serializable {}
