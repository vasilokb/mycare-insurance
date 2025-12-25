package ru.astondevs.mycare.dto.request.commercial

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import ru.astondevs.mycare.model.enums.PropertyType
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class CommercialInsuranceRenewRequestBody (
    @Schema(description = "Id страхуемого имущества.")
    @field:NotNull(message = "Поле propertyId не может быть null.")
    var property: Property? = null,

    @Schema(description = "Идентификационный номер продленной заявки.")
    @field:NotNull(message = "Поле parentInsuranceId не может быть null.")
    var parentInsuranceId: UUID? = null,

    @Schema(description = "Id типа страхуемого имущества.")
    @field:NotNull(message = "Поле propertyTypeId не может быть null.")
    var propertyTypeId: UUID? = null,

    @Schema(description = "company_id из user_service (юр. лицо).")
    @field:NotNull(message = "Поле companyId не может быть null.")
    var companyId: UUID? = null,

    @Schema(description = "Id адреса.")
    @field:NotNull(message = "Поле addressId не может быть null.")
    var addressId: UUID? = null,

    @Schema(description = "Стоимость полиса (цена, за которую страхователь приобретает полис).")
    @field:NotNull(message = "Поле cost не может быть null.")
    var cost: BigDecimal? = null,

    @Schema(description = "Площадь здания.")
    @field:NotNull(message = "Поле square не может быть null.")
    var square: BigDecimal? = null,

    @Schema(description = "Страховая сумма для движимого имущества.")
    @field:NotNull(message = "Поле costChattel не может быть null.")
    var costChattel: BigDecimal? = null,

    @Schema(description = "Страховая сумма.")
    @field:NotNull(message = "Поле sumInsured не может быть null.")
    var sumInsured: BigDecimal? = null,

    @Schema(description = "Сумма платежа.")
    @field:NotNull(message = "Поле paymentSum не может быть null.")
    var paymentSum: BigDecimal? = null,

    @Schema(description = "Тип коммерческой недвижимости.")
    @field:NotNull(message = "Поле propertyType не может быть null.")
    var propertyType: PropertyType? = null,

    @Schema(description = "статус заявления на полис.")
    @field:NotNull(message = "Поле insuranceStatus не может быть null.")
    var insuranceStatus: InsuranceStatus? = null,

    @Schema(description = "Периодичность  платежей по полису.")
    @field:NotNull(message = "Поле paymentFrequency не может быть null.")
    var paymentFrequency: PaymentFrequency? = null,

    @Schema(description = "Дата начала действия полиса.")
    @field:NotNull(message = "Поле startDate не может быть null.")
    var startDate: LocalDate? = null,

    @Schema(description = "Дата окончания действия полиса.")
    @field:NotNull(message = "Поле endDate не может быть null.")
    var endDate: LocalDate? = null,

    @Schema(description = "Движимое имущество.")
    @field:NotNull(message = "Поле isChattel не может быть null.")
    var isChattel: Boolean? = null,

    @Schema(description = "Отметка, является ли заявление удаленным пользователем.")
    @field:NotNull(message = "Поле isDeleted не может быть null.")
    var isDeleted: Boolean? = null
)