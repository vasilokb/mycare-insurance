package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.UpdateVacancyToContactRequestDto;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class UpdateVacancyToContactRequestDtoUtil {
    public UpdateVacancyToContactRequestDto getUpdateVacancyToContactRequestDto() {
        return UpdateVacancyToContactRequestDto.builder()
            .lastName(ConstUtil.CONTACT_LAST_NAME)
            .build();
    }
}
