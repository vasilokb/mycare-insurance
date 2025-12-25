package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.ClaimRejectStatusDto;
import ru.astondevs.mycare.util.ConstantUtil;

@UtilityClass
public class ClaimReviewingRequestDtoUtil {

    public ClaimRejectStatusDto getWithRejected() {
        return ClaimRejectStatusDto.builder()
            .reasonForRejection(ConstantUtil.INSURANCE_REJECTION_REPORT)
            .build();
    }
}
