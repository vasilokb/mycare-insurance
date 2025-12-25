package propertyService.PrSr_7_18;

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
@DisplayName("Получение списка полисов по id")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4312", url = "https://jira.astondevs.ru/browse/MYCR-4312")

public class GetListOfPoliciesPositiveTests {

    @Test
    @DisplayName("Успешное получение списка полисов по id")
    public void testSuccessfulGetListOfPolicies() {
        var response = GetListOfPolicies.successfulGetListOfPolicies();
        assertEquals(200, response.statusCode());
    }
}
