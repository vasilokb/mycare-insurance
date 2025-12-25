package http.client.UserService;

import api.specification.Specification;
import constants.base.Constants;
import io.qameta.allure.Allure;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostRegistrationOfAnIndividual {

    private Response response;

    public PostRegistrationOfAnIndividual postRegistrationOfAnIndividual(String requestBody) {
        response = given()
                .spec(Specification.requestSpec())
                .body(requestBody)
                .when()
                .post(String.valueOf(Constants.UserServiceConstants.USER_REGISTRATION_INDIVIDUAL.getValue()));
                return this;
    }

    public PostRegistrationOfAnIndividual positiveCheck() {
        String responseBody = response.getBody().prettyPrint();
        Allure.addAttachment("JSON ответ на вызов эндпоинта " + Constants.UserServiceConstants.USER_REGISTRATION_INDIVIDUAL.getValue(), "application/json", responseBody.toString());
        response.then().statusCode(201);
        return this;
    }

    public PostRegistrationOfAnIndividual negativeCheckWithoutBirthDate() {
        String responseBody = response.getBody().prettyPrint();
        Allure.addAttachment("JSON ответа на вызов эндпоинта " + Constants.UserServiceConstants.USER_REGISTRATION_INDIVIDUAL.getValue() + " без обязательного поля дата рождения", "application/json", responseBody.toString());
        response.then().statusCode(400);
        return this;
    }

    public PostRegistrationOfAnIndividual negativeCheckRepeatRegistrationData() {
        String responseBody = response.getBody().prettyPrint();
        Allure.addAttachment("JSON ответа на вызов эндпоинта " + Constants.UserServiceConstants.USER_REGISTRATION_INDIVIDUAL.getValue() + " с повторной регистрацией с тем же телом запроса", "application/json", responseBody.toString());
        response.then().statusCode(409);
        return this;
    }
}
