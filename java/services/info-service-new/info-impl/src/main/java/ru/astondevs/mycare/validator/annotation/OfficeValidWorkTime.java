package ru.astondevs.mycare.validator.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ru.astondevs.mycare.validator.OfficeWorkTimeValidator;

@Documented
@Constraint(validatedBy = OfficeWorkTimeValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface OfficeValidWorkTime {
    String message() default "Обеденный перерыв должен находится в пределах рабочего дня";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
