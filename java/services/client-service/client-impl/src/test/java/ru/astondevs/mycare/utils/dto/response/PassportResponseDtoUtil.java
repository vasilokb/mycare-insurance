package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.passport.response.NoIdPassportResponseDto;
import ru.astondevs.mycare.dto.passport.response.PassportResponseDto;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class PassportResponseDtoUtil {
    public static PassportResponseDto getValidDto() {
        return PassportResponseDto.builder()
            .id(ConstUtil.PASSPORT_ID)
            .series(ConstUtil.SERIES_PASSPORT)
            .number(ConstUtil.NUMBER_PASSPORT)
            .department(ConstUtil.DEPARTMENT)
            .departmentCode(ConstUtil.DEPARTMENT_CODE)
            .issueDate(ConstUtil.ISSUE_DATE)
            .build();
    }

    public static NoIdPassportResponseDto getNoIdPassportDto() {
        return NoIdPassportResponseDto.builder()
            .series(ConstUtil.SERIES_PASSPORT)
            .number(ConstUtil.NUMBER_PASSPORT)
            .issueDate(ConstUtil.ISSUE_DATE)
            .departmentCode(ConstUtil.DEPARTMENT_CODE)
            .department(ConstUtil.DEPARTMENT)
            .build();
    }
}
