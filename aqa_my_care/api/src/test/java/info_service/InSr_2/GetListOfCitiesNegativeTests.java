package info_service.InSr_2;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_4)
@Feature(value = "INFO_SERVICE")
@Owner(value = "Ранковская Даяна")
@DisplayName("Получение списка городов")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3568", url = "https://jira.astondevs.ru/browse/MYCR-3568")

public class GetListOfCitiesNegativeTests {

    @Test
    @DisplayName("Успешное получение списка городов с некорректным URL")
    public void testGetListOfCitiesWithWrongURL() {
        var response = GetListOfCities.getListOfCitiesWithWrongURL();
        assertEquals(404, response.statusCode());
    }

    @Test
    @DisplayName("Успешное получение списка городов с некорректным методом")
    public void testGetListOfCitiesWithWrongMethod() {
        var response = GetListOfCities.getListWithWrongMethod();
        assertEquals(405, response.statusCode());
    }
}
