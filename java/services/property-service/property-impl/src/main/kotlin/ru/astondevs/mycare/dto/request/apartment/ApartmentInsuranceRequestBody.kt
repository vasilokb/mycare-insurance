package ru.astondevs.mycare.dto.request.apartment

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotNull
import java.util.*

/**
 * Запрос на оформление страхования квартиры
 *
 *
 * Этот класс представляет собой запрос, содержащий данные, необходимые для оформления страхования квартиры
 * Он включает информацию о адресе квартиры, параметры квартиры и параметры страхования
 */
data class ApartmentInsuranceRequestBody (
    /**
     * id физ лица оформляющего страхование квартиры
     */
    @Schema(description = "id физ лица")
    @field:NotNull
    val individualId: UUID,

    /**
     * Адрес квартиры
     *
     *
     * Содержит данные о местоположении квартиры, такие как улица, номер дома и другие детали
     */
    @Schema(description = "Адрес квартиры")
    @field:NotNull
    @field:Valid
    val address: ApartmentAddressRequest,

    /**
     * Параметры квартиры
     *
     *
     * Содержит информацию о характеристиках квартиры, таких как площадь, тип отделки и другие параметры
     */
    @Schema(description = "Параметры квартиры")
    @field:NotNull
    @field:Valid
    val apartmentParameters: ApartmentPropertyRequest,

    /**
     * Параметры страхования
     *
     *
     * Содержит данные о страховании квартиры, такие как сумма страхования, условия и другие параметры страхования
     */
    @Schema(description = "Параметры страхования")
    @field:NotNull
    @field:Valid
    val propertyInsurance: ApartmentPropertyInsuranceRequest,
)
