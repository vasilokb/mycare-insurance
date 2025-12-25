package ru.astondevs.mycare.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;
import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

@UtilityClass
public class ConstUtil {

    public final String BLOCK_SHORT_NAME_PART = "Test";
    public final String BLOCK_PATTERN = "%" + BLOCK_SHORT_NAME_PART.toLowerCase() + "%";
    public final LocalDate BLOCK_DATE_FROM = LocalDate.now();
    public final LocalDateTime BLOCK_START_OF_DAY = BLOCK_DATE_FROM.atStartOfDay();
    public final LocalDate BLOCK_DATE_TO = LocalDate.now();
    public final LocalDateTime BLOCK_END_DATE = BLOCK_DATE_TO.atTime(LocalTime.MAX);


    public final UUID INSURANCE_SPECIALIST_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final UUID USER_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");

    public static final UUID FEEDBACK_ID = UUID.fromString("62e1006d-3e6e-46bc-b8b6-66db3d47359b");
    public final String FEEDBACK_FIRST_NAME = "Леня";
    public final String FEEDBACK_LAST_NAME = "Петкин";
    public static final String FEEDBACK_SHORT_NAME = "Лень";
    public final boolean FEEDBACK_IS_INDIVIDUAL = true;
    public final String FEEDBACK_TEXT = "Норм";
    public final String FEEDBACK_RATING = "5/5";
    public final FeedbackStatus FEEDBACK_STATUS = FeedbackStatus.PUBLISHED;
    public final UUID NEWS_TEST_ID = UUID.randomUUID();
    public final String DELETE_NEWS_URL = "/api/v1/promo-service/news/{newsId}";
    public static final String MODERATOR_NOT_FOUND = "Moderator not found";
    public static final String FEEDBACKS_NOT_FOUND = "Feedbacks not found";
}
