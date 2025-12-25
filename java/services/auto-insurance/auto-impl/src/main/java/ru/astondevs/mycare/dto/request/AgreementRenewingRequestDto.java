package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Positive;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * DTO с данными запроса на продления договора автострахования
 *
 * @author Mikhail Snikhovskii
 */
@Builder
public record AgreementRenewingRequestDto(

    @Positive(message = "Поле cost должно быть больше нуля")
    @NotNull(message = "Поле cost не может быть null")
    @Schema(description = "Стоимость полиса", example = "13245.21")
    BigDecimal cost,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @NotNull(message = "Поле startDate не может быть null")
    @Schema(description = "Дата начала действия полиса", type = "string", example = "19-06-2024")
    LocalDate startDate,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @NotNull(message = "Поле endDate не может быть null")
    @Schema(description = "Дата окончания действия полиса", type = "string", example = "18-06-2025")
    LocalDate endDate,

    @NotNull(message = "Поле paymentFrequency не может быть пустым")
    @Schema(description = "Периодичность платежей по полису", example = "ONCE_IN_SIX_MONTHS")
    PaymentFrequency paymentFrequency,

    @Positive(message = "Поле paymentSum должно быть больше нуля")
    @NotNull(message = "Поле paymentSum не может быть null")
    @Schema(description = "Сумма платежа", example = "1432567.07")
    BigDecimal paymentSum
) {
    @AssertTrue(message = "End date must be after start date")
    @JsonIgnore
    public boolean isEndDateValid() {
        return endDate.isAfter(startDate);
    }
}
