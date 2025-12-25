package risksService.RkSr6_6;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import travel_service.TrSr_8.Spercification;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NegativeTestRkSr6_6 {
    private final static String URL = "http://172.17.1.36:7008/api/v1/risks-service/claims";

    @Test
    @DisplayName("Тест на пустой riskAgreementId")
    public void sendApplicationriskAgreementId(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", " ");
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
    @Test
    @DisplayName("Тест на невалидный riskAgreementId")
    public void sendApplicationEmptyRiskId(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "invalid-riskAgreementId");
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
    @Test
    @DisplayName("Тест на несуществующий riskAgreementId")
    public void sendApplicationRiskAgreementIdNo(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError404());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa167123");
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
    @Test
    @DisplayName("Отрицательный claimAmount") // не проходит
    public void sendApplicationClaimAmount(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa1671d1");
        mapJson.put("claimAmount", -1500000);
        mapJson.put("descriptionOfDamage", "Повреждение груза-автотест");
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
    @Test
    @DisplayName("Тест на пустой descriptionOfDamage") // не проходит
    public void sendApplicationDescriptionOfDamage(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa1671d1");
        mapJson.put("claimAmount", 1500000);
        mapJson.put("descriptionOfDamage", "");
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
    @Test
    @DisplayName("Тест на неправильный формат даты")
    public void sendApplicationDateOfIncident(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa1671d1");
        mapJson.put("claimAmount", 1500000);
        mapJson.put("descriptionOfDamage", "Повреждение груза-автотест");
        mapJson.put("dateOfIncident", "15-06-2024");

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
    @Test
    @DisplayName("Тест на пустой document")
    public void sendApplicationDocument(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa1671d1");
        mapJson.put("claimAmount", 1500000);
        mapJson.put("descriptionOfDamage", " ");
        mapJson.put("dateOfIncident", "2024-06-15");

        List<Map<String, String>> documentsList = new ArrayList<>();
        Map<String, String> documentMap = new HashMap<>();


        documentsList.add(documentMap);
        mapJson.put("documents", documentsList);

        Response postResponse = RestAssured.given()
                .body(mapJson)
                .post("/cargo");

        String claimId = postResponse.jsonPath().getString("claimId");
        deleteClass.deleteClaimStatus(claimId);
    }
    @Test
    @DisplayName("Пустые поля в documents")
    public void sendApplicationEmptyDocument(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, Object> mapJson = new HashMap<>();
        mapJson.put("riskAgreementId", "5d090991-7616-4088-96eb-283ffa1671d1");
        mapJson.put("claimAmount", -1500000);
        mapJson.put("descriptionOfDamage", "Повреждение груза-автотест");
        mapJson.put("dateOfIncident", "2024-06-15");

        List<Map<String, String>> documentsList = new ArrayList<>();
        Map<String, String> documentMap = new HashMap<>();
        documentMap.put("documentType", " ");
        documentMap.put("documentName", " ");
        documentMap.put("documentUrl", " ");

        documentsList.add(documentMap);
        mapJson.put("documents", documentsList);

        Response postResponse = RestAssured.given()
                .body(mapJson)
                .post("/cargo");

        String claimId = postResponse.jsonPath().getString("claimId");
        deleteClass.deleteClaimStatus(claimId);
    }
}
