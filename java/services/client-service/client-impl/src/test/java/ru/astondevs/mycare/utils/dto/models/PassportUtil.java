package ru.astondevs.mycare.utils.dto.models;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Passport;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class PassportUtil {
    public static Passport getValidPassport() {
        return Passport.builder()
            .id(ConstUtil.PASSPORT_ID)
            .series(ConstUtil.SERIES_PASSPORT)
            .number(ConstUtil.NUMBER_PASSPORT)
            .department(ConstUtil.DEPARTMENT)
            .departmentCode(ConstUtil.DEPARTMENT_CODE)
            .issueDate(ConstUtil.ISSUE_DATE)
            .build();
    }
}
