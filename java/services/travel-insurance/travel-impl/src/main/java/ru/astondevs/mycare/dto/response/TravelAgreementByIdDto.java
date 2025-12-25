package ru.astondevs.mycare.dto.response;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.InsuranceType;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * DTO для предоставления списка всех полисов, оформленных в travel-service по Id пользователя
 *
 * @author Igor Borzenkov
 */
@Builder
public record TravelAgreementByIdDto(
    @NotNull(message = "Поле agreementId не может быть пустым")
    @Schema(description = "id полиса страхования")
    UUID travelAgreementId,

    @NotNull(message = "Заявление на страхование не может быть пустым")
    @Schema(description = "Заявление на страхование, связанное с полисом")
    UUID travelInsuranceId,

    @NotNull(message = "Дата полиса не может быть пустой")
    @Schema(description = "Дата полиса страхования")
    LocalDate date,

    @NotNull(message = "Поле isActive не может быть пустым")
    @Schema(description = "Является ли полис действующим")
    Boolean isActive,

    @NotNull(message = "Поле paymentStatus не может быть пустым")
    @Schema(description = "Статус оплаты полиса")
    PaymentStatus paymentStatus,

    @NotBlank(message = "Поле agreementNumber не может быть пустым")
    @Schema(description = "Номер договора страхования")
    String agreementNumber,

    @NotNull(message = "Дата начала действия полиса не может быть пустой")
    @Schema(description = "Дата начала действия полиса")
    LocalDate startDate,

    @NotNull(message = "Дата окончания действия полиса не может быть пустой")
    @Schema(description = "Дата окончания действия полиса")
    LocalDate endDate,

    @NotNull(message = "Поле travelProgramType не может быть пустым")
    @Schema(description = "Тип программы страхования")
    InsuranceType travelProgramType
) {

}
