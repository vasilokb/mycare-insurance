package ru.astondevs.mycare.utils.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.utils.ConstUtil;

@UtilityClass
public class UpdateCompanyRequestDtoUtil {

    public static ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto getUpdateCompanyRequestDto() {
        return new ru.astondevs.mycare.dto.company.UpdateCompanyRequestDto(
            ConstUtil.COMPANY_NAME,
            ConstUtil.COMPANY_SHORT_NAME,
            ConstUtil.INN,
            ConstUtil.COMPANY_OGRN,
            ConstUtil.COMPANY_KPP,
            ConstUtil.COMPANY_BANK,
            ConstUtil.COMPANY_PAYMENT_ACCOUNT
        );
    }
}
