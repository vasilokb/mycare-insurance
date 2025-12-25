package risksService.RkSr6_6;

import db.DataBaseConnection;
import db.DataFromSQL;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import travel_service.TrSr_8.Spercification;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PositiveRkSr6_6Test {
    private final static String URL = "http://172.17.1.36:7008/api/v1/risks-service/claims";

    @Test
    @DisplayName("Успешное отправление заявления на получение страховой выплаты по страхованию грузов")
    public void sendApplication(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecOK201());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa1671d1");
        mapJson.put("claimAmount", 1500000);
        mapJson.put("descriptionOfDamage", "Повреждение груза-автотест ");
        mapJson.put("dateOfIncident", "2024-06-15");

        List<Map<String, String>> documentsList = new ArrayList<>();
        Map<String, String> documentMap = new HashMap<>();
        documentMap.put("documentType", "PHOTOGRAPH");
        documentMap.put("documentName", "damage_photo.jpg");
        documentMap.put("documentUrl", "https://example.com/documents/damage_photo.jpg");

        documentsList.add(documentMap);
        mapJson.put("documents", documentsList);

        Response postResponse = RestAssured.given()
                .body(mapJson)
                .post("/cargo");

        String claimId = postResponse.jsonPath().getString("claimId");
        deleteClass.deleteClaimStatus(claimId);
    }
}
