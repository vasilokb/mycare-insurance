package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.Instalment;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * DTO для TrSr 5 - Отправка заявки на оформление страхования авиации
 *
 * @author Nazar Darvesh
 */
public record TravelAviationToCreateDto(

    @NotNull(message = "Поле  individualId не может быть null")
    @Schema(description = "id пользователя", example = "10111681-d18f-4830-ac25-c1f3460d6311")
    UUID individualId,

    @NotNull(message = "Поле insuranceStatus не может быть null")
    @Schema(description = "Статус заявления на полис", example = "PENDING")
    InsuranceStatus insuranceStatus,

    @NotNull(message = "Дата начала действия полиса не может быть null")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата начала действия полиса", example = "12-12-2024", type = "string")
    LocalDate startDate,

    @NotNull(message = "Дата окончания действия полиса не может быть null")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата окончания действия полиса", example = "11-12-2025", type = "string")
    LocalDate endDate,

    @Schema(description = "Страховая сумма", example = "30550")
    BigDecimal sumInsured,

    @NotNull(message = "Поле cost не может быть null")
    @Schema(description = "Стоимость полиса(цена, за которую страхователь приобретает полис)", example = "2000")
    BigDecimal cost,

    @NotNull(message = "Поле instalment не может быть null")
    @Schema(description = "Рассрочка", example = "THREE")
    Instalment instalment
) {

}
