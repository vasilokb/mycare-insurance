package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record UpdateVacancyToContactRequestDto (

        @NotBlank(message = "Фамилия обязательна")
        @Schema(defaultValue = "Cat", description = "Default lastName")
        String lastName
) {
}
