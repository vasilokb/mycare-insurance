package auto_service_AuSr_1;

import constants.base.Constants;
import db.DataFromSQL;
import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.apache.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class AutoInsurance {

  public final static String URL = (Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_AUTO_SERVICE.getValue() + "/api/v1/auto-service");

  // метод для отправки заявления на оформление полиса по страхованию авто
  public static String createAutoInsurance() {
    RequestSpecification requestSpec = Specifications.requestSpecification(URL);
    ResponseSpecification responseSpec = Specifications.responseSpecificationCreated201();

    Map<String, Object> root = getStringObjectMap();

    Response postResponse =
        RestAssured.given()
            .spec(requestSpec)
            .log()
            .all()
            .body(root)
            .post("/auto-insurance")
            .then()
            .log()
            .all()
            .spec(responseSpec)
            .extract()
            .response();

    String responseBody = postResponse.getBody().asString();
    System.out.println("Response JSON: " + responseBody);

    int statusCode = postResponse.getStatusCode();

    Allure.addAttachment("Response Details", "text/plain",
            "Status Code: " + statusCode + "\nResponse Body: " + responseBody);

    if (statusCode == HttpStatus.SC_CREATED) {
      return postResponse.jsonPath().getString("autoInsuranceId");
    } else {
      throw new RuntimeException(
          "Failed to create insurance. Status code: "
              + postResponse.getStatusCode()
              + ", Response: "
              + postResponse.getBody().asString());
    }
  }

  static Map<String, Object> getStringObjectMap() {
    Map<String, Object> auto = new HashMap<>();
    auto.put("autoRegNumber", "А007КС");
    auto.put("registered", true);
    auto.put("registeredCity", "Минск");
    auto.put("pts", "11SR000001");
    auto.put("vin", "1032ER1G65WE4HG6E");
    auto.put("category", "CAR");
    auto.put("brand", "Audi");
    auto.put("model", "A5");
    auto.put("year", 2019);
    auto.put("modification", "Лифтбек");
    auto.put("power", 550);

    Map<String, Object> autoInsurance = new HashMap<>();
    autoInsurance.put("individualId", "1b2e8fef-06f7-4dc4-848b-b26dc5ebf778");
    autoInsurance.put("insuranceStatus", "PENDING");
    autoInsurance.put("sumInsured", 500000.00);
    autoInsurance.put("cost", 5000.00);
    autoInsurance.put("insuranceType", "OSAGO");
    autoInsurance.put("startDate", "01-12-2025");
    autoInsurance.put("endDate", "01-12-2026");
    autoInsurance.put("paymentFrequency", "ONCE_IN_TWELVE_MONTHS");
    autoInsurance.put("paymentSum", 5000.00);

    Map<String, Boolean> autoProgram = new HashMap<>();
    autoProgram.put("trafficAccident", true);
    autoProgram.put("autoTheft", true);
    autoProgram.put("vandalism", true);
    autoProgram.put("fire", true);
    autoProgram.put("disaster", true);
    autoProgram.put("fallingObjects", true);
    autoProgram.put("animalCollision", true);
    autoProgram.put("responsibility", true);

    Map<String, Object> root = new HashMap<>();
    root.put("auto", auto);
    root.put("autoProgram", autoProgram);
    root.put("autoInsurance", autoInsurance);
    return root;
  }

  // Метод для проверки autoInsuranceId на null
  public String createAndValidateAutoInsurance() {
    String autoInsuranceId = createAutoInsurance();
    Objects.requireNonNull(autoInsuranceId, "AutoInsuranceId не должен быть null");
    return autoInsuranceId;
  }

  // Метод для получения autoProgramId
  public String getAutoProgramIdByAutoInsuranceId(String autoInsuranceId) {
    String query = "SELECT auto_program_id FROM auto_service.auto_insurance WHERE auto_insurance_id = ?::uuid";
    String result = DataFromSQL.getDataAsString(query, autoInsuranceId);
    return result.split("\t")[0];
  }

  // Метод для получения autoId
  public String getAutoIdByAutoInsuranceId(String autoInsuranceId) {
    String query = "SELECT auto_id FROM auto_service.auto_insurance WHERE auto_insurance_id = ?::uuid";
    String result = DataFromSQL.getDataAsString(query, autoInsuranceId);
    return result.split("\t")[0];
  }

  // Удаление записей
  public void deleteIds(String autoInsuranceId) {
    try {
      String autoProgramId = getAutoProgramIdByAutoInsuranceId(autoInsuranceId);
      String autoId = getAutoIdByAutoInsuranceId(autoInsuranceId);
      System.out.println("autoProgramId: " + autoProgramId);
      System.out.println("autoId: " + autoId);

      String deleteInsuranceQuery = "DELETE FROM auto_service.auto_insurance WHERE auto_insurance_id = ?::uuid";
      String  deleteProgramQuery = "DELETE FROM auto_service.auto_program WHERE auto_program_id = ?::uuid";
      String deleteAutoQuery = "DELETE FROM auto_service.auto WHERE auto_id = ?::uuid";

      DataFromSQL.getDataAsString("BEGIN");
      DataFromSQL.getDataAsString(deleteInsuranceQuery, autoInsuranceId);
      DataFromSQL.getDataAsString(deleteProgramQuery, autoProgramId);
      DataFromSQL.getDataAsString(deleteAutoQuery, autoId);

    } catch (Exception e) {
      DataFromSQL.getDataAsString("ROLLBACK");
      throw new RuntimeException("Ошибка при удалении записей", e);
    }
  }
}
