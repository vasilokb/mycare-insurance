package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

/**
 * DTO для удаления вакансий
 *
 * @author Ruslan Radevich
 */


@Builder
public record VacancyDeleteDto(

        @NotNull(message = "Поле vacancy_id не может быть null")
        @Schema(description = "ID вакансий",
                example = "a378b139-5ec4-4684-8e0d-93a800aad558")
        UUID vacancyId
) {

}