package ru.astondevs.mycare.util.dto;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.CreateFeedBackDtoRequest;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class FeedbackDtoUtil {
    public CreateFeedBackDtoRequest getFeedbackDto() {
        return CreateFeedBackDtoRequest.builder()
            .firstName(ConstUtil.FEEDBACK_FIRST_NAME)
            .lastName(ConstUtil.FEEDBACK_LAST_NAME)
            .isIndividual(ConstUtil.FEEDBACK_IS_INDIVIDUAL)
            .userId(ConstUtil.USER_ID)
            .text(ConstUtil.FEEDBACK_TEXT)
            .rating(ConstUtil.FEEDBACK_RATING)
            .shortName(ConstUtil.FEEDBACK_SHORT_NAME)
            .build();
    }
}
