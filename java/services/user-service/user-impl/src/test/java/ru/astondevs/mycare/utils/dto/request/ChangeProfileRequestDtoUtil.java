package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.user.request.ChangeProfileRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class ChangeProfileRequestDtoUtil {
    public ChangeProfileRequestDto getValidDto() {
        return ChangeProfileRequestDto.builder()
            .middleName(ConstUtil.MIDDLE_NAME)
            .firstName(ConstUtil.FIRST_NAME)
            .lastName(ConstUtil.LAST_NAME)
            .gender(ConstUtil.GENDER)
            .birthDate(ConstUtil.BIRTH_DATE)
            .build();
    }

    public ChangeProfileRequestDto getInvalidDto() {
        return ChangeProfileRequestDto.builder()
            .middleName(null)
            .firstName(null)
            .lastName(null)
            .gender(null)
            .birthDate(null)
            .build();
    }
}
