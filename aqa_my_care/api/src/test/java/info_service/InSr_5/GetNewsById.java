package info_service.InSr_5;

import static constants.base.Constants.BaseConstants.BASE_URI_INFO;
import static constants.base.Constants.InfoService.INFO_SERVICE_NEWS;
import static constants.base.Constants.PortsConstants.PORT_INFO_SERVICE;

import static specifications.Specifications.*;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;


public class GetNewsById {

    public static final String NEWS_ID = "9d17b9cc-bb8a-4db8-abf7-5b96ab726eab";
    public static final String URL = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + INFO_SERVICE_NEWS.getValue() + NEWS_ID);
    public static final String WRONG_ID = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + INFO_SERVICE_NEWS.getValue() + "9d17b9cc-bb8a-4db8-abf7-000000000000");
    public static final String WRONG_ID_FORMAT = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + INFO_SERVICE_NEWS.getValue() + 1243243);

    @Step("Успешное получение новости по id")
    public static Response successfulGetNewsById() {
        Response response = given()
                .spec(requestSpecification(URL))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение новости по ее id");
        return response;
    }

    @Step("Проверка наличия обязательных полей в ответе")
    public static Response ResponseContainsRequiredFields() {
        Response response = given()
                .spec(requestSpecification(URL))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Проверка наличия обязательных полей в ответе");
        return response;
    }

    @Step("Проверка, что обязательные поля непустые")
    public static Response requiredFieldsAreNotEmpty() {
        Response response = given()
                .spec(requestSpecification(URL))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Проверка, обязательные поля непустые");
        return response;
    }

    //Negative tests
    @Step("Получение новости с некорректным id")
    public static Response getNewsWithWrongId() {
        Response response = given()
                .spec(requestSpecification(WRONG_ID))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationNotFound404())
                .extract()
                .response();

        addResponseAttachments(null,response, "Получение новости с некорректным id");
        return response;
    }

    @Step("Получение новости с неверным форматом id")
    public static Response getNewsWithWrongIdFormat() {
        Response response = given()
                .spec(requestSpecification(WRONG_ID_FORMAT))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationBadRequest400())
                .extract()
                .response();

        addResponseAttachments(null,response, "Получение новости с неверным форматом id");
        return response;
    }

    @Step("Получение новости с некорректным методом - PUT")
    public static Response getNewsWithWrongMethod() {
        Response response = given()
                .spec(requestSpecification(URL))
                .log().all()
                .when()
                .put() //wrong method PUT
                .then()
                .spec(responseSpecificationMethodNotAllowed405())
                .extract()
                .response();

        addResponseAttachments(null,response, "Получение новости с некорректным методом - PUT");
        return response;
    }


    private static void addResponseAttachments(Map<String, Object> requestBody, Response response, String description) {
        if (requestBody != null) {
            Allure.addAttachment("Запрос", "application/json", requestBody.toString());
        } else {
            Allure.addAttachment("Запрос", "text/plain", "GET-запрос без тела");
        }
        Allure.addAttachment("URL", "text/plain", URL);
        Allure.addAttachment("Ответ (" + description + ")", "application/json", response.getBody().prettyPrint());
        Allure.addAttachment("Статус код", "text/plain", String.valueOf(response.getStatusCode()));
    }
}