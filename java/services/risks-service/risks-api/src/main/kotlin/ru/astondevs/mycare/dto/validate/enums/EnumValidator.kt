package ru.astondevs.mycare.dto.validate.enums

import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

/**
 * Валидатор для проверки, что значение Enum является допустимым в рамках заданного множества значений.
 * Используется для аннотации полей Enum с помощью аннотации [ValidEnum].
 */
open class EnumValidator : ConstraintValidator<ValidEnum, String> {

    private lateinit var acceptedValues: Set<String>

    override fun initialize(annotation: ValidEnum) {
        acceptedValues = annotation.enumClass.java.enumConstants.map { it.name }.toSet()
    }

    /**
     * Проверяет, является ли переданное значение Enum допустимым.
     * Возвращает `true`, если значение является `null` или содержится в списке допустимых значений.
     *
     * @param value Значение Enum для проверки.
     * @param context Контекст валидатора (необязательно).
     * @return `true`, если значение допустимо, иначе `false`.
     */
    override fun isValid(value: String?, context: ConstraintValidatorContext?): Boolean {
        return value == null || acceptedValues.contains(value)
    }
}
