package ru.astondevs.mycare.utils.dto.request;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;

@UtilityClass
public class PassportUpdateRequestDtoUtil {

    public static PassportUpdateRequestDto getValidDto() {
        return new PassportUpdateRequestDto(
            UUID.fromString("660e8400-e29b-41d4-a716-446655440001"), // Пример UUID
            PassportRequestDtoUtil.getValidDto() // Используем существующий валидный DTO
        );
    }

    public static PassportUpdateRequestDto getValidDtoWithCustomIndividualId(UUID individualId) {
        return new PassportUpdateRequestDto(
            individualId,
            PassportRequestDtoUtil.getValidDto()
        );
    }

    public static PassportUpdateRequestDto getValidDtoWithCustomPassport(PassportRequestDto passport) {
        return new PassportUpdateRequestDto(
            UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            passport
        );
    }
}
