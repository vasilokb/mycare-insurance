package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.CreateAgreementResponse;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания DTO {@linkplain CreateAgreementResponse} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class CreateAgreementResponseUtil {

    public CreateAgreementResponse getValidDto() {
        return CreateAgreementResponse.builder()
            .travelAgreementId(ConstantUtil.AGREEMENT_ID)
            .build();
    }
}
