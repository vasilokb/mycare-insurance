package ru.astondevs.mycare.util.model;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.entity.Feedback;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class FeedbackUtil {
    public Feedback getFeedback() {
        Feedback feedback = new Feedback();

        feedback.setFeedbackId(ConstUtil.FEEDBACK_ID);
        feedback.setIsIndividual(ConstUtil.FEEDBACK_IS_INDIVIDUAL);
        feedback.setText(ConstUtil.FEEDBACK_TEXT);
        feedback.setRating(ConstUtil.FEEDBACK_RATING);
        feedback.setShortName(ConstUtil.FEEDBACK_SHORT_NAME);
        feedback.setStatus(ConstUtil.FEEDBACK_STATUS);

        return feedback;
    }
}
