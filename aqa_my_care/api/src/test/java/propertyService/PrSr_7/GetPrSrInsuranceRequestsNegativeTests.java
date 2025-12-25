package propertyService.PrSr_7;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import propertyService.propertyService8.CommercialPropertyServiceClient;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_10)
@Feature(value = "Property Service")
@Owner(value = "Кононович Александр")
@DisplayName("Проверка ошибки получения списка заявок СН")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3599", url = "https://jira.astondevs.ru/browse/MYCR-3599")
public class GetPrSrInsuranceRequestsNegativeTests {
    private static final String TEST_IND_INSURANCE_ID = "00000000-5717-4562-b3fc-2c963f66a000";
    @Test
    @Tag("NEGATIVE")
    @DisplayName("Проверка ошибки получения списка заявок СН")
    public void sendNegativePropertyClaimsTest() {
        CommercialPropertyServiceClient getRequest = new CommercialPropertyServiceClient();
        Response response = getRequest.getCommercialPropertyClaims(TEST_IND_INSURANCE_ID, 404);
        assertEquals("Список заявок не найден", response.jsonPath().getString("message"));
        assertEquals(404, response.jsonPath().getInt("status"));
    }
}
