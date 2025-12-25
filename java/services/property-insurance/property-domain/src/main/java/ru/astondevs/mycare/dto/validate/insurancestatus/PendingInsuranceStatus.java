package ru.astondevs.mycare.dto.validate.insurancestatus;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Аннотация для валидации статуса заявки на страхование.
 * <p>
 * Аннотация используется для проверки того, что статус страхового полиса при создании или изменении
 * всегда имеет статус "PENDING".
 *
 * @author Aleksandr Bratchin
 */
@Constraint(validatedBy = PendingInsuranceStatusValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface PendingInsuranceStatus {

    String message() default "Cтатус заявки на страхование должен быть PENDING";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
