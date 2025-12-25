package propertyService.PrSr_7_18;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Map;

import static constants.base.Constants.BaseConstants.BASE_URI_PROPERTY;
import static constants.base.Constants.PortsConstants.PORT_PROPERTY_SERVICE;
import static constants.base.Constants.PropertyServiceConstants.PROPERTY_SERVICE_POLICIES;
import static io.restassured.RestAssured.given;
import static specifications.Specifications.*;

public class GetListOfPolicies {

    public static final String URL_PROPERTY = (BASE_URI_PROPERTY.getValue() + PORT_PROPERTY_SERVICE.getValue() + PROPERTY_SERVICE_POLICIES.getValue() + "/789e4567-e89b-12d3-a456-426614174007");
    public static final String INVALID_URL_PROPERTY = (BASE_URI_PROPERTY.getValue() + PORT_PROPERTY_SERVICE.getValue() + PROPERTY_SERVICE_POLICIES.getValue());
    public static final String URL_PROPERTY_INVALID_ID = (BASE_URI_PROPERTY.getValue() + PORT_PROPERTY_SERVICE.getValue() + PROPERTY_SERVICE_POLICIES.getValue() + "/000e4567-e89b-12d3-a456-426614174007");

    @Step("Успешное получение списка полисов по id")
    public static Response successfulGetListOfPolicies() {
        Response response = given()
                .spec(requestSpecification(URL_PROPERTY))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Успешное получение списка полисов по id");
        return response;
    }

    @Step("Получения списка полисов с неверным URL")
    public static Response getListOfPoliciesWithInvalidUrl() {
        Response response = given()
                .spec(requestSpecification(INVALID_URL_PROPERTY))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationNotFound404())
                .extract()
                .response();

        addResponseAttachments(null, response, "Попытка получения с неверным URL");
        return response;
    }

    @Step("Получения списка полисов с неправильным методом - POST")
    public static Response getListOfPoliciesWithWrongMethod() {
        Response response = given()
                .spec(requestSpecification(URL_PROPERTY))
                .log().all()
                .when()
                .post()
                .then()
                .spec(responseSpecificationMethodNotAllowed405())
                .extract()
                .response();

        addResponseAttachments(null, response, "Попытка получения с неправильным методом");
        return response;
    }

    @Step("Получения списка полисов с неправильным ID")
    public static Response getListOfPoliciesWithInvalidId() {
        Response response = given()
                .spec(requestSpecification(URL_PROPERTY_INVALID_ID))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationNotFound404())
                .extract()
                .response();

        addResponseAttachments(null, response, "Попытка получения с неправильным ID");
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

