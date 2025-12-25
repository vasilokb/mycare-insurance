package ru.astondevs.mycare.dto.validate.insurancestatus

import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext
import ru.astondevs.mycare.model.enums.InsuranceStatus

/**
 * Валидатор для проверки, что статус страхового полиса имеет значение `PENDING`.
 *
 * @author Vladislav Averin
 */
class PendingInsuranceStatusValidator :
    ConstraintValidator<PendingInsuranceStatus?, InsuranceStatus?> {
    override fun isValid(
        insuranceStatus: InsuranceStatus?,
        context: ConstraintValidatorContext?
    ): Boolean {
        return insuranceStatus == InsuranceStatus.PENDING
    }
}
