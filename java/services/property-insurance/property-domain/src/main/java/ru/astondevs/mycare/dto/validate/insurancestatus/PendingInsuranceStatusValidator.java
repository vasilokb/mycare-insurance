package ru.astondevs.mycare.dto.validate.insurancestatus;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ru.astondevs.mycare.model.enums.InsuranceStatus;

/**
 * Валидатор для проверки, что статус страхового полиса имеет значение {@code PENDING}.
 *
 * @author Aleksandr Bratchin
 */
public class PendingInsuranceStatusValidator implements
    ConstraintValidator<PendingInsuranceStatus, InsuranceStatus> {

    @Override
    public boolean isValid(InsuranceStatus insuranceStatus, ConstraintValidatorContext context) {
        return insuranceStatus == InsuranceStatus.PENDING;
    }
}
