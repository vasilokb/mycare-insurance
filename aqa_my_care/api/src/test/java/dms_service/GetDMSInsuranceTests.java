package dms_service;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import http.client.DMSService.GetDMSInsurance;
import http.models.DMSService.DMSInsurance;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static api.db.queries.UserServiceQueries.getDmsInsuranceCount;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_5)
@Feature(value = "DMS Service")
@Owner(value = "Кононович Александр")
@DisplayName("Проверка получения списка заявок ДМС")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3194", url = "https://jira.astondevs.ru/browse/MYCR-3194")
public class GetDMSInsuranceTests {
    private static final String TEST_IND_INSURANCE_ID = "26b995b6-ce1f-48a4-aa2a-2394c2cbfb7f";
    private static final String TEST_IND_INSURANCE_PARAM = "?individualId="+TEST_IND_INSURANCE_ID;
    @Test
    @Tag("POSITIVE")
    @DisplayName("Проверка успешного получения списка заявок ДМС")
    public void sendPositiveDmsInsuranceTest() {
        GetDMSInsurance getRequest = new GetDMSInsurance();
        List<DMSInsurance> response = getRequest.getDmsAgreement(TEST_IND_INSURANCE_PARAM, 200);
        Assertions.assertEquals(response.size(), getDmsInsuranceCount(UUID.fromString(TEST_IND_INSURANCE_ID)));
    }
}
