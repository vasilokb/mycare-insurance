package http.client.TravelService.TrSr_5;

import api.specification.Specification;
import constants.base.Constants;
import db.DataFromSQL;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostAviationInsurance {

    private Response response;
    private String travelInsuranceId;

    public PostAviationInsurance postAviationInsurance(String requestBody) {
        response = given()
                .spec(Specification.requestSpec()) // Используем существующий метод
                .body(requestBody)
                .when()
                .post(Constants.AviationInsuranceConstants.AVIATION_INSURANCE_DEV.getValue());
        return this;
    }

    public PostAviationInsurance positiveCheck() {
        System.out.println(response.getBody().asString());
        response.then().statusCode(201);
        travelInsuranceId = response.jsonPath().get("travelInsuranceId");
        return this;
    }

    public PostAviationInsurance checkingRecordInDatabase() {
        String checkQuery = "SELECT 1 FROM travel_service.travel_insurance WHERE travel_insurance_id = '" + travelInsuranceId + "'";
        String result = DataFromSQL.getDataAsString(checkQuery);
        if(!result.isEmpty()) {
            Allure.addAttachment("Уведомление", "Запись создана в БД");
        } else {
            throw new AssertionError("Запись отсутствует в БД");
        }
        return this;
    }

    public PostAviationInsurance deleteTravelInsuranceFromDataBase() {
        String delQueryString = "DELETE FROM travel_service.travel_insurance WHERE travel_insurance_id = '" + travelInsuranceId + "'";
        String result = DataFromSQL.getDataAsString(delQueryString);
        if(!result.isEmpty()) {
            Allure.addAttachment("Уведомление", "Запись удалена из БД");
        } else {
            throw new AssertionError("Ошибка удаления записи");
        }
        return this;
    }

    public PostAviationInsurance negativeCheckWrongTravelInsuranceId() {
        System.out.println(response.getBody().asString());
        response.then().statusCode(400);
        return this;
    }

    public PostAviationInsurance negativeCheckWithoutSumInsurance() {
        System.out.println(response.getBody().asString());
        response.then().statusCode(400);
        return this;
    }

    public PostAviationInsurance negativeCheckWithoutRegistrationNumber() {
        System.out.println(response.getBody().asString());
        response.then().statusCode(400);
        return this;
    }

    public PostAviationInsurance negativeCheckWithoutOperatorName() {
        System.out.println(response.getBody().asString());
        response.then().statusCode(400);
        return this;
    }
}