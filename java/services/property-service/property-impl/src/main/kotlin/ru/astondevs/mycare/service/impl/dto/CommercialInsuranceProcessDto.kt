package ru.astondevs.mycare.service.impl.dto

import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PropertyType
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class CommercialInsuranceProcessDto(
    var propertyInsuranceId: UUID?,

    var propertyId: UUID?,

    var propertyTypeId: UUID?,

    var companyId: UUID?,

    var addressId: UUID?,

    var square: BigDecimal?,

    var paymentSum: BigDecimal?,

    var sumInsured: BigDecimal?,

    var cost: BigDecimal?,

    var costChattel: BigDecimal?,

    var propertyType: PropertyType?,

    var insuranceStatus: InsuranceStatus?,

    var paymentFrequency: PaymentFrequency?,

    var startDate: LocalDate?,

    var endDate: LocalDate?,

    var isDeleted: Boolean?,

    var isChattel: Boolean?,
)