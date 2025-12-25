package ru.astondevs.mycare.kafka.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import ru.astondevs.mycare.model.enums.ClaimStatus;

public record ClaimStatusUpdateDto (
    @NotNull(message = "Статус не может быть пустым")
    @Schema(description = "Статус страхового полиса", example = "PENDING")
    ClaimStatus status,

    @Email(message = "Неверный формат email")
    @Schema(description = "Email страхователя", example = "example@gmail.com")
    String email,

    @Schema(description = "Причина отклонения страхового полиса", example = "Недостаточно документов", nullable = true)
    String rejectionReason
){

}
