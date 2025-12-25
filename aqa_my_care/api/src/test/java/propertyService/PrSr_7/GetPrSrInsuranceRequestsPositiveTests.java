package propertyService.PrSr_7;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import http.models.PropService.PropertyInsuranceByIndividualId;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import propertyService.propertyService8.CommercialPropertyServiceClient;

import java.util.List;
import java.util.UUID;

import static api.db.queries.PropServiceQueries.getPropertyClaimsCount;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_10)
@Feature(value = "DMS Service")
@Owner(value = "Кононович Александр")
@DisplayName("Проверка получения списка заявок СН")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3598", url = "https://jira.astondevs.ru/browse/MYCR-3598")
public class GetPrSrInsuranceRequestsPositiveTests {
    private static final String TEST_IND_INSURANCE_ID = "3fa85f64-5717-4562-b3fc-2c963f66afa6";
    @Test
    @Tag("POSITIVE")
    @DisplayName("Проверка успешного получения списка заявок СН")
    public void sendPositivePropertyClaimsTest() {
        CommercialPropertyServiceClient getRequest = new CommercialPropertyServiceClient();
        Response response = getRequest.getCommercialPropertyClaims(TEST_IND_INSURANCE_ID, 200);
        List<PropertyInsuranceByIndividualId> list =
            response
            .body()
            .jsonPath()
            .getList("", PropertyInsuranceByIndividualId.class);
        Assertions.assertEquals(list.size(), getPropertyClaimsCount(UUID.fromString(TEST_IND_INSURANCE_ID)));
    }
}
