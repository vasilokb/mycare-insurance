package ru.astondevs.mycare.dto.request.house;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record IndividualHousePropertyRequest(

    @NotNull(message = "Стоимость страховки не может быть пустой")
    @Schema(description = "Стоимость страховки")
    BigDecimal cost,

    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    @Schema(description = "Дата начала действия полиса")
    LocalDate startDate,

    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    @Schema(description = "Дата окончания действия полиса")
    LocalDate endDate,

    @Schema(description = "Страховая сумма")
    BigDecimal sumInsured,

    @NotNull(message = "Поле paymentSum не может быть пустым")
    @Schema(description = "Сумма платежа")
    BigDecimal paymentSum

) {}