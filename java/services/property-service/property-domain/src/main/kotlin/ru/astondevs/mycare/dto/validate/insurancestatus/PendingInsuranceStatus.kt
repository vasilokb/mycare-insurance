package ru.astondevs.mycare.dto.validate.insurancestatus

import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

/**
 * Аннотация для валидации статуса заявки на страхование.
 *
 *
 * Аннотация используется для проверки того, что статус страхового полиса при создании или изменении
 * всегда имеет статус "PENDING".
 *
 * @author Vladislav Averin
 */
@Constraint(validatedBy = [PendingInsuranceStatusValidator::class])
@Target(AnnotationTarget.FIELD, AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
annotation class PendingInsuranceStatus(
    val message: String = "Cтатус заявки на страхование должен быть PENDING",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)
