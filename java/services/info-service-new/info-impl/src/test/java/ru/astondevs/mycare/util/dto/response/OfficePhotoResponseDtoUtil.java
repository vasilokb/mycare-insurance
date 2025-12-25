package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.OfficePhotoResponseDto;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class OfficePhotoResponseDtoUtil {

    public OfficePhotoResponseDto getValid() {
        return new OfficePhotoResponseDto(ConstUtil.OFFICE_PHOTO_URL);
    }

    public OfficePhotoResponseDto getInvalid() {
        return new OfficePhotoResponseDto(null);
    }
}
