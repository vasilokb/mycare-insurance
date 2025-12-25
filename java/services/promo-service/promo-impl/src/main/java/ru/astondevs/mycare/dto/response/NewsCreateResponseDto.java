package ru.astondevs.mycare.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;
import lombok.Builder;

@Builder
public record NewsCreateResponseDto(
    @Schema(description = "Идентификатор новости", example = "789e4567-e89b-12d3-a456-426614174000")
        UUID newsId,
    @Schema(description = "Статус ответа", example = "created") String status,
    @Schema(description = "Код ответа", example = "201") String code,
    @Schema(description = "Описание ответа", example = "Новость успешно создана") String title) {}
