package ru.astondevs.mycare.util.dto.response;

import lombok.experimental.UtilityClass;
import ru.astondevs.mycare.dto.response.NewsDto;
import ru.astondevs.mycare.util.ConstUtil;

@UtilityClass
public class NewsDtoUtil {
    public static NewsDto getValid() {
        return NewsDto.builder()
            .newsId(ConstUtil.NEWS_ID)
            .title(ConstUtil.NEWS_TITLE)
            .text(ConstUtil.NEWS_TEXT)
            .file(ConstUtil.NEWS_FILE)
            .publicationDateTime(ConstUtil.NEWS_PUBLICATION_DATE_TIME)
            .build();
    }
}
