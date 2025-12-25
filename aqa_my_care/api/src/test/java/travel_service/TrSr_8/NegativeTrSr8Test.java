package travel_service.TrSr_8;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NegativeTrSr8Test {
    private final static String URL = "http://172.17.1.36:7006/api/v1/travel-service";

    @Test
    @DisplayName("Неверный формат travelClaimId")
    public void testUpdateClaimStatusWithInvalidtravelTravelClaimId(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", "APPROVED");
        mapJson.put("reasonForRejection", " ");

        String fullUrl = URL + "/claims/" + "invalid-claim" + "/review";

        Response patchResponse = RestAssured.given()
                .body(mapJson)
                .patch(fullUrl);
    }
    @Test
    @DisplayName("Несуществующий travelClaimId")
    public void testUpdateClaimStatusWithNonExistentTravelClaimId(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError404());
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", "APPROVED");
        mapJson.put("reasonForRejection", " ");

        String fullUrl = URL + "/claims/" + "9489dc15-4a16-4f86-96ff-f36506538123" + "/review";

        Response patchResponse = RestAssured.given()
                .body(mapJson)
                .patch(fullUrl);
    }
    @Test
    @DisplayName("Незаполнено обязательное поле")
    public void testUpdateClaimStatusEmptyTravelClaimId(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", " ");
        mapJson.put("reasonForRejection", " ");

        String fullUrl = URL + "/claims/" + "9489dc15-4a16-4f86-96ff-f36506538b8e" + "/review";

        Response patchResponse = RestAssured.given()
                .body(mapJson)
                .patch(fullUrl);
    }
    @Test
    @DisplayName("Несуществующий travelClaimId")
    public void testInvalidClaimStatusValue(){
        Spercification.installSpecification(Spercification.requestSpec(URL), Spercification.responseSpecError400());
        Map<String, String> mapJson = new HashMap<>();
        mapJson.put("claimStatus", "INVALID_STATUS");
        mapJson.put("reasonForRejection", " ");

        String fullUrl = URL + "/claims/" + "9489dc15-4a16-4f86-96ff-f36506538b8e" + "/review";

        Response patchResponse = RestAssured.given()
                .body(mapJson)
                .patch(fullUrl);
    }

}
