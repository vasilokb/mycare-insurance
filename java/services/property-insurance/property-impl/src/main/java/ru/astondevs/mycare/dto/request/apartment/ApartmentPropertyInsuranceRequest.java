package ru.astondevs.mycare.dto.request.apartment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

public record ApartmentPropertyInsuranceRequest(
    @NotNull(message = "Стоимость страховки не может быть пустой")
    @Schema(description = "Стоимость страховки", example = "30000")
    BigDecimal cost,

    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    @Schema(description = "Дата начала действия полиса", example = "30-03-2025")
    LocalDate startDate,

    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    @Schema(description = "Дата окончания действия полиса", example = "20-06-2024")
    LocalDate endDate,

    @Schema(description = "Страховая сумма", example = "1500000")
    BigDecimal sumInsured,

    @NotNull(message = "Поле paymentSum не может быть пустым")
    @Schema(description = "Сумма платежа", example = "15000")
    BigDecimal paymentSum,

    @NotNull(message = "Поле InsuranceStatus не может быть пустым")
    @Schema(description = "Статус страховки", example = "PENDING")
    InsuranceStatus insuranceStatus,

    @NotNull(message = "Поле paymentFrequency не может быть пустым")
    @Schema(description = "Периодичность платежей по полису", example = "ONCE_IN_MONTH")
    PaymentFrequency paymentFrequency,

    @NotNull(message = "Поле risksTheft не может быть пустым")
    @Schema(description = "Страховка ли от кражи", example = "true")
    boolean risksTheft,

    @NotNull(message = "Поле risksFire не может быть пустым")
    @Schema(description = "Страховка ли от пожара", example = "false")
    boolean risksFire,

    @NotNull(message = "Поле risksFlooding не может быть пустым")
    @Schema(description = "Страховка ли от затопления", example = "false")
    boolean risksFlooding,

    @NotNull(message = "Поле risksDisasters не может быть пустым")
    @Schema(description = "Страховка ли от стихийных бедствий", example = "true")
    boolean risksDisasters,

    @NotBlank(message = "Поле documents не может быть пустым")
    @Schema(description = "URL документа или путь к документу, который был загружен пользователем.",
            example = "https://example.com/document.jpg")
    String documents
) {}
