package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class PassportResponseDtoUtil {
    public PassportResponseDto getValidDto() {
        return PassportResponseDto.builder()
            .id(ConstUtil.PASSPORT_ID)
            .series(ConstUtil.SERIES_PASSPORT)
            .number(ConstUtil.NUMBER_PASSPORT)
            .validityDate(ConstUtil.VALIDITY_DATE)
            .department(ConstUtil.DEPARTMENT)
            .issueDate(ConstUtil.ISSUE_DATE)
            .build();
    }
}
