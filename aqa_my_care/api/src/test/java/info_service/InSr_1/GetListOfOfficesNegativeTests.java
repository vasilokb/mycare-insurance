package info_service.InSr_1;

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
@Owner(value = "Ранковская Даяна")
@DisplayName("Получение списка офисов по городам")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3910", url = "https://jira.astondevs.ru/browse/MYCR-3910")

public class GetListOfOfficesNegativeTests {

    @Test
    @DisplayName("Получение списка офисов с некорректным URL")
    public void testGetListOfOfficesWithWrongURL() {
        var response = GetListOfOffices.getListOfOfficesWithWrongURL();
        assertEquals(404, response.statusCode());
    }

    @Test
    @DisplayName("Получение списка офисов с некорректным методом - POST")
    public void testGetListOfOfficesWithWrongMethod() {
        var response = GetListOfOffices.getListOfOfficesWithWrongMethod();
        assertEquals(405, response.statusCode());
    }

    @Test
    @DisplayName("Получение списка офисов с неправильным городом")
    public void testGetListOfOfficesWithWrongCity() {
        var response = GetListOfOffices.getListOfOfficesWithWrongCity();
        assertEquals(404, response.statusCode());
    }
}
