package ru.astondevs.mycare.dto.response

import io.swagger.v3.oas.annotations.media.Schema
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PropertyType
import ru.astondevs.mycare.model.enums.WallMaterial
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * DTO для заявок на страхование имущества ФЛ при запросе по id пользователя и типу недвижимости.
 *
 * @author Evgeniy Rusakov
 */
data class PropertyTypeInsuranceDto(
    @Schema(
        description = "Страна",
        example = "Россия"
    ) 
    var country: String? = null,

    @Schema(
        description = "Область",
        example = "Московская область"
    ) 
    var region: String? = null,

    @Schema(
        description = "Район",
        example = "Восточный"
    ) 
    var district: String? = null,

    @Schema(
        description = "Город",
        example = "Москва"
    ) 
    var city: String? = null,

    @Schema(
        description = "Улица",
        example = "Восточная"
    ) 
    var street: String? = null,

    @Schema(
        description = "Номер дома",
        example = "100"
    ) 
    var houseNumber: String? = null,

    @Schema(
        description = "Номер корпуса",
        example = "1"
    ) 
    var buildNumber: String? = null,

    @Schema(
        description = "Номер квартиры",
        example = "120"
    ) 
    var apartmentNumber: String? = null,

    @Schema(
        description = "Год постройки объекта недвижимости",
        example = "1980"
    ) 
    var yearBuild: Int? = null,

    @Schema(
        description = "Материал из которого преимущественно стостоит объект недвижимости",
        example = "WOODEN"
    ) 
    var wallMaterial: WallMaterial? = null,

    @Schema(
        description = "Тип недвижимости",
        example = "APARTMENT_PROPERTY"
    ) 
    var propertyType: PropertyType? = null,

    @Schema(description = "Стоимость полиса", example = "20000") 
    var cost: BigDecimal? = null,

    @Schema(
        description = "Дата и время подачи завки",
        example = "2025-02-21 07:31:49.960808"
    ) 
    var creationDate: LocalDateTime? = null,

    @Schema(
        description = "Дата начала действия полиса",
        example = "2025-05-15"
    ) 
    var startDate: LocalDate? = null,

    @Schema(
        description = "Дата окончания действия полиса",
        example = "2025-12-15"
    ) 
    var endDate: LocalDate? = null,

    @Schema(
        description = "Статус заявления на полис",
        example = "REJECTED"
    ) 
    var insuranceStatus: InsuranceStatus? = null,

    @Schema(description = "Страховая сумма", example = "1200000.00") 
    var sumInsured: BigDecimal? = null,

    @Schema(
        description = "Периодичность платежей по полису",
        example = "ONCE_IN_MONTH"
    ) 
    var paymentFrequency: PaymentFrequency? = null
) 