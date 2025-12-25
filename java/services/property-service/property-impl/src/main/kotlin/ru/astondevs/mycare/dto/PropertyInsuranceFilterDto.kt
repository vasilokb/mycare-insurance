package ru.astondevs.mycare.dto

import ru.astondevs.mycare.model.entity.Address
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

/**
 * DTO для фильтрации данных страховок недвижимости
 *
 * @author Vladislav Averin
 */
class PropertyInsuranceFilterDto (
    val propertyInsuranceId: UUID?,

    val startDate: LocalDate?,

    val endDate: LocalDate?,

    val address: Address?,

    val sumInsured: BigDecimal?
)
