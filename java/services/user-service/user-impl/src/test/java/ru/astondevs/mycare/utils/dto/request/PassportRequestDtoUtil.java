package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.request.PassportRequestDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class PassportRequestDtoUtil {
    public PassportRequestDto getValidDto() {
        return PassportRequestDto.builder()
            .series(ConstUtil.SERIES_PASSPORT)
            .number(ConstUtil.NUMBER_PASSPORT)
            .validityDate(ConstUtil.VALIDITY_DATE)
            .department(ConstUtil.DEPARTMENT)
            .issueDate(ConstUtil.ISSUE_DATE)
            .build();
    }
}
