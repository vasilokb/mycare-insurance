package ru.astondevs.mycare.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * Dto для отображения подробной информации о договоре автострахования
 *
 * @author Evgeniy Rusakov
 */
@Builder
public record AutoAgreementInfoResponseDto(

    @Schema(description = "Является ли договор действующим", example = "true")
    Boolean isActive,

    @Schema(description = "Статус оплаты", example = "Оплачено")
    PaymentStatus paymentStatus,

    @Schema(description = "Номер договора страхования", example = "AUT-125030004")
    String agreementNumber,

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Schema(description = "Дата создания договора (=полиса)", example = "2025-03-31")
    LocalDate date,

    @Schema(description = "Информация о заявление на страхование")
    AutoInsuranceDto autoInsuranceDto) {

    @Builder
    public record AutoInsuranceDto(

        @Schema(description = "Id заявления", example = "351aa49c-81bc-43c3-b829-1753c1cf7c4c")
        UUID autoInsuranceId) {

    }
}

