package ru.astondevs.mycare.util.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDate;

/**
 * Валидатор для аннотации {@link NotBeforeYear}.
 * <p>
 * Проверяет, что значение {@link LocalDate} не раньше заданного года.
 * Используется для ограничения нижней границы допустимой даты.
 * </p>
 *
 * <p><b>Пример использования:</b></p>
 * <pre>
 * {@code
 * @NotBeforeYear(year = 1900, message = "Дата не может быть раньше 1900 года")
 * private LocalDate issueDate;
 * }
 * </pre>
 *
 * <p>
 * Особенности:
 * <ul>
 *   <li>Если значение {@code null}, валидация пропускается (null проверяется отдельно через {@code @NotNull}).</li>
 *   <li>Дата считается валидной, если она не раньше 1 января указанного года.</li>
 * </ul>
 * </p>
 */
public class NotBeforeYearValidator implements ConstraintValidator<NotBeforeYear, LocalDate> {

    /** Год, ранее которого дата считается недопустимой. */
    private int year;

    /**
     * Инициализация валидатора.
     * Сохраняет значение параметра {@code year}, указанного в аннотации {@link NotBeforeYear}.
     *
     * @param constraintAnnotation экземпляр аннотации {@link NotBeforeYear}
     */
    @Override
    public void initialize(NotBeforeYear constraintAnnotation) {
        this.year = constraintAnnotation.year();
    }

    /**
     * Проверяет, что дата не раньше указанного года.
     *
     * @param value   значение поля, аннотированного {@link NotBeforeYear}
     * @param context контекст валидации
     * @return {@code true}, если дата равна или позже 1 января указанного года,
     *         либо {@code value == null}
     */
    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        if (value == null) {
            // null-значение не проверяется — для этого используется @NotNull
            return true;
        }
        return !value.isBefore(LocalDate.of(year, 1, 1));
    }
}
