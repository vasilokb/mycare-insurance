package ru.astondevs.mycare.dto.validate.enums

import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

/**
 * Аннотация для проверки, что значение поля Enum является одним из допустимых значений
 * указанного перечисления. Применяется к полям, представляющим перечисления.
 */
@Target(AnnotationTarget.FIELD, AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [EnumValidator::class])
annotation class ValidEnum(

    val enumClass: KClass<out Enum<*>>,

    val message: String = "Значение должно быть одним из допустимых вариантов",

    val groups: Array<KClass<*>> = [],

    val payload: Array<KClass<out Payload>> = [],
)
