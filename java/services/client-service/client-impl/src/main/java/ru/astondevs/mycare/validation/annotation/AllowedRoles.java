package ru.astondevs.mycare.validation.annotation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.validation.validator.AllowedRolesValidator;


/** Создание кастомной аннотации валидации для огранниченного выбора ролей,
 * при регистрации сотрудника компании
 * author Igor Borzenkov
 */


@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AllowedRolesValidator.class)
public @interface AllowedRoles {
    ClientType[] value();
    String message() default "Доступные роли только EMPLOYEE и MODERATOR";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
