package ru.astondevs.mycare.dto.passport.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Builder;

@Builder
public record PassportRequestDto(
    @Schema(maxLength = 4, description = "Серия паспорта", example = "4507")
    @NotBlank(message = "Серия паспорта не должна быть пустой")
    String series,

    @Schema(maxLength = 8, description = "Номер паспорта", example = "123456")
    @NotBlank(message = "Номер паспорта не должен быть пустым")
    String number,

    @Schema(description = "Дата окончания действия паспорта", example = "2025-06-25")
    @NotNull(message = "Дата окончания действия паспорта не должна быть null")
    LocalDate validityDate,

    @Schema(description = "Дата выдачи паспорта", example = "2025-06-25")
    @NotNull(message = "Дата выдачи паспорта не должна быть null")
    LocalDate issueDate,

    @Schema(maxLength = 124, description = "Подразделение выдачи", example = "Отдел УФМС")
    @NotBlank(message = "Подразделение выдачи не должно быть пустым")
    String department
) {

}

