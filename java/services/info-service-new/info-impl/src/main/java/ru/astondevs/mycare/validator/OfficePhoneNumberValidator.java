package ru.astondevs.mycare.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;
import ru.astondevs.mycare.dto.request.OfficeCreationRequestDto;
import ru.astondevs.mycare.validator.annotation.OfficeValidPhoneNumber;

public class OfficePhoneNumberValidator
    implements ConstraintValidator<OfficeValidPhoneNumber, OfficeCreationRequestDto> {

    private static final List<String> VALID_CODES = Arrays.asList(
        "7", "+7",
        "375", "+375",
        "1", "+1",
        "49", "+49",
        "44", "+44",
        "81", "+81"
    );

    @Override
    public boolean isValid(OfficeCreationRequestDto requestDto,
        ConstraintValidatorContext context) {
        if (!VALID_CODES.contains(requestDto.countryCode().trim())) {
            return false;
        }

        return switch (requestDto.countryCode()) {
            case "375", "+375" -> requestDto.phoneNumber().matches("^[0-9]{9}$");
            default -> requestDto.phoneNumber().matches("^[0-9]{10}$");
        };
    }
}
