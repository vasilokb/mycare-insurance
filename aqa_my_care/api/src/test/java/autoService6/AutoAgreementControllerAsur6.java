
package autoService6;

import autoService6.service.AutoRequestBody;
import autoService6.service.AutoServiceAusr;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.matchesRegex;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.qameta.allure.Owner;

@Owner(value = "Лысикова Анастасия")
@DisplayName("Продления договора автострахования")
public class AutoAgreementControllerAsur6 {

    private static AutoServiceAusr asur6;
    private static RequestSpecification requestSpec;
    private static final String BASE_URL = "http://172.17.1.36:7007/api/v1/auto-service/auto-agreement/";
    private static final String AUTO_AGREEMENT_ID2 = "2a65b03a-16de-43ad-8cd9-ee3743c3f626";
    private static final String AUTO_AGREEMENT_ID = "b11775bc-ad21-436a-8a42-c7e3852d6c44";

    @BeforeAll
    public static void setUp() {
        asur6 = new AutoServiceAusr();
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .build();
    }

    @Test
    @DisplayName("Успешное продление договора автострахования")
    public void testSuccessfulRenewal() {
        AutoRequestBody requestBody = new AutoRequestBody(13245.21, "19-06-2024", "18-06-2025", "ONCE_IN_SIX_MONTHS", 1432567.07);

        Response response = given()
                .spec(requestSpec)
                .body(requestBody)
                .post(AUTO_AGREEMENT_ID + "/renew");

        response.then()
                .statusCode(201)
                .body("autoInsuranceId", matchesRegex("\\w{8}-\\w{4}-\\w{4}-\\w{4}-\\w{12}"))
                .body(matchesJsonSchemaInClasspath("autoServiceAusrV6Validators/AutoAgreementController.scheme.json"))
                .log().all()
                .extract().response();

        // Дополнительные проверки
        assertEquals(201, response.getStatusCode(), "Статус код не совпадает");
        assertNotNull(response.jsonPath().getString("autoInsuranceId"), "autoInsuranceId отсутствует в ответе");
        assertTrue(response.jsonPath().getString("autoInsuranceId").matches("\\w{8}-\\w{4}-\\w{4}-\\w{4}-\\w{12}"), "autoInsuranceId не соответствует UUID");

    }

    @Test
    @DisplayName("Успешное продление договора автострахования с другим ID")
    public void testSuccessfulRenewalWithAnotherId() {
        AutoRequestBody requestBody = new AutoRequestBody(50000.00, "21-01-2024", "21-01-2025", "ONCE_IN_MONTH", 50000.00);

        Response response = given()
                .spec(requestSpec)
                .body(requestBody)
                .post(AUTO_AGREEMENT_ID2 + "/renew");

        response.then()
                .statusCode(201)
                .body("autoInsuranceId", matchesRegex("\\w{8}-\\w{4}-\\w{4}-\\w{4}-\\w{12}"))
                .body(matchesJsonSchemaInClasspath("autoServiceAusrV6Validators/AutoAgreementController.scheme.json"))
                .log().all()
                .extract().response();

        // Дополнительные проверки
        assertEquals(201, response.getStatusCode(), "Статус код не совпадает");
        assertNotNull(response.jsonPath().getString("autoInsuranceId"), "autoInsuranceId отсутствует в ответе");
        assertTrue(response.jsonPath().getString("autoInsuranceId").matches("\\w{8}-\\w{4}-\\w{4}-\\w{4}-\\w{12}"), "autoInsuranceId не соответствует UUID");

    }
}