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
import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("Asur-2 негативные тесты")
@Feature("Create Auto Agreement ")
public class AutoAgreementNegative {

    @BeforeAll
    public static void setup() {

        RestAssured.baseURI = "http://172.17.1.36:7007";
        RestAssured.basePath = "/api/v1/auto-service/auto-agreement";
    }

    @Test
    @Description("Test creating an auto agreement with invalid ID")
    @Story("Create Auto Agreement with invalid data")
    public void testCreateAutoAgreementWithInvalidId() {
        String id = "";
        Response response = given()
                .contentType(ContentType.JSON)
                .post("/" + id);

        assertEquals(400, response.getStatusCode(), "Expected status code 400 for invalid ID");
    }

    @Test
    @Description("Test creating an auto agreement without ID")
    @Story("Create Auto Agreement with invalid data")
    public void testCreateAutoAgreementWithoutId() {
        Response response = given()
                .contentType(ContentType.JSON)
                .post("/");

        assertEquals(404, response.getStatusCode(), "Expected status code 404 for missing ID");
    }
}