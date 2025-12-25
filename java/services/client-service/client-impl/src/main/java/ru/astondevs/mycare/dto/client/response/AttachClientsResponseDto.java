package ru.astondevs.mycare.dto.client.response;

import java.util.List;
import java.util.UUID;
import lombok.Builder;

@Builder
public record AttachClientsResponseDto(
    String message,
    String specialistId,
    List<UUID> attachedClientIds) {

}
