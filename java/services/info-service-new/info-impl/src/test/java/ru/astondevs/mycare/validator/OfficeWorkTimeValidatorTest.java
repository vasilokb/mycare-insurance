package ru.astondevs.mycare.validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalTime;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.util.dto.request.OfficeCreationRequestDtoUtil;

/**
 * Юнит-тесты для {@link OfficeWorkTimeValidator}.
 *
 */
@ExtendWith(MockitoExtension.class)
class OfficeWorkTimeValidatorTest {

    private final OfficeWorkTimeValidator officeWorkTimeValidator = new OfficeWorkTimeValidator();
    private final OfficeCreationRequestDto creationRequestDto = OfficeCreationRequestDtoUtil.getOfficeCreationRequestDto();

    @Mock
    private ConstraintValidatorContext context;

    @Mock
    private ConstraintValidatorContext.ConstraintViolationBuilder constraintViolationBuilder;

    @Test
    void isValid_WhenWorkTimeValid_ShouldReturnTrue() {
        boolean isValid = officeWorkTimeValidator.isValid(creationRequestDto, context);

        assertTrue(isValid);
        verify(context, never()).buildConstraintViolationWithTemplate(any());
        verify(constraintViolationBuilder, never()).addConstraintViolation();
    }

    @ParameterizedTest
    @MethodSource("invalidTimesProvider")
    void isWorkScheduleCorrect_WhenInvalidTimes_ShouldReturnFalse(
        LocalTime startWorkTime,
        LocalTime endWorkTime,
        LocalTime startLunchTime,
        LocalTime endLunchTime
    ) throws Exception {
        when(context.buildConstraintViolationWithTemplate(any())).thenReturn(constraintViolationBuilder);

        boolean isValid = invokeIsWorkScheduleCorrect(startWorkTime, endWorkTime, startLunchTime, endLunchTime);

        assertFalse(isValid);
        verify(context, atLeast(1)).buildConstraintViolationWithTemplate(any());
        verify(constraintViolationBuilder, atLeast(1)).addConstraintViolation();
    }

    @Test
    void isWorkScheduleCorrect_WhenAllTimesNull_ShouldReturnTrue() throws Exception {
        boolean isValid = invokeIsWorkScheduleCorrect(null, null, null, null);

        assertTrue(isValid);
        verify(context, never()).buildConstraintViolationWithTemplate(any());
        verify(constraintViolationBuilder, never()).addConstraintViolation();
    }

    static Stream<Arguments> invalidTimesProvider() {
        return Stream.of(
            Arguments.of(LocalTime.of(9, 0), LocalTime.of(17, 0), LocalTime.of(8, 0), LocalTime.of(9, 0)),
            Arguments.of(LocalTime.of(9, 0), LocalTime.of(17, 0), LocalTime.of(16, 0), LocalTime.of(18, 0)),
            Arguments.of(LocalTime.of(18, 30), LocalTime.of(12, 0), null, null),
            Arguments.of(null, LocalTime.of(17, 0), LocalTime.of(9, 0), LocalTime.of(10, 0)),
            Arguments.of(null, null, LocalTime.of(9, 0), LocalTime.of(10, 0)),
            Arguments.of(null, null, LocalTime.of(9, 0), null),
            Arguments.of(null, null, null, LocalTime.of(9, 0)),
            Arguments.of(LocalTime.of(17, 0), null, LocalTime.of(9, 0), LocalTime.of(10, 0)),
            Arguments.of(null, LocalTime.of(17, 0), LocalTime.of(9, 0), LocalTime.of(10, 0)),
            Arguments.of(LocalTime.of(17, 0), null, LocalTime.of(9, 0), null),
            Arguments.of(LocalTime.of(17, 0), null, null, LocalTime.of(9, 0)),
            Arguments.of(LocalTime.of(8, 0), LocalTime.of(17, 0), LocalTime.of(13, 0), LocalTime.of(12, 0))
        );
    }

    private boolean invokeIsWorkScheduleCorrect(LocalTime startWork, LocalTime endWork,
        LocalTime startLunch, LocalTime endLunch)
        throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {

        Method method = OfficeWorkTimeValidator.class.getDeclaredMethod(
            "isWorkScheduleCorrect",
            LocalTime.class, LocalTime.class,
            LocalTime.class, LocalTime.class, ConstraintValidatorContext.class
        );
        method.setAccessible(true);

        boolean isValid = (boolean) method.invoke(
            officeWorkTimeValidator, startWork, endWork, startLunch, endLunch, context
        );

        method.setAccessible(false);
        return isValid;
    }
}
