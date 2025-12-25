package ru.astondevs.mycare.service.impl.dto

import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class BuildingInsuranceProcessDto (
    var propertyInsuranceId: UUID?,

    var propertyId: UUID?,

    var propertyTypeId: UUID?,

    var companyId: UUID?,

    var addressId: UUID?,

    var yearBuildBuilding: Int?,

    var square: BigDecimal?,

    var paymentSum: BigDecimal?,

    var sumInsured: BigDecimal?,

    var cost: BigDecimal?,

    var insuranceStatus: InsuranceStatus?,

    var paymentFrequency: PaymentFrequency?,

    var startDate: LocalDate?,

    var endDate: LocalDate?,

    var isDeleted: Boolean?,
)
