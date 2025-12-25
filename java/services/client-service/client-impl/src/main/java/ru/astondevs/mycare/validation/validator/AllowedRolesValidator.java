package ru.astondevs.mycare.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;

import org.springframework.stereotype.Component;
import ru.astondevs.mycare.model.enums.ClientType;
import ru.astondevs.mycare.validation.annotation.AllowedRoles;

/**
 * Реализация кастомной валидации для ограниченного выбора ролей из перечисления UserType, при
 * регистрации сотрудника компании author Igor Borzenkov
 */
@Component
public class AllowedRolesValidator implements ConstraintValidator<AllowedRoles, ClientType> {
	
	private Set<ClientType> allowedRoles;
	
	@Override
	public void initialize(AllowedRoles constraintAnnotation) {
		allowedRoles = Set.of(constraintAnnotation.value());
	}
	
	@Override
	public boolean isValid(ClientType value, ConstraintValidatorContext context) {
		return value == null || allowedRoles.contains(value);
	}
}
