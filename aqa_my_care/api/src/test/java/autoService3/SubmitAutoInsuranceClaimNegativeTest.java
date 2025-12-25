package autoService3;

import io.qameta.allure.*;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.File;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Auto Service")
@Feature("Submit Auto Insurance Claim")
@Owner("Прокопьева Регина")
@Link(value = "MYCR-2939", url = "https://jira.astondevs.ru/browse/MYCR-2939")
public class SubmitAutoInsuranceClaimNegativeTest {
    private final String ENDPOINT = "/api/v1/auto-service/claims/submit-autoinsurance";
    private final File imageFile = new File("src/test/resources/files/damage_photo_1.jpg");

    @Test
    @Story("Ошибка 400")
    @DisplayName("400 - Пустой autoAgreementId")
    public void submitAutoInsuranceClaimEmptyAgreementId() {
        String invalidJson = """
            {
                "autoAgreementId": "",
                "claimAmount": 10000,
                "descriptionOfDamage": "Отсутствует ID",
                "dataOfAccident": "10-12-2024",
                "documentList": [
                    {
                        "documentType": "PHOTOGRAPH",
                        "documentName": "damage_photo_1.jpg"
                    }
                ]
            }
        """;

        ErrorResponse error =
                given()
                        .spec(ApiTestUtils.getRequestSpec())
                        .contentType(ContentType.MULTIPART)
                        .multiPart("documentList", imageFile, "image/jpeg")
                        .multiPart("autoClaim", invalidJson, "application/json")
                        .when()
                        .post(ENDPOINT)
                        .then()
                        .log().all()
                        .statusCode(400)
                        .extract().as(ErrorResponse.class);
        assertEquals(400, error.getStatus());
        assertNotNull(error.getMessage(),"Сообщение об ошибке не должно быть null");
        assertFalse(error.getMessage().toLowerCase().contains("agreement"));
    }

    @Test
    @Story("Ошибка 400")
    @DisplayName("400 - Неверный формат даты")
    public void submitAutoInsuranceClaimInvalidDate() {
        String invalidDateJson = """
            {
                "autoAgreementId": "2a65b03a-16de-43ad-8cd9-ee3743c3f626",
                "claimAmount": 10000,
                "descriptionOfDamage": "Неверный формат даты",
                "dateOfAccident": "2026/12/10",
                "documentList": [
                    {
                        "documentType": "PHOTOGRAPH",
                        "documentName": "damage_photo_1.jpg"
                    }
                ]
            }
        """;

        ErrorResponse error =
                given()
                        .spec(ApiTestUtils.getRequestSpec())
                        .contentType(ContentType.MULTIPART)
                        .multiPart("documentList", imageFile, "image/jpeg")
                        .multiPart("autoClaim", invalidDateJson, "application/json")
                        .when()
                        .post(ENDPOINT)
                        .then()
                        .log().all()
                        .statusCode(400)
                        .extract().as(ErrorResponse.class);
        assertEquals(400, error.getStatus());
        assertNotNull(error.getMessage(),"Сообщение об ошибке не должно быть null");
        assertFalse(error.getMessage().toLowerCase().contains("date"));
    }

    @Test
    @Story("Ошибка 400")
    @DisplayName("400 - Пустой claimAmount")
    public void submitAutoInsuranceClaimAmount() {
        String invalidJson = """
            {
                "autoAgreementId": "2a65b03a-16de-43ad-8cd9-ee3743c3f626",
                "claimAmount": null ,
                "descriptionOfDamage": "Отсутствует ID",
                "dataOfAccident": "10-12-2024",
                "documentList": [
                    {
                        "documentType": "PHOTOGRAPH",
                        "documentName": "damage_photo_1.jpg"
                    }
                ]
            }
        """;

        ErrorResponse error =
                given()
                        .spec(ApiTestUtils.getRequestSpec())
                        .contentType(ContentType.MULTIPART)
                        .multiPart("documentList", imageFile, "image/jpeg")
                        .multiPart("autoClaim", invalidJson, "application/json")
                        .when()
                        .post(ENDPOINT)
                        .then()
                        .log().all()
                        .statusCode(400)
                        .extract().as(ErrorResponse.class);
        assertEquals(400, error.getStatus());
        assertNotNull(error.getMessage(),"Сообщение об ошибке не должно быть null");
        assertFalse(error.getMessage().toLowerCase().contains("amount"));
    }

    @Test
    @Story("Ошибка 400")
    @DisplayName("400 - Пустой descriptionOfDamage")
    public void submitAutoInsurancedescriptionOfDamage() {
        String invalidJson = """
            {
                "autoAgreementId": "2a65b03a-16de-43ad-8cd9-ee3743c3f626",
                "claimAmount": 1000000,
                "descriptionOfDamage": "",
                "dataOfAccident": "10-12-2024",
                "documentList": [
                    {
                        "documentType": "PHOTOGRAPH",
                        "documentName": "damage_photo_1.jpg"
                    }
                ]
            }
        """;

        ErrorResponse error =
                given()
                        .spec(ApiTestUtils.getRequestSpec())
                        .contentType(ContentType.MULTIPART)
                        .multiPart("documentList", imageFile, "image/jpeg")
                        .multiPart("autoClaim", invalidJson, "application/json")
                        .when()
                        .post(ENDPOINT)
                        .then()
                        .log().all()
                        .statusCode(400)
                        .extract().as(ErrorResponse.class);
        assertEquals(400, error.getStatus());
        assertNotNull(error.getMessage(),"Сообщение об ошибке не должно быть null");
        assertFalse(error.getMessage().toLowerCase().contains("amount"));
    }
}


