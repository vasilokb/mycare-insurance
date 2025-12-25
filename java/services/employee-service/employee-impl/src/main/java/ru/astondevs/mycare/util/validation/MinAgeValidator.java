package ru.astondevs.mycare.util.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.astondevs.mycare.util.annotation.MinAge;

/**
 * Класс для валидации возраста сотрудника компании. Inclusive - флаг, включающий день рождения в
 * возраст или нет.
 */

@Component
public class MinAgeValidator implements ConstraintValidator<MinAge, LocalDate> {

    private final Clock clock;
    private int min;

    @Autowired
    public MinAgeValidator(@Autowired(required = false) Clock clock) {
        this.clock = (clock != null) ? clock : Clock.systemDefaultZone();
    }

    @Override
    public void initialize(MinAge ann) {
        this.min = ann.value();
    }

    @Override
    public boolean isValid(LocalDate birthDate, ConstraintValidatorContext ctx) {
        if (birthDate == null) {
            return true;
        }
        LocalDate today = LocalDate.now(clock);
        return !birthDate.isAfter(today.minusYears(min));
    }
}
