package autoService7;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NegativeTestAuSr7 {

    private static final String BASE_URL = "http://172.17.1.36:7007/api/v1/auto-service";
    @Test
    @DisplayName("Неверный формат claimId")
    public void testUpdateClaimStatusWithInvalidClaimId() {
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", "REJECTED");
        mapJson.put("reasonForRejection", "Предоставлены фальшивые документы");

        String fullUrl = BASE_URL + "/claims/" + "invalid-claim" + "/review";

        Response patchResponse = RestAssured.given()
                .contentType("application/json")
                .body(mapJson)
                .patch(fullUrl);

        // Проверка успешного обновления
        assertEquals(400, patchResponse.statusCode(), "Ожидался статус 400 для неверного формата claimId");
    }

    @Test
    @DisplayName("Несуществующий claimId")
    public void testUpdateClaimStatusWithNonExistentClaimId() {
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", "REJECTED");
        mapJson.put("reasonForRejection", "Предоставлены фальшивые документы");

        String fullUrl = BASE_URL + "/claims/" + "718ef06c-3342-4bff-8712-c23c72e1e123" + "/review";

        Response patchResponse = RestAssured.given()
                .contentType("application/json")
                .body(mapJson)
                .patch(fullUrl);

        assertEquals(404, patchResponse.statusCode(), "Ожидался статус 404 для несуществующего claimId");
    }
    @Test
    @DisplayName("Незаполнено обязательное поле")
    public void testUpdateClaimStatusWithEmptyClaimId() {
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", " ");
        mapJson.put("reasonForRejection", "Предоставлены фальшивые документы");

        String fullUrl = BASE_URL + "/claims/" + "718ef06c-3342-4bff-8712-c23c72e1eb6e" + "/review";

        Response patchResponse = RestAssured.given()
                .contentType("application/json")
                .body(mapJson)
                .patch(fullUrl);

        assertEquals(400, patchResponse.statusCode(), "Ожидался статус 400 для пустого поля claimStatus");
    }
    @Test
    @DisplayName("Некорректное значение для статуса заявки")
    public void testInvalidClaimStatusValue() {
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", "INVALID_STATUS");
        mapJson.put("reasonForRejection", "Предоставлены фальшивые документы");

        String fullUrl = BASE_URL + "/claims/" + "718ef06c-3342-4bff-8712-c23c72e1eb6e" + "/review";

        Response patchResponse = RestAssured.given()
                .contentType("application/json")
                .body(mapJson)
                .patch(fullUrl);

        assertEquals(400, patchResponse.statusCode(), "Ожидался статус 400 для некорректного значения для статуса заявки");
    }
}
