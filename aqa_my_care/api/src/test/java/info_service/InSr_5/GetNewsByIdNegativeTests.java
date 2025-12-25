package info_service.InSr_5;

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
@Epic(AnnotationForEpic.EPIC_3)
@Feature(value = "INFO_SERVICE")
@Owner(value = "Разумейко Кристина")
@DisplayName("Получение новости по id")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4749", url = "https://jira.astondevs.ru/browse/MYCR-4749")

public class GetNewsByIdNegativeTests {

    @Test
    @DisplayName("Получение новости с некорректным id")
    public void testGetNewsWithWrongId() {
        var response = GetNewsById.getNewsWithWrongId();
        assertEquals(404, response.statusCode());
    }

    @Test
    @DisplayName("Получение новости с неверным форматом id")
    public void testGetNewsWithWrongIdFormat() {
        var response = GetNewsById.getNewsWithWrongIdFormat();
        assertEquals(400, response.statusCode());
    }

    @Test
    @DisplayName("Получение новости с некорректным методом - PUT")
    public void testGetNewsWithWrongMethod() {
        var response = GetNewsById.getNewsWithWrongMethod();
        assertEquals(405, response.statusCode());
    }
}