package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.TravelAgreement;
import ru.astondevs.mycare.model.entity.TravelInsurance;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания entity {@linkplain TravelAgreement} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class TravelAgreementUtil {

    public TravelAgreement getValid() {
        return TravelAgreement.builder()
            .travelAgreementId(ConstantUtil.AGREEMENT_ID)
            .travelInsurance(new TravelInsurance())
            .date(ConstantUtil.AGREEMENT_DATE)
            .isActive(true)
            .paymentStatus(ConstantUtil.PAYMENT_STATUS)
            .agreementNumber(ConstantUtil.AGREEMENT_NUMBER)
            .build();
    }
}
