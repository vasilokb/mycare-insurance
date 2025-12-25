package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/***
 * DTO для продления договора страхования
 *
 * @author Artsiom Karpuk
 */
public record TravelInsuranceToRenewDto(
        @NotNull(message = "Дата начала действия полиса не может быть пустой")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
        @Schema(description = "Дата начала действия полиса", example = "11-03-2025", type = "string")
        LocalDate startDate,

        @NotNull(message = "Дата окончания действия полиса не может быть пустой")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
        @Schema(description = "Дата окончания действия полиса", example = "10-11-2025", type = "string")
        LocalDate endDate,

        @Schema(description = "Страховая сумма", example = "30550")
        BigDecimal sumInsured,

        @Schema(description = "Стоимость полиса(цена, за которую страхователь приобретает полис)", example = "200")
        BigDecimal cost
) {
}
