package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class FeedbackUtil {
    public Feedback getFeedback() {
        return Feedback.builder()
            .feedbackId(ConstUtil.FEEDBACK_ID)
            .isIndividual(ConstUtil.FEEDBACK_IS_INDIVIDUAL)
            .text(ConstUtil.FEEDBACK_TEXT)
            .rating(ConstUtil.FEEDBACK_RATING)
            .shortName(ConstUtil.FEEDBACK_SHORT_NAME)
            .status(ConstUtil.FEEDBACK_STATUS)
            .build();
    }
}
