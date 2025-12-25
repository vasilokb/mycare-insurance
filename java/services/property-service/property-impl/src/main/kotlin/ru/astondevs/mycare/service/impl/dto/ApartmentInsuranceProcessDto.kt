package ru.astondevs.mycare.service.impl.dto

import ru.astondevs.mycare.dto.AddressDto
import ru.astondevs.mycare.dto.ApartmentPropertyDto
import ru.astondevs.mycare.dto.PropertyInsuranceDto
import java.util.*

/**
 * DTO для процесса оформления страхования квартиры
 *
 *
 * Этот класс представляет данные, которые используются для оформления страхования квартиры, включая информацию о собственнике,
 * адресе, квартире и страховании имущества
 *
 */
data class ApartmentInsuranceProcessDto (
    /**
     * Уникальный идентификатор страхования.
     */
    var individualId: UUID? = null,

    /**
     * Информация об адресе квартиры.
     */
    var address: AddressDto? = null,

    /**
     * Информация о квартире.
     */
    var apartmentParameters: ApartmentPropertyDto? = null,

    /**
     * Информация о страховании имущества.
     */
    var propertyInsurance: PropertyInsuranceDto? = null,
)
