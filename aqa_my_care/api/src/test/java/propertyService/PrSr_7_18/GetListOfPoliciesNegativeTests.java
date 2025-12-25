package propertyService.PrSr_7_18;

import dictionary.AnnotationForEpic;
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
@DisplayName("Получение списка полисов по id")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4312", url = "https://jira.astondevs.ru/browse/MYCR-4312")

public class GetListOfPoliciesNegativeTests {

    @Test
    @DisplayName("Получение списка полисов по id с неверным URL")
    public void testGetListOfPoliciesWithWrongURL() {
        var response = GetListOfPolicies.getListOfPoliciesWithInvalidUrl();
        assertEquals(404, response.statusCode());
    }

    @Test
    @DisplayName("Получение списка полисов по id с неверным методом")
    public void testGetListOfPoliciesWithInvalidMethod() {
        var response = GetListOfPolicies.getListOfPoliciesWithWrongMethod();
        assertEquals(405, response.statusCode());
    }

    @Test
    @DisplayName("Получение списка полисов с неверным id ")
    public void testGetListOfPoliciesWithInvalidId() {
        var response = GetListOfPolicies.getListOfPoliciesWithInvalidId();
        assertEquals(404, response.statusCode());
    }
}
