package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Builder;
import ru.astondevs.mycare.model.enums.PaymentStatus;

/**
 * Dto для получение списка полисов по id пользователя (agreement)
 *
 * @author Ruslan Radevich
 */

@Builder
public record PropertyAgreementResponseDto(

    @Schema(description = "Идентификатор страхового полиса",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    UUID propertyAgreementId,

    @Schema(description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f")
    UUID propertyInsuranceId,

    @Schema(description = "Номер страхования", example = "prop-000123456")
    String agreementNumber,

    @Schema(description = "Дата полиса страхования", example = "2025-04-18")
    LocalDate date,

    @Schema(description = "Является ли договор действующим", example = "true")
    boolean isActive,

    @Schema(description = "Статус оплаты полиса", example = "PAID")
    PaymentStatus paymentStatus,

    AddressResponseDto addressResponseDto,

    PropertyInsuranceResponseDto propertyInsuranceResponseDto,

    PropertyResponseDto propertyResponseDto

) {

}
