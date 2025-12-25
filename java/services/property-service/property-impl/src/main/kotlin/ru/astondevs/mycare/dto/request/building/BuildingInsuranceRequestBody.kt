package ru.astondevs.mycare.dto.request.building

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

/**
 * Запрос на оформление страхования предприятий (здание)
 *
 *
 * Этот класс представляет собой запрос содержащий данные необходимые для оформления
 * страхования предприятия (здания) Он включает информацию о адресе предприятия (здания), параметры
 * предприятия (здания) и параметры страхования
 */

data class BuildingInsuranceRequestBody (
    @Schema(description = "id страхуемого имущества")
    @field:NotNull(message = "Поле propertyId не может быть null")
    val propertyId: Property?,

    @Schema(description = "id типа страхуемого имущества")
    @field:NotNull(message = "Поле propertyTypeId не может быть null")
    val propertyTypeId: UUID?,

    @Schema(description = "id юридического лица")
    @field:NotNull(message = "Поле companyId не может быть null")
    val companyId: UUID?,

    @Schema(description = "id адреса")
    @field:NotNull(message = "Поле addressId не может быть null")
    val addressId: UUID?,

    @Schema(description = "год постройки здания")
    @field:NotNull(message = "Поле yearBuildBuilding не может быть null")
    val yearBuildBuilding: Int?,

    @Schema(description = "площадь здания")
    @field:NotNull(message = "Поле square не может быть null")
    val square: BigDecimal?,

    @Schema(description = "сумма платежа (в зависимости от выбранной периодичности платежа)")
    @field:NotNull(message = "Поле square не может быть null")
    val paymentSum: BigDecimal?,

    @Schema(description = "страховая сумма")
    @field:NotNull(message = "Поле sumInsured не может быть null")
    val sumInsured: BigDecimal?,

    @Schema(description = "Стоимость страховки")
    @field:NotNull(message = "Стоимость страховки не может быть пустой")
    val cost: BigDecimal?,

    @Schema(description = "Статус страховки")
    @field:NotNull(message = "Поле InsuranceStatus не может быть пустым")
    val insuranceStatus: InsuranceStatus?,

    @Schema(description = "Периодичность платежей по полису")
    @field:NotNull(message = "Поле paymentFrequency не может быть пустым")
    val paymentFrequency: PaymentFrequency?,

    @Schema(description = "Дата начала действия полиса")
    @field:NotNull(message = "Дата начала действия полиса не может быть пустой")
    val startDate: LocalDate?,

    @Schema(description = "Дата окончания действия полиса")
    @field:NotNull(message = "Дата окончания действия полиса не может быть пустой")
    val endDate: LocalDate?,

    @Schema(description = "Отметка удалена ли заявка на страхование пользователем")
    @field:NotNull(message = "Поле isDeleted не может быть null")
    val isDeleted: Boolean?
)