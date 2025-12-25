package dms_service;


import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import http.client.DMSService.GetDMSInsurance;
import http.models.DMSService.DMSInsurance;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_5)
@Feature(value = "DMS Service")
@Owner(value = "Кононович Александр")
@DisplayName("Проверка получения списка заявок ДМС с неправильным ID")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3194", url = "https://jira.astondevs.ru/browse/MYCR-3194")

public class GetDMSInsuranceNegativeTests {
    private static final String TEST_IND_INSURANCE_ID = "?iIIIIndividualId=26b995b6-ce1f-48a4-aa2a-2394c2cbfb7f";

    @Test
    @Tag("NEGATIVE")
    @DisplayName("Проверка получения списка заявок ДМС с неверным ID")
    public void sendNegativeDmsInsuranceTest() {
        GetDMSInsurance getRequest = new GetDMSInsurance();
        List<DMSInsurance> response = getRequest.getDmsAgreement(TEST_IND_INSURANCE_ID, 400);
        assertTrue(response.isEmpty());
    }
}
