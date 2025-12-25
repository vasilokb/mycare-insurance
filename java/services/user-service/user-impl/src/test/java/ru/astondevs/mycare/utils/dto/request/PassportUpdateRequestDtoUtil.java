package ru.astondevs.mycare.utils.dto.request;

import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.dto.passport.request.PassportUpdateRequestDto;

@UtilityClass
public class PassportUpdateRequestDtoUtil {

    public PassportUpdateRequestDto getValidDto() {
        return new PassportUpdateRequestDto(
            UUID.fromString("110e8400-e29b-41d4-a716-446655440000"), // Пример UUID
            PassportRequestDtoUtil.getValidDto() // Используем существующий валидный DTO
        );
    }

    public PassportUpdateRequestDto getValidDtoWithCustomIndividualId(UUID individualId) {
        return new PassportUpdateRequestDto(
            individualId,
            PassportRequestDtoUtil.getValidDto()
        );
    }

    public PassportUpdateRequestDto getValidDtoWithCustomPassport(PassportRequestDto passport) {
        return new PassportUpdateRequestDto(
            UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            passport
        );
    }
}
