package ru.astondevs.mycare.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import ru.astondevs.mycare.model.enums.InsuranceStatus;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentFrequency;

/**
 * AuSr 1 - Отправка заявки на оформление полиса автострахования
 * <p>
 * Этот класс представляет собой запрос, содержащий данные, необходимые для создания заявки на
 * оформление страхования авто. Он включает информацию о заявлении на страхование
 *
 * @author Victor Vityushov
 */
public record AutoInsuranceToCreateDto(

    @NotNull(message = "Поле individualId не может быть null")
    @Schema(description = "Id пользователя", type = "string",
        example = "e02ac31a-041e-4047-85ca-22c468a723fc")
    UUID individualId,

    @NotNull(message = "Поле insuranceStatus не может быть null")
    @Schema(description = "Статус заявления на полис", type = "string", example = "PENDING")
    InsuranceStatus insuranceStatus,

    @NotNull(message = "Поле sumInsured не может быть null")
    @Schema(description = "Сумма страхового покрытия", example = "1234567.89")
    BigDecimal sumInsured,

    @NotNull(message = "Поле cost не может быть null")
    @Schema(description = "Стоимость полиса (цена, за которую страхователь приобретает полис)",
        example = "12345.67")
    BigDecimal cost,

    @NotNull(message = "Поле insuranceType не может быть null")
    @Schema(description = "Тип страхования", example = "OSAGO")
    InsuranceType insuranceType,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @NotNull(message = "Поле startDate не может быть null")
    @Schema(description = "Дата начала действия полиса", type = "string", example = "15-03-2024")
    LocalDate startDate,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @NotNull(message = "Поле endDate не может быть null")
    @Schema(description = "Дата окончания действия полиса", type = "string", example = "14-03-2025")
    LocalDate endDate,

    @NotNull(message = "Поле paymentFrequency не может быть null")
    @Schema(description = "Периодичность  платежей по полису", example = "ONCE_IN_TWELVE_MONTHS")
    PaymentFrequency paymentFrequency,

    @NotNull(message = "Поле paymentSum не может быть null")
    @Schema(description = "Сумма платежа", example = "98765.43")
    BigDecimal paymentSum
) {

}
