package autoService7.AuSr7_1;

import autoService7.AuSr7_2.AuSrPositiveTest7_2;
import db.DataBaseConnection;
import db.DataFromSQL;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import travel_service.TrSr_8.Spercification;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateOperations_7_1 {
    private static final String BASE_URL = "http://172.17.1.36:7007/api/v1/auto-service";

    public String createNewClaim(){
        Spercification.installSpecification(Spercification.requestSpec(BASE_URL), Spercification.responseSpecOK201());// метод для создания заявки(POST) принимает тело
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("autoAgreementId", "b11775bc-ad21-436a-8a42-c7e3852d6c44");
        mapJson.put("claimAmount", 1234567.89);
        mapJson.put("descriptionOfDamage", "Честный водитель врезался - автотест");
        mapJson.put("dataOfAccident", "10-12-2024");

        List<Map<String, String>> docList = new ArrayList<>();
        Map<String, String> docMap = new HashMap<>();
        docMap.put("documentType", "PHOTOGRAPH");
        docMap.put("documentName", "damage_photo_1.jpg");
        docMap.put("documentUrl", "https://example.com/documents/damage_photo_1.jpg");
        docList.add(docMap);
        mapJson.put("documents", docList);

        Response postResponse = RestAssured.given()
                .body(mapJson)
                .post("/claims/submit-autoinsurance"); // отправка
        if(postResponse.statusCode() == 201){
            return postResponse.jsonPath().getString("claimId"); // извлекаем claimId и возвращаем его, если строка создалась
        }else {
            throw new RuntimeException("Failed to create claim " + postResponse.getStatusCode());
        }
    }

    // метод для обновления
    public void updateClaimStatus(String claimId, Map<String, String> mapJson){
        Spercification.installSpecification(Spercification.requestSpec(BASE_URL), Spercification.responseSpecOK200());
        String fullUrl = BASE_URL + "/claims/" + claimId + "/review";
        Response patchResponse = RestAssured.given()
                .body(mapJson)
                .patch(fullUrl);
    }
    // метод для удаления
    public void deleteClaimStatus(String claimId){
        // Удаление документов
        String delQueryStringDoc = "DELETE FROM auto_service.auto_claim_document WHERE claim_id = '" + claimId + "'";
        String delQueryStringDocRes = DataFromSQL.getDataAsString(delQueryStringDoc);
        // Удаление заявки
        String delQueryStringClaim = "DELETE FROM auto_service.auto_insurance_claim WHERE claim_id = '" + claimId + "'";
        String delQueryStringClaimRes = DataFromSQL.getDataAsString(delQueryStringClaim);
    }
}
