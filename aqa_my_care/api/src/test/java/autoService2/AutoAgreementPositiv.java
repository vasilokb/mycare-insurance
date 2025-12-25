package autoService2;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@Epic("AuSr 2 - Создание договора страхования авто")
@Feature("Создание Auto Agreement")
public class AutoAgreementPositiv {

    @BeforeAll
    public static void setup() {
        // Настройка базового URI и пути
        RestAssured.baseURI = "http://172.17.1.36:7007";
        RestAssured.basePath = "/api/v1/auto-service/auto-agreement";
    }

    @Test
    @Description("Первый тест с ID 6d54a989-e073-4f05-a87f-25fbd3e62bca")
    @Story("Create Auto Agreement with valid data")
    public void testCreateAutoAgreementFirstId() {
        createAndValidateAutoAgreement("6d54a989-e073-4f05-a87f-25fbd3e62bca");
    }

    @Test
    @Description("Второй тест с ID b620bfd9-b627-4985-a9ee-697a831b3cb7")
    @Story("Create Auto Agreement with valid data")
    public void testCreateAutoAgreementSecondId() {
        createAndValidateAutoAgreement("b620bfd9-b627-4985-a9ee-697a831b3cb7");
    }

    @Test
    @Description("Проверка заголовков ответа")
    @Story("Create Auto Agreement with valid data")
    public void testResponseHeaders() {
        String id = "6d54a989-e073-4f05-a87f-25fbd3e62bca";
        Response response = given()
                .contentType(ContentType.JSON)
                .post("/" + id);


        assertEquals(201, response.getStatusCode(), "Expected status code 201 for successful creation");
        String contentType = response.getHeader("Content-Type");
        assertNotNull(contentType, "Content-Type header should not be null");
        assertTrue(contentType.contains("application/json"), "Content-Type should be application/json");
    }
    @Test
    @Description("Проверка времени выполнения запроса")
    @Story("Create Auto Agreement with valid data")
    public void testResponseTime() {
        String id = "6d54a989-e073-4f05-a87f-25fbd3e62bca";
        Response response = given()
                .contentType(ContentType.JSON)
                .post("/" + id);

        assertEquals(201, response.getStatusCode(), "Expected status code 201 for successful creation");

        long responseTime = response.getTime();
        assertTrue(responseTime < 3000, "Response time should be less than 3000 ms");
        System.out.println("Response time: " + responseTime + " ms");
    }

    private void createAndValidateAutoAgreement(String id) {
        Response response = given()
                .contentType(ContentType.JSON)
                .post("/" + id);

        assertEquals(201, response.getStatusCode());
        AutoAgreement agreementResponse = response.as(AutoAgreement.class);
        assertNotNull(agreementResponse.getAutoAgreementId());
        System.out.println("Created Auto Agreement ID: " + agreementResponse.getAutoAgreementId());
    }
}