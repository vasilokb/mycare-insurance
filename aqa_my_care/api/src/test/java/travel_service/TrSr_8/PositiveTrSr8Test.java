package travel_service.TrSr_8;

import db.DataBaseConnection;
import db.DataFromSQL;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import static io.restassured.RestAssured.given;

public class PositiveTrSr8Test {

    private final static String URL = "http://172.17.1.36:7006/api/v1/travel-service/claims/";

    public String createStatment() {
        //метод чтобы создать запись
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecOK201());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("travelAgreementId", "54feb6c6-893f-4b20-81f0-b727bc1527a7");
        mapJson.put("claimAmount", 2000);
        mapJson.put("descriptionOfDamage", "Повреждение оборудования - тест");
        mapJson.put("dateOfIncident", "12-11-2024");

        List<Map<String, String>> documentsList = new ArrayList<>();
        Map<String, String> documentMap = new HashMap<>();
        documentMap.put("documentType", "PHOTOGRAPH");
        documentMap.put("documentUrl", "string");
        documentMap.put("documentName", "string");

        documentsList.add(documentMap);
        mapJson.put("documents", documentsList);

        Response postResponse = RestAssured.given()
                .body(mapJson)
                .post("submit-travel-health");

        if (postResponse.statusCode() == 201) {
            return postResponse.jsonPath().getString("travelClaimId");
        } else {
            throw new RuntimeException("Failed to create claim " + postResponse.getStatusCode());
        }
    }

    // метод для обновления
    public void updateClaimStatus(String travelClaimId, Map<String, String> mapJson) {
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecOK200());
        String fullURl = URL + travelClaimId + "/review";
        Response patchResponse = RestAssured.given()
                .body(mapJson)
                .patch(fullURl);
    }

    // метод для удаления
    public void deleteClaimStatus(String travelClaimId) {
        Connection connection = DataBaseConnection.getInstance().getConnection();

        String delTravelClaimDocumentID = "DELETE FROM travel_service.travel_claim_document WHERE travel_claim_id = '" + travelClaimId + "'";
        String delTravelClaimDocumentIDRes = DataFromSQL.getDataAsString(delTravelClaimDocumentID);


        String delTravelClaimID = "DELETE FROM travel_service.travel_claim WHERE travel_claim_id = '" + travelClaimId + "'";
        String delTravelClaimIDRes = DataFromSQL.getDataAsString(delTravelClaimID);
    }
}


