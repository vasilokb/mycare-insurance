package ru.astondevs.mycare.security.model;

import java.util.List;
import java.util.UUID;

/**
 * DTO для текущего пользователя.
 */
public record CurrentUser(UUID userId, UUID keycloakId, List<String> roles) {}
