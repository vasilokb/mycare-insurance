package ru.astondevs.mycare.dto.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

/**
 * ДТО для обновления города по ID
 *
 * @author Ruslan Radevich
 */

@Builder
public record UpdateCityDto(

        @Schema(description = "Название города", example = "Минск")
        @NotBlank(message = "Поле name не равна null, не пустая и не состоит только из пробелов")
        String name,

        @Schema(description = "Страна", example = "Беларусь")
        @NotBlank(message = "Поле country не равна null, не пустая и не состоит только из пробелов")
        String country,

        @Schema(description = "Регион", example = "Минская область")
        String region,

        @Schema(description = "Район", example = "Минский район")
        String district
) {


}
