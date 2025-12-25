package ru.astondevs.mycare.utils.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class CompanyResponseInfoDtoUtil {

    public static ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto getCompanyResponseInfoDto() {
        return ru.astondevs.mycare.dto.company.response.CompanyResponseInfoDto.builder()
            .companyId(ConstUtil.USER_ID)
            .fullName(ConstUtil.COMPANY_NAME)
            .shortName(ConstUtil.COMPANY_SHORT_NAME)
            .inn(ConstUtil.INN)
            .ogrn(ConstUtil.COMPANY_OGRN)
            .kpp(ConstUtil.COMPANY_KPP)
            .bank(ConstUtil.COMPANY_BANK)
            .paymentAccount(ConstUtil.COMPANY_PAYMENT_ACCOUNT)
            .build();
    }
}
