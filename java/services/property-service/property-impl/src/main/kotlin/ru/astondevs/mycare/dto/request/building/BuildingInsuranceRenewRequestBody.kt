package ru.astondevs.mycare.dto.request.building

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.util.*

data class BuildingInsuranceRenewRequestBody (
    @Schema(description = "Id страхуемого имущества.")
    @field:NotNull(message = "Поле propertyId не может быть null.")
    var property: Property? = null,

    @Schema(description = "Id типа страхуемого имущества.")
    @field:NotNull(message = "Поле propertyTypeId не может быть null.")
    val propertyTypeId: UUID? = null,

    @Schema(description = "company_id из user_service (юр. лицо).")
    @field:NotNull(message = "Поле companyId не может быть null.")
    val companyId: UUID? = null,

    @Schema(description = "Id адреса.")
    @field:NotNull(message = "Поле addressId не может быть null.")
    var addressId: UUID? = null,

    @Schema(description = "Год постройки здания.")
    @field:NotNull(message = "Поле yearBuildBuilding не может быть null.")
    val yearBuildBuilding: Int? = null,

    @Schema(description = "Стоимость полиса (цена, за которую страхователь приобретает полис).")
    @field:NotNull(message = "Поле cost не может быть null.")
    val cost: BigDecimal? = null,

    @Schema(description = "Площадь здания.")
    @field:NotNull(message = "Поле square не может быть null.")
    val square: BigDecimal? = null,

    @Schema(description = "Сумма платежа.")
    @field:NotNull(message = "Поле paymentSum не может быть null.")
    val paymentSum: BigDecimal? = null,

    @Schema(description = "Периодичность  платежей по полису.")
    @field:NotNull(message = "Поле paymentFrequency не может быть null.")
    val paymentFrequency: PaymentFrequency? = null,

    @Schema(description = "статус заявления на полис.")
    @field:NotNull(message = "Поле insuranceStatus не может быть null.")
    val insuranceStatus: InsuranceStatus? = null,

    @Schema(description = "Дата начала действия полиса.")
    @field:NotNull(message = "Поле startDate не может быть null.")
    val startDate: LocalDate? = null,

    @Schema(description = "Дата окончания действия полиса.")
    @field:NotNull(message = "Поле endDate не может быть null.")
    val endDate: LocalDate? = null,

    @Schema(description = "Отметка, является ли заявление удаленным пользователем.")
    @field:NotNull(message = "Поле isDeleted не может быть null.")
    val isDeleted: Boolean? = null
)