package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.VacancyStatus;

@Builder
public record UpdateVacancyStatusRequestDto(

    @NotNull(message = "Статус вакансии обязателен")
    @Schema(defaultValue = "PUBLISHED", description = "Default status")
    VacancyStatus status
)
{ }
