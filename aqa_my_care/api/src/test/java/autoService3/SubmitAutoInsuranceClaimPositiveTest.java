package autoService3;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.*;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Auto Service")
@Feature("Submit Auto Insurance Claim")
@Owner("Прокопьева Регина")
@Link(value = "MYCR-2939", url = "https://jira.astondevs.ru/browse/MYCR-2939")
public class SubmitAutoInsuranceClaimPositiveTest {
    private final String ENDPOINT = "/api/v1/auto-service/claims/submit-autoinsurance";
    private final File imageFile = new File("src/test/resources/files/damage_photo_1.jpg");
    @Test
    @Story("Позитивный сценарий")
    @DisplayName("201 - Успешная отправка заявления на страховые выплаты")
    @Description("Ожидается 201 и бинарный файл в ответе")
    public void submitAutoInsuranceClaimSuccess() {
        String validJson = """
                    {
                        "autoAgreementId": "2a65b03a-16de-43ad-8cd9-ee3743c3f626",
                        "claimAmount": 10000,
                        "descriptionOfDamage": "Водитель ВАЗ-2106 (клиент MyCare) в состоянии алкогольного опьянения не справился с управлением и съехал в кювет, повреждена ЛКТ",
                        "dataOfAccident": "10-12-2024",
                        "documentList": [
                            {
                                "documentType": "PHOTOGRAPH",
                                "documentName": "damage_photo_1.jpg"
                            }
                        ]
                    }
                """;

        byte[] responseBytes =
                given()
                        .spec(ApiTestUtils.getRequestSpec())
                        .contentType(ContentType.MULTIPART)
                        .multiPart("documentList", imageFile, "image/jpeg")
                        .multiPart("autoClaim", validJson, "application/json")
                        .when()
                        .post(ENDPOINT)
                        .then()
                        .log().all()
                        .statusCode(201)
                        .contentType("application/json")
                        .extract().asByteArray();
        assertNotNull(responseBytes);
        assertTrue(responseBytes.length > 0, "Файл не должен быть пустым");
    }

}


