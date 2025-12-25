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
import static org.hamcrest.Matchers.containsString;

import io.qameta.allure.Owner;

@Owner(value = "Лысикова Анастасия")
@DisplayName("Негативные тесты продления договора автострахования")
public class AutoAgreementControllerAsur6Negative {

    private static AutoServiceAusr asur6;
    private static RequestSpecification requestSpec;
    private static final String INVALID_AUTO_AGREEMENT_ID = "123e4567-e89b-12d3-a456-426614174000"; // Несуществующий ID

    @BeforeAll
    public static void setUp() {
        asur6 = new AutoServiceAusr();
        requestSpec = new RequestSpecBuilder()
                .setBaseUri("http://172.17.1.36:7007/api/v1/auto-service/auto-agreement/")
                .setContentType(ContentType.JSON)
                .build();
    }

    @Test
    @DisplayName("Ошибка при передаче некорректного JSON (нет поля cost)")
    public void testRenewalWithInvalidJson() {
        AutoRequestBody requestBody = new AutoRequestBody();
        requestBody.setStartDate("19-06-2024");
        requestBody.setEndDate("18-06-2025");
        requestBody.setPaymentFrequency("ONCE_IN_SIX_MONTHS");
        requestBody.setPaymentSum(1432567.07);

        Response response = given()
                .spec(requestSpec)
                .body(requestBody)
                .post(INVALID_AUTO_AGREEMENT_ID + "/renew");

        response.then()
                .statusCode(400)
                .body("message", containsString("Поле cost должно быть больше нуля"))
                .log().all();
    }

    @Test
    @DisplayName("Ошибка при передаче отрицательной суммы страховки")
    public void testRenewalWithNegativeCost() {
        AutoRequestBody requestBody = new AutoRequestBody(-500.00, "19-06-2024", "18-06-2025", "ONCE_IN_SIX_MONTHS", 50000.00);

        Response response = given()
                .spec(requestSpec)
                .body(requestBody)
                .post(INVALID_AUTO_AGREEMENT_ID + "/renew");

        response.then()
                .statusCode(400)
                .body("message", containsString("Поле cost должно быть больше нуля"))
                .log().all();
    }

    @Test
    @DisplayName("Ошибка при передаче несуществующего автострахования")
    public void testRenewalWithNonexistentId() {
        AutoRequestBody requestBody = new AutoRequestBody(13245.21, "19-06-2024", "18-06-2025", "ONCE_IN_SIX_MONTHS", 1432567.07);

        Response response = given()
                .spec(requestSpec)
                .body(requestBody)
                .post(INVALID_AUTO_AGREEMENT_ID + "/renew");

        response.then()
                .statusCode(404) // Ожидаем ошибку "Not Found"
                .body("message", containsString("Страховой договор с идентфикатором 123e4567-e89b-12d3-a456-426614174000 не найден."))
                .log().all();
    }

    @Test
    @DisplayName("Ошибка при отправке запроса без авторизации")
    public void testRenewalWithoutAuth() {
        AutoRequestBody requestBody = new AutoRequestBody(13245.21, "19-06-2024", "18-06-2025", "ONCE_IN_SIX_MONTHS", 1432567.07);

        Response response = asur6.testRenewalWithoutAuth(requestBody, INVALID_AUTO_AGREEMENT_ID);
        response.then()
                .log().body()
                .statusCode(401)
                .body("message", containsString("Unauthorized"));
    }
}