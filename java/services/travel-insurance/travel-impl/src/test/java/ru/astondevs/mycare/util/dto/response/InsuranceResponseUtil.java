package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.InsuranceResponse;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания DTO {@linkplain InsuranceResponse} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class InsuranceResponseUtil {

    public InsuranceResponse getValidDto() {
        return InsuranceResponse.builder()
            .travelInsuranceId(ConstantUtil.INSURANCE_ID)
            .build();
    }
}
