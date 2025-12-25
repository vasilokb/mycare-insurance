package ru.astondevs.mycare.utils.dto.models;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Company;
import ru.astondevs.mycare.model.entity.Individual;
import ru.astondevs.mycare.model.entity.User;
import ru.astondevs.mycare.model.enums.UserType;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UserUtil {

    public User getIndividualUser() {
        return Individual.builder()
            .id(ConstUtil.USER_ID)
            .userType(UserType.INDIVIDUAL)
            .email(ConstUtil.LOGIN)
            .phone(ConstUtil.PHONE)
            .birthDate(ConstUtil.BIRTH_DATE).build();
    }

    public User getCompanyUser() {
        return Company.builder()
            .id(ConstUtil.USER_ID)
            .userType(UserType.COMPANY)
            .email(ConstUtil.LOGIN)
            .birthDate(ConstUtil.BIRTH_DATE)
            .name(ConstUtil.COMPANY_NAME).build();
    }

}
