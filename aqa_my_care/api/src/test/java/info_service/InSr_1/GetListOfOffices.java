package info_service.InSr_1;

import io.qameta.allure.Step;

import static constants.base.Constants.BaseConstants.BASE_URI_INFO;
import static constants.base.Constants.InfoService.INFO_SERVICE_OFFICES;
import static constants.base.Constants.PortsConstants.PORT_INFO_SERVICE;
import static specifications.Specifications.*;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.Map;

public class GetListOfOffices {

    public static final String URL_INFO = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + INFO_SERVICE_OFFICES.getValue());
    public static final String INVALID_URL_WRONG_CITY = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + INFO_SERVICE_OFFICES.getValue());
    public static final String INVALID_URL = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue());

    @Step("Успешное получение списка офисов для Минска")
    public static Response successfulGetListOfOfficesMinsk() {
        Response response = given()
                .spec(requestSpecification(URL_INFO))
                .queryParam("cityName", "Минск")
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение списка офисов для Минска");
        return response;
    }


    @Step("Успешное получение списка офисов для Москвы")
    public static Response successfulGetListOfOfficesMoscow() {
        Response response = given()
                .spec(requestSpecification(URL_INFO))
                .queryParam("cityName", "Москва")
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение списка офисов для Москвы");
        return response;
    }

    @Step("Успешное получение списка офисов для Самары")
    public static Response successfulGetListOfOfficesSamara() {
        Response response = given()
                .spec(requestSpecification(URL_INFO))
                .queryParam("cityName", "Самара")
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение списка офисов для Самары");
        return response;
    }

    @Step("Получение списка офисов с некорректным URL")
    public static Response getListOfOfficesWithWrongURL() {
        Response response = given()
                .spec(requestSpecification(INVALID_URL))
                .queryParam("cityName", "Самара")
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

    @Step("Получение списка офисов для неправильного города")
    public static Response getListOfOfficesWithWrongCity() {
        Response response = given()
                .spec(requestSpecification(INVALID_URL_WRONG_CITY))
                .queryParam("cityName", "Витебск")
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationNotFound404())
                .extract()
                .response();

        addResponseAttachments(null, response, "Офис не найден");
        return response;
    }


    @Step("Получение списка офисов методом POST")
    public static Response getListOfOfficesWithWrongMethod() {
        Response response = given()
                .spec(requestSpecification(URL_INFO))
                .queryParam("cityName", "Самара")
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


