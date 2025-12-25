package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.AutoAgreement;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class AutoAgreementUtil {

    public AutoAgreement getAgreement() {
        return AutoAgreement.builder()
            .autoAgreementId(ConstantUtil.AGREEMENT_ID)
            .autoInsurance(AutoInsuranceUtil.getAutoInsurance())
            .isActive(true)
            .paymentStatus(ConstantUtil.PAYMENT_STATUS)
            .agreementNumber(ConstantUtil.AGREEMENT_NUMBER)
            .date(ConstantUtil.LOCAL_OF_AGREEMENT)
            .build();
    }

    public AutoAgreement getEmpty() {
        return AutoAgreement.builder().build();
    }
}
