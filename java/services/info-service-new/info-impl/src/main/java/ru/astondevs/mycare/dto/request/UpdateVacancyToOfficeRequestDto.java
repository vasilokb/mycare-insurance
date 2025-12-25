package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record UpdateVacancyToOfficeRequestDto (

        @Schema(description = "Название офиса", example = "Офис на Немиге")
        @NotBlank(message = "Поле officeName не равна null, не пустая и не состоит только из пробелов")
        String officeName
){
}
