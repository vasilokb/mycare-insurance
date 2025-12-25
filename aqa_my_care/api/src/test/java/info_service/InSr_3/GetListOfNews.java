package info_service.InSr_3;

import io.qameta.allure.Step;

import static constants.base.Constants.BaseConstants.BASE_URI_INFO;
import static constants.base.Constants.PortsConstants.PORT_INFO_SERVICE;
import static specifications.Specifications.*;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class GetListOfNews {

    public static final String URL_INFO_NEWS = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + "/api/v1/info-service-new/news/two-latest-news");
    public static final String INVALID_URL_NEWS = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + "/api/v1/info-service-new/news/two-latest-news" + "/info");

    @Step("Успешное получение списка новостей")
    public static Response successfulGetListOfNews() {
        Response response = given()
                .spec(requestSpecification(URL_INFO_NEWS))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение списка новостей");
        return response;
    }

    @Step("Получение списка новостей с некорректным URL")
    public static Response getListOfNewsWithWrongURL() {
        Response response = given()
                .spec(requestSpecification(INVALID_URL_NEWS))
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

    @Step("Получение списка новостей методом POST")
    public static Response getListOfNewsWithWrongMethod() {
        Response response = given()
                .spec(requestSpecification(URL_INFO_NEWS))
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
