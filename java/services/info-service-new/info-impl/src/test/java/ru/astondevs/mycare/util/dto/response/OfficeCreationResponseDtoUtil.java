package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.OfficeCreationResponseDto;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class OfficeCreationResponseDtoUtil {
    public OfficeCreationResponseDto getValid() {
        return new OfficeCreationResponseDto(ConstUtil.OFFICE_ID);
    }
}
