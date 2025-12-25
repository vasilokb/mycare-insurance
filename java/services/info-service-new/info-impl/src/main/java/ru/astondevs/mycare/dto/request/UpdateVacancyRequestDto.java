package ru.astondevs.mycare.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.EmploymentType;
import ru.astondevs.mycare.model.enums.ScheduleType;

import java.math.BigDecimal;


/**
 * ДТО для обновления вакансий по ID
 *
 * @author Ruslan Radevich
 */

@Builder
public record UpdateVacancyRequestDto(

        @NotBlank(message = "Название вакансии не должно быть пустым")
        @Schema(defaultValue = "Title of the vacancy", description = "Default Title")
        String title,

        @NotBlank(message = "Краткое описание не должно быть пустым")
        @Schema(defaultValue = "short description of vacancy", description = "Default descriptionShort")
        String descriptionShort,

        @NotBlank(message = "Образование не должно быть пустым")
        @Schema(defaultValue = "some education", description = "Default education")
        String education,

        @NotBlank(message = "Опыт работы обязателен")
        @Schema(defaultValue = "some experience", description = "Default experience")
        String experience,

        @NotBlank(message = "Навыки не должны быть пустыми")
        @Schema(defaultValue = "some skills", description = "Default skills")
        String skills,

        @NotNull(message = "Тип занятости обязателен")
        @Schema(defaultValue = "FULL_TIME", description = "Default employmentType")
        EmploymentType employmentType,

        @NotNull(message = "График работы обязателен")
        @Schema(defaultValue = "STANDARD", description = "Default scheduleType")
        ScheduleType scheduleType,

        @DecimalMin(value = "0.0", inclusive = false, message = "Зарплата должна быть положительной")
        @Schema(defaultValue = "3000", description = "Default salary")
        BigDecimal salary,

        @Valid
        UpdateVacancyToOfficeRequestDto updateVacancyToOfficeRequestDto,

        @Valid
        UpdateVacancyToContactRequestDto updateVacancyToContactRequestDto

) {

}

