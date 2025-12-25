package ru.astondevs.mycare.util.dto.request;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.request.NewsCreateRequestDto;
import ru.astondevs.mycare.model.enums.NewsStatus;
import ru.astondevs.mycare.util.ConstUtil;

/**
 * Утилитный класс для создания Dto {@link NewsCreateRequestDto}
 *
 * @author Evgeniy Rusakov
 */
@UtilityClass
public class NewsCreateRequestDtoUtil {

    public NewsCreateRequestDto getValid() {
        return NewsCreateRequestDto.builder()
            .insuranceSpecialistId(ConstUtil.INSURANCE_SPECIALIST_ID)
            .publicationDateTime(ConstUtil.NEWS_PUBLICATION_DATE_TIME)
            .title(ConstUtil.NEWS_TITLE)
            .text(ConstUtil.NEWS_TEXT)
            .status(NewsStatus.PUBLISHED)
            .file(ConstUtil.NEWS_FILE)
            .build();
    }

    public String getValidJson() {

        return String.format(
            """
                {
                "insuranceSpecialistId": "%s",
                "publicationDateTime": "%s",
                "title": "%s",
                "text": "%s",
                "status": "%s",
                "file": "%s"
                }
                """,
            ConstUtil.INSURANCE_SPECIALIST_ID, ConstUtil.NEWS_PUBLICATION_DATE_TIME,
            ConstUtil.NEWS_TITLE, ConstUtil.NEWS_TEXT, NewsStatus.PUBLISHED, ConstUtil.NEWS_FILE
        );
    }
}
