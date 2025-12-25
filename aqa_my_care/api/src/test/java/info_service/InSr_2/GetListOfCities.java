package info_service.InSr_2;

import io.qameta.allure.Step;

import static constants.base.Constants.BaseConstants.BASE_URI_INFO;
import static constants.base.Constants.PortsConstants.PORT_INFO_SERVICE;
import static specifications.Specifications.*;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.Map;

public class GetListOfCities {

    public static final String URL_INFO = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + "/api/v1/info-service-new/cities");
    public static final String INVALID_URL = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + "/api/v1/info-service-new/cities" + "/info");

    @Step("Успешное получение списка городов")
    public static Response successfulGetListOfCities() {
        Response response = given()
                .spec(requestSpecification(URL_INFO))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение списка городов");
        return response;
    }

    @Step("Получение списка городов с некорректным URL")
    public static Response getListOfCitiesWithWrongURL() {
        Response response = given()
                .spec(requestSpecification(INVALID_URL))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationNotFound404())
                .extract()
                .response();

        addResponseAttachments(null, response, "Некорректный URL");
        return response;
    }

    @Step("Получение списка городов методом POST")
    public static Response getListWithWrongMethod() {
        Response response = given()
                .spec(requestSpecification(URL_INFO))
                .log().all()
                .when()
                .post()
                .then()
                .spec(responseSpecificationMethodNotAllowed405())
                .extract()
                .response();

        addResponseAttachments(null, response, "Метод не разрешен");
        return response;
    }

    private static void addResponseAttachments(Map<String, Object> requestBody, Response response, String description) {
        if (requestBody != null) {
            Allure.addAttachment("Запрос", "application/json", requestBody.toString());
        } else {
            Allure.addAttachment("Запрос", "text/plain", "GET-запрос без тела");
        }
        Allure.addAttachment("Ответ (" + description + ")", "application/json", response.getBody().prettyPrint());
        Allure.addAttachment("Статус код", "text/plain", String.valueOf(response.getStatusCode()));
    }
}

