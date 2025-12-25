package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.CreateClaimResponse;
import ru.astondevs.mycare.util.ConstantUtil;

/**
 * Утильный класс для создания DTO {@linkplain CreateClaimResponse} в тестах
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class CreateClaimResponseUtil {

    public CreateClaimResponse getValidDto() {
        return CreateClaimResponse.builder()
            .travelClaimId(ConstantUtil.TRAVEL_CLAIM_ID)
            .build();
    }
}
