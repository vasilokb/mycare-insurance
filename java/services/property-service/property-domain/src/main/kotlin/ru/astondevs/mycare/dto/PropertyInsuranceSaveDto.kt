package ru.astondevs.mycare.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import ru.astondevs.mycare.dto.validate.insurancestatus.PendingInsuranceStatus
import ru.astondevs.mycare.model.enums.InsuranceStatus
import ru.astondevs.mycare.model.enums.PaymentFrequency
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID
import ru.astondevs.mycare.model.entity.PropertyInsurance

/**
 * DTO для сохранения [PropertyInsurance]
 *
 * @author Vladislav Averin
 */
data class PropertyInsuranceSaveDto(
    /**
     * Идентификатор типа страхуемого имущества.
     */
    @field:NotNull val propertyTypeId: UUID?,
    /**
     * Идентификатор страхуемого имущества.
     */

    @field:NotNull val propertyId: UUID?,
    /**
     * Идентификатор владельца страхуемой недвижимости.
     */

    @field:NotNull val individualId: UUID?,
    /**
     * Идентификатор адреса страхуемой недвижимости.
     */

    @field:NotNull val adressId: UUID?,
    /**
     * Идентификатор родительской страховки (если есть).
     */

    @field:NotNull val parentInsuranceId: UUID?,
    /**
     * Стоимость страховки.
     */

    @field:NotNull(message = "Стоимость страховки не может быть пустой")
    val cost: BigDecimal?,
    /**
     * Дата начала действия полиса.
     */

    @field:NotNull(message = "Дата начала действия полиса не может быть пустой")
    val startDate: LocalDate?,
    /**
     * Дата окончания действия полиса.
     */

    @field:NotNull(message = "Дата окончания действия полиса не может быть пустой")
    val endDate: LocalDate?,
    /**
     * Страховая сумма (выплата при наступлении страхового случая).
     */

    @field:NotNull val sumInsured: BigDecimal?,
    /**
     * Сумма платежа за страховой полис.
     */

    @field:NotNull(message = "Поле paymentSum не может быть пустым")
    val paymentSum: BigDecimal?,
    /**
     * Документы (URL или путь к документу, загруженному пользователем).
     */

    @field:NotBlank val documents: String?,
    /**
     * Статус страхового полиса.
     */

    @field:PendingInsuranceStatus val insuranceStatus: InsuranceStatus?,
    /**
     * Периодичность платежей.
     */

    @field:NotNull(message = "Поле paymentFrequency не может быть пустым")
    val paymentFrequency: PaymentFrequency?
)
