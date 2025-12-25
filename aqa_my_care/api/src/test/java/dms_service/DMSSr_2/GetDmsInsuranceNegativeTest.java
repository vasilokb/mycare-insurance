package dms_service.DMSSr_2;

import dictionary.AnnotationForTag;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import utils.ApiTestUtils;
import utils.ErrorResponse;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@Epic("DMS Service")
@Feature("DMS Sr2")
@Owner("Прокопьева Регина")
@DisplayName("Посмотреть подробную информацию об оформленной заявке на полис")
@Link(value = "MYCR-3193", url = "https://jira.astondevs.ru/browse/MYCR-3193")
@Severity(SeverityLevel.NORMAL)

public class GetDmsInsuranceNegativeTest {
    private static final String ENDPOINT = "/api/v1/dms-service/insurance";
    @Test
    @Tag("NEGATIVE")
    public void testGetInsuranceWithInvalidIdReturns400() {
        String invalidId = "invalid-uuid";

        ErrorResponse error = sendGetRequestWithInvalidId(invalidId)
                .then()
                .log().all()
                .statusCode(400)
                .extract().as(ErrorResponse.class);

        validateErrorResponse(error, 400, "id");
    }

    @Test
    @Tag("NEGATIVE")
    public void testGetInsuranceWithNotFoundIdReturns404() {
        String notFoundId = "00000000-0000-0000-0000-000000000000";

        ErrorResponse error = sendGetRequestWithInvalidId(notFoundId)
                .then()
                .log().all()
                .statusCode(404)
                .extract().as(ErrorResponse.class);

        validateErrorResponse(error, 404, "не найден");
    }
    @Step("GET-запрос с ошибочным individualId = {individualId}")
    private io.restassured.response.Response sendGetRequestWithInvalidId(String individualId) {
        return given()
                .spec(ApiTestUtils.getRequestSpec())
                .contentType(ContentType.JSON)
                .queryParam("individualId", individualId)
                .when()
                .get(ENDPOINT);
    }

    @Step("Проверка тела ошибки: статус = {expectedStatus}, сообщение содержит: {expectedMessagePart}")
    private void validateErrorResponse(ErrorResponse error, int expectedStatus, String expectedMessagePart) {
        assertEquals(expectedStatus, error.getStatus());
        assertNotNull(error.getMessage(), "Сообщение об ошибке не должно быть null");
        assertTrue(error.getMessage().toLowerCase().contains(expectedMessagePart.toLowerCase()),
                "Сообщение должно содержать '" + expectedMessagePart + "'");
    }
}
