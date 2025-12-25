package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.UpdateVacancyToOfficeRequestDto;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class UpdateVacancyToOfficeRequestDtoUtil {

    public UpdateVacancyToOfficeRequestDto getUpdateVacancyToOfficeRequestDto() {
        return UpdateVacancyToOfficeRequestDto.builder()
            .officeName(ConstUtil.OFFICE_NAME)
            .build();

    }
}
