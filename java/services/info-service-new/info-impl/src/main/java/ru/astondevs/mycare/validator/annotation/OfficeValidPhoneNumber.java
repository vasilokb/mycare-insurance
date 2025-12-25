package ru.astondevs.mycare.validator.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ru.astondevs.mycare.validator.OfficePhoneNumberValidator;

@Documented
@Constraint(validatedBy = OfficePhoneNumberValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface OfficeValidPhoneNumber {
    String message() default "Некорректный формат номера телефона";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
