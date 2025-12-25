package info_service.InSr_3;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import info_service.InSr_3.GetListOfNews;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.POSITIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_3)
@Feature(value = "INFO_SERVICE")
@Owner(value = "Ранковская Даяна")
@DisplayName("Получение списка новостей")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4786", url = "https://jira.astondevs.ru/browse/MYCR-4786")

public class GetListOfNewsPositiveTests {

    @Test
    @DisplayName("Успешное получение списка новостей")
    public void testSuccessfulGetListOfNews() {
        var response = GetListOfNews.successfulGetListOfNews();
        assertEquals(200, response.statusCode());
    }
}
