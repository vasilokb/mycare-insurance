package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.UUID;

/**
 * DTO для удаления нескольких вакансий
 *
 * @author AlexeyRbnk
 */
public record DeleteVacanciesDtoRequest (
    @NotNull(message = "список id вакансий для удаления не должен быть пуст")
    @Schema(defaultValue = "список id для удаления",
        description = "список id вакансий для удаления")
    List<UUID> vacancyIds
){
}
