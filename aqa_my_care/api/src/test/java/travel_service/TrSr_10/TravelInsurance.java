package travel_service.TrSr_10;

import constants.base.Constants;
import db.DataFromSQL;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

import java.util.*;

public class TravelInsurance {

  public final static String URL = (Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_TRAVEL_SERVICE.getValue() + "/api/v1/travel-service");

  // метод для оформления заявки туристической страховки (полученияе номера заявки)
  public String createInsurance() {
    Specifications.installSpecification(
        Specifications.requestSpecification(URL), Specifications.responseSpecificationCreated201());
    Map<String, Object> mapJson = new HashMap<>();
    mapJson.put("cancellation", "false");
    mapJson.put("accident", "false");
    mapJson.put("personalItem", "false");
    mapJson.put("apartment", "false");
    mapJson.put("pregnancyComplication", "false");
    mapJson.put("birthdate", "29-08-2001");
    mapJson.put("country", "Россия");
    mapJson.put("travelProgramType", "BASIC");
    mapJson.put("medicalCost", "true");
    mapJson.put("medicalTransportation", "true");
    mapJson.put("deathRepatriation", "true");
    mapJson.put("emergStomatology", "false");
    mapJson.put("transportCost", "false");
    mapJson.put("urgentMessages", "false");
    mapJson.put("lostDocuments", "false");
    mapJson.put("legalSupport", "false");
    mapJson.put("baggage", "false");
    mapJson.put("thirdLiability", "false");
    mapJson.put("observation", "false");
    mapJson.put("individualId", "1b2e8fef-06f7-4dc4-848b-b26dc5ebf789");
    mapJson.put("insuranceStatus", "PENDING");
    mapJson.put("sport", "Серфинг");
    mapJson.put("startDate", "01-09-2025");
    mapJson.put("endDate", "01-01-2026");
    mapJson.put("sumInsured", "150000");
    mapJson.put("cost", "2000");
    mapJson.put("instalment", "1 платёж");

    Response postResponse = RestAssured.given()
            .body(mapJson)
            .post("/travel-insurance")
            .then()
            .log().all()
            .extract().response();

    if (postResponse.getStatusCode() == HttpStatus.SC_CREATED) {
      return postResponse.jsonPath().getString("travelInsuranceId");
    }
      throw new RuntimeException("Failed to create insurance " + postResponse.getStatusCode());
  }

  // Метод для проверки insuranceId на null
  public String createAndValidateInsurance() {
    String insuranceId = createInsurance();
    Objects.requireNonNull(insuranceId, "TravelInsuranceId не должен быть null");
    return insuranceId;
  }

  // метод для продления полиса по страхованию путешествия
  public String renewAgreement(String travelInsuranceId) {
    Specifications.installSpecification(
        Specifications.requestSpecification(URL), Specifications.responseSpecificationCreated201());
    String renewalUrl = URL + "/travel-agreement/" + travelInsuranceId;
    Response postResponse2 = RestAssured.given()
            .post(renewalUrl)
            .then()
            .log().all()
            .extract().response();

    if (postResponse2.getStatusCode() == HttpStatus.SC_CREATED) {
      return postResponse2.jsonPath().getString("travelAgreementId");
    }
      throw new RuntimeException("Failed to create agreement " + postResponse2.getStatusCode());
  }

  // метод для удаления
  public void deleteInsuranceRecords(String travelInsuranceId, String travelAgreementId) {
    try {
      DataFromSQL.getDataAsString("BEGIN");

      if (travelAgreementId != null) {
      deleteRecord("DELETE FROM travel_service.travel_agreement WHERE travel_agreement_id = ?::uuid", travelAgreementId);
      }
      if (travelInsuranceId != null){
        deleteRecord("DELETE FROM travel_service.travel_insurance WHERE travel_insurance_id = ?::uuid",
                travelInsuranceId);
      }

      DataFromSQL.getDataAsString("COMMIT");
      } catch (Exception e) {

      DataFromSQL.getDataAsString("ROLLBACK");
      throw new RuntimeException("Error deleting insurance records", e);
      }
  }

  private void deleteRecord(String query, String id) {
    DataFromSQL.getDataAsString(query, id);
  }
}
