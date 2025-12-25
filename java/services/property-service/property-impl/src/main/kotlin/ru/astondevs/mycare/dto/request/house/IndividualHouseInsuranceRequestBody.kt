package ru.astondevs.mycare.dto.request.house

import io.swagger.v3.oas.annotations.media.Schema
import java.util.*

/**
 * Запрос на оформление страхования дома
 *
 *
 * Этот класс представляет собой запрос, содержащий данные, необходимые для оформления
 * страхования дома
 * Он включает информацию о адресе дома, параметры дома и параметры страхования
 */

data class IndividualHouseInsuranceRequestBody (
    /**
     * id физ лица оформляющего страхование квартиры
     */
    @Schema(description = "id физ лица")
    val individualId: UUID? = null,

    /**
     * Адрес дома
     *
     *
     * Содержит данные о местоположении дома, такие как улица, номер и другие детали
     */
    @Schema(description = "Адрес дома")
    val address: IndividualHouseAddressRequest? = null,

    /**
     * Параметры дома
     *
     *
     * Содержит информацию о характеристиках дома, таких как площадь, тип отделки и другие
     * параметры
     */
    @Schema(description = "Параметры квартиры")
    val houseProperty: IndividualHousePropertyRequest? = null,

    /**
     * Параметры страхования
     *
     *
     * Содержит данные о страховании дома, такие как сумма страхования, условия и другие
     * параметры страхования
     */
    @Schema(description = "Параметры страхования")
    val propertyInsurance: IndividualHousePropertyInsuranceRequest? = null,
)
