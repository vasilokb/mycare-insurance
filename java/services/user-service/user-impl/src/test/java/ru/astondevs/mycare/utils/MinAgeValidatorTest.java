package ru.astondevs.mycare.utils;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.validation.annotation.MinAge;
import ru.astondevs.mycare.validation.validator.MinAgeValidator;




@ExtendWith(MockitoExtension.class)
@DisplayName("Тесты на проверку работы валидации возраста сотрудника")
class MinAgeValidatorTest {

    @Mock
    private Clock clock;
    private MinAgeValidator validator;

    private final ZoneId zone = ZoneId.of("Europe/Moscow");
    private final LocalDate today = LocalDate.of(2025, 7, 30);

    @BeforeEach
    void setUp() {

        validator = new MinAgeValidator(clock);
    }

    private void stubClockTo(LocalDate date, ZoneId zone) {
        Instant instant = date.atStartOfDay(zone).toInstant();
        when(clock.getZone()).thenReturn(zone);
        when(clock.instant()).thenReturn(instant);
    }


    private MinAge mockMinAge(int value) {
        MinAge ann = mock(MinAge.class);
        when(ann.value()).thenReturn(value);
        return ann;
    }

    @ParameterizedTest
    @MethodSource("validAgeProvider")
    @DisplayName("Валидно, если возраст 18 лет и старше")
    void validAge(LocalDate birthDate) {
        stubClockTo(today, zone);
        validator.initialize(mockMinAge(18));
        assertTrue(validator.isValid(birthDate, null));
    }

    static Stream<Arguments> validAgeProvider() {
        return Stream.of(
            Arguments.of(LocalDate.of(2007, 7, 30)),
            Arguments.of(LocalDate.of(2007, 7, 29)),
            Arguments.of(LocalDate.of(1990, 1, 1))
        );
    }

    @ParameterizedTest
    @MethodSource("invalidAgeProvider")
    @DisplayName("Не валидно, возраст меньше 18 лет")
    void invalidAge(LocalDate birthDate) {
        stubClockTo(today, zone);
        validator.initialize(mockMinAge(18));
        assertFalse(validator.isValid(birthDate, null));
    }

    static Stream<Arguments> invalidAgeProvider() {
        return Stream.of(
            Arguments.of(LocalDate.of(2007, 7, 31)),
            Arguments.of(LocalDate.of(2007, 8, 30)),
            Arguments.of(LocalDate.of(2020, 5, 1))
        );
    }

    @Test
    @DisplayName("валидно: null пропускается валидатором (NotNull проверяется отдельно)")
    void validNull() {
        validator.initialize(mockMinAge(18));
        assertTrue(validator.isValid(null, null));
    }
}