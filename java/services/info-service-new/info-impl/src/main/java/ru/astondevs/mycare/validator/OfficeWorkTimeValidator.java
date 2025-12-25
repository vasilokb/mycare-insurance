package ru.astondevs.mycare.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalTime;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.validator.annotation.OfficeValidWorkTime;

public class OfficeWorkTimeValidator
    implements ConstraintValidator<OfficeValidWorkTime, OfficeCreationRequestDto> {

    @Override
    public boolean isValid(OfficeCreationRequestDto requestDto,
        ConstraintValidatorContext context) {
        return isWorkScheduleCorrect(
            requestDto.startTimeWeekday(), requestDto.endTimeWeekday(),
            requestDto.lunchStartWeekday(), requestDto.lunchEndWeekday(),
            context)
               && isWorkScheduleCorrect(
            requestDto.startTimeWeekend(), requestDto.endTimeWeekend(),
            requestDto.lunchStartWeekend(), requestDto.lunchEndWeekend(),
            context);
    }

    private boolean isWorkScheduleCorrect(LocalTime startWork, LocalTime endWork,
        LocalTime startLunch, LocalTime endLunch, ConstraintValidatorContext context) {
        boolean isValid = true;

        if (startWork == null && endWork == null) {
            if (startLunch != null || endLunch != null) {
                addConstraintViolation(context,
                    "Для указания времени обеденного перерыва"
                    + " необходимо корректно указать время рабочего дня");
                return false;
            }
                return true;
        }

        if (startWork == null ^ endWork == null) {
            addConstraintViolation(context,
                "Должны быть указаны и время начала и время конца рабочего дня");
            if (startLunch == null ^ endLunch == null) {
                addConstraintViolation(context,
                    "Должны быть указаны и время начала и время конца"
                    + " обеденного перерыва");
            }
            return false;
        }

        if (startWork.isAfter(endWork)) {
            addConstraintViolation(context,
                "Начало рабочего дня должно стоять до окончания");
            isValid = false;
        }

        if (startLunch != null && endLunch != null) {
            if (startLunch.isAfter(endLunch)) {
                addConstraintViolation(context,
                    "Начало обеденного перерыва должно стоять до окончания");
                isValid = false;
            }
            if (startLunch.isBefore(startWork) || endLunch.isAfter(endWork)) {
                addConstraintViolation(context,
                    "Обеденный перерыв должен находиться в пределах рабочего дня");
                isValid = false;
            }
        }

        return isValid;
    }

    private void addConstraintViolation(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message)
            .addConstraintViolation();
    }
}
