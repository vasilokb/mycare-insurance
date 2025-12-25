package ru.astondevs.mycare.validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.util.ConstUtil;

/**
 * Юнит-тесты для {@link OfficePhoneNumberValidator}.
 *
 */
@ExtendWith(MockitoExtension.class)
class OfficePhoneNumberValidatorTest {

    private final OfficePhoneNumberValidator officePhoneNumberValidator = new OfficePhoneNumberValidator();

    @Test
    void isValid_WhenRussianPhoneValid_ShouldReturnTrue() {
        OfficeCreationRequestDto requestDto = OfficeCreationRequestDto.builder()
            .countryCode(ConstUtil.RUSSIAN_CODE)
            .phoneNumber(ConstUtil.RUSSIAN_NUMBER)
            .build();

        boolean isValid = officePhoneNumberValidator.isValid(requestDto, null);

        assertTrue(isValid);
    }

    @Test
    void isValid_WhenBelarusianPhoneValid_ShouldReturnTrue() {
        OfficeCreationRequestDto requestDto = OfficeCreationRequestDto.builder()
            .countryCode(ConstUtil.BELARUSIAN_CODE)
            .phoneNumber(ConstUtil.BELARUSIAN_NUMBER)
            .build();

        boolean isValid = officePhoneNumberValidator.isValid(requestDto, null);

        assertTrue(isValid);
    }

    @Test
    void isValid_WhenCountryCodeInvalid_ShouldReturnFalse() {
        OfficeCreationRequestDto requestDto = OfficeCreationRequestDto.builder()
            .countryCode("")
            .phoneNumber(ConstUtil.OFFICE_PHONE_NUMBER)
            .build();

        boolean isValid = officePhoneNumberValidator.isValid(requestDto, null);

        assertFalse(isValid);
    }

    @Test
    void isValid_WhenRussianPhoneInvalid_ShouldReturnFalse() {
        OfficeCreationRequestDto requestDto = OfficeCreationRequestDto.builder()
            .countryCode(ConstUtil.RUSSIAN_CODE)
            .phoneNumber(ConstUtil.RUSSIAN_NUMBER.substring(1, 5)) // урезанный номер
            .build();

        boolean isValid = officePhoneNumberValidator.isValid(requestDto, null);

        assertFalse(isValid);
    }

    @Test
    void isValid_WhenBelarusianPhoneInvalid_ShouldReturnFalse() {
        OfficeCreationRequestDto requestDto = OfficeCreationRequestDto.builder()
            .countryCode(ConstUtil.BELARUSIAN_CODE)
            .phoneNumber(ConstUtil.BELARUSIAN_NUMBER.substring(1, 5)) // урезанный номер
            .build();

        boolean isValid = officePhoneNumberValidator.isValid(requestDto, null);

        assertFalse(isValid);
    }
}
