package ru.astondevs.mycare.util.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = NotBeforeYearValidator.class)
@Documented
public @interface NotBeforeYear {
    String message() default "Дата не может быть раньше {year} года";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    int year();
}
