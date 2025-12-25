package info_service.InSr_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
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
@DisplayName("Получение списка офисов по городам")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3910", url = "https://jira.astondevs.ru/browse/MYCR-3910")

public class GetListOfOfficesPositiveTests {

    @Test
    @DisplayName("Успешное получение списка офисов по городам - Минск")
    public void testSuccessfulGetListOfOfficesMinsk() {
        var response = GetListOfOffices.successfulGetListOfOfficesMinsk();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Успешное получение списка офисов по городам - Москва")
    public void testSuccessfulGetListOfOfficesMoscow() {
        var response = GetListOfOffices.successfulGetListOfOfficesMoscow();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Успешное получение списка офисов по городам - Самара")
    public void testSuccessfulGetListOfOfficesSamara() {
        var response = GetListOfOffices.successfulGetListOfOfficesSamara();
        assertEquals(200, response.statusCode());
    }
}



