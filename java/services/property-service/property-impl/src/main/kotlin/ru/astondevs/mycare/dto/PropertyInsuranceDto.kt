package ru.astondevs.mycare.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.model.entity.Address
import ru.astondevs.mycare.model.entity.Property
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import ru.astondevs.mycare.model.entity.PropertyInsurance

/**
 * DTO для [PropertyInsurance]
 *
 * @author Vladislav Averin
 */
@Schema(description = "Сущность страховки для недвижимости")
data class PropertyInsuranceDto(
    @Schema(description = "Уникальный id страховки")
    @field:NotNull(message = "UUID propertyInsuranceId не может быть пустым")
    val propertyInsuranceId: UUID? = null,

    @Schema(description = "Уникальный id физ.лица")
    @field:NotNull(message = "UUID физ.лица не может быть пустым")
    val individualId: UUID? = null,

    @Schema(description = "Адрес")
    @field:NotNull(message = "Адрес не может быть пустым")
    val address: Address? = null,

    @Schema(description = "Стоимость страховки")
    @field:NotNull(message = "Стоимость страховки не может быть пустой")
    val cost: BigDecimal? = null,

    @Schema(description = "Дата и время подачи заявления")
    @field:NotNull(message = "Дата создания записи не может быть пустой")
    val creationDate: LocalDateTime? = null,

    @Schema(description = "Дата начала действия полиса")
    @field:NotNull(message = "Дата начала действия полиса не может быть пустой")
    val startDate: LocalDate? = null,

    @Schema(description = "Дата окончания действия полиса")
    @field:NotNull(message = "Дата окончания действия полиса не может быть пустой")
    val endDate: LocalDate? = null,

    @Schema(description = "Статус страховки")
    @field:NotNull(message = "Поле InsuranceStatus не может быть пустым")
    val insuranceStatus: InsuranceStatus? = null,

    @Schema(description = "id продленной заявки")
    @field:NotNull(message = "UUID продленной заявки не может быть пустым")
    val parentInsuranceId: UUID? = null,

    @Schema(description = "Письмо с причинами отказа")
    val rejectionReport: String? = null,

    @Schema(description = "Дата отклонения заявки Пользователя Сотрудником СК")
    val rejectionDate: LocalDate? = null,

    @Schema(description = "Страховая сумма")
    val sumInsured: BigDecimal? = null,

    @Schema(description = "Периодичность платежей по полису")
    @field:NotNull(message = "Поле paymentFrequency не может быть пустым")
    val paymentFrequency: PaymentFrequency? = null,

    @Schema(description = "Сумма платежа")
    @field:NotNull(message = "Поле paymentSum не может быть пустым")
    val paymentSum: BigDecimal? = null,

    @Schema(description = "ID Юр. лица из User-Service")
    @field:NotNull(message = "Поле companyId не может быть пустым")
    val companyId: UUID? = null,

    @Schema(description = "ID страхуемого имущества")
    @field:NotNull(message = "Поле propertyId не может быть пустым")
    val propertyId: Property? = null,

    @Schema(description = "Страховка ли от кражи", example = "true")
    @field:NotNull(message = "Поле risksTheft не может быть пустым")
    val risksTheft: Boolean? = null,

    @Schema(description = "Страховка ли от пожара", example = "false")
    @field:NotNull(message = "Поле risksFire не может быть пустым")
    val risksFire: Boolean? = null,

    @Schema(description = "Страховка ли от затопления", example = "false")
    @field:NotNull(message = "Поле risksFlooding не может быть пустым")
    val risksFlooding: Boolean? = null,

    @Schema(description = "Страховка ли от стихийных бедствий", example = "true")
    @field:NotNull(message = "Поле risksDisasters не может быть пустым")
    val risksDisasters: Boolean? = null,

    @Schema(
        description = "URL документа или путь к документу, который был загружен пользователем.",
        example = "https://example.com/document.jpg"
    )
    @field:NotBlank(message = "Поле documents не может быть пустым")
    val documents: String? = null
)
