package ru.astondevs.mycare.dto

import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.enums.Geography
import ru.astondevs.mycare.model.enums.Program
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class IndividualHouseProcedureDto(
    @field:NotNull val individualId: UUID?,

    @field:NotNull val country: String?,

    @field:NotNull val region: String?,

    @field:NotNull val district: String?,

    @field:NotNull val city: String?,

    @field:NotNull val street: String?,

    @field:NotNull val houseNumber: String?,

    @field:NotNull val buildNumber: String?,

    @field:NotNull val cost: BigDecimal?,

    @field:NotNull val startDate: LocalDate?,

    @field:NotNull val endDate: LocalDate?,

    @field:NotNull val sumInsured: BigDecimal?,

    @field:NotNull val paymentSum: BigDecimal?,

    @field:NotNull val property: Property?,

    @field:NotNull val yearBuildHouse: Int,

    @NotNull val geography: Geography?,

    @NotNull val program: Program?

)