package ru.astondevs.mycare.dto.response.listOfPoliciesOfAnIndividualDto

import com.fasterxml.jackson.annotation.JsonProperty
import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.model.enums.PaymentStatus
import java.time.LocalDate
import java.util.UUID

/**
 * Dto для получение списка полисов по id пользователя (agreement)
 *
 * @author Ruslan Radevich
 */
data class PropertyAgreementResponseDto(
    @field:Schema(
        description = "Идентификатор страхового полиса",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    )
    var propertyAgreementId: UUID? = null,

    @field:Schema(
        description = "Идентификатор страхового договора",
        example = "3857c1b5-17f8-4721-9156-3bd5f523155f"
    )
    var propertyInsuranceId: UUID? = null,

    @field:Schema(
        description = "Номер страхования",
        example = "prop-000123456"
    )
    var agreementNumber: String? = null,

    @field:Schema(
        description = "Дата полиса страхования",
        example = "2025-04-18"
    )
    var date: LocalDate? = null,

    @field:Schema(
        description = "Является ли договор действующим",
        example = "true"
    )
    @JsonProperty("isActive")
    var isActive: Boolean? = null,

    @field:Schema(
        description = "Статус оплаты полиса",
        example = "PAID"
    )
    var paymentStatus: PaymentStatus? = null,

    var addressResponseDto: AddressResponseDto? = null,

    var propertyInsuranceResponseDto: PropertyInsuranceResponseDto? = null,

    var propertyResponseDto: PropertyResponseDto? = null

)
