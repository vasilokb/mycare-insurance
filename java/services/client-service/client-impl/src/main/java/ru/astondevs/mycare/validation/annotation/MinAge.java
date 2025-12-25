package ru.astondevs.mycare.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ru.astondevs.mycare.validation.validator.MinAgeValidator;

@Target({ ElementType.FIELD,
    ElementType.PARAMETER,
    ElementType.TYPE_USE,
    ElementType.RECORD_COMPONENT })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = MinAgeValidator.class)
public @interface MinAge {
    int value();
    boolean inclusive() default true;
    String message() default "Возраст должен быть не менее {value} лет";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}