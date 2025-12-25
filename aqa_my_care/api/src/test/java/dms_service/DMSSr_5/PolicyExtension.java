package dms_service.DMSSr_5;

import constants.base.Constants;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import static specifications.Specifications.*;

import static io.restassured.RestAssured.given;
import java.util.Map;
import static constants.base.Constants.*;


public class PolicyExtension {

    public static final String URL_POLICY =(DMSServiceConstants.DMS_POLICY.getValue());
    public static final String INVALID_URL =(DMSServiceConstants.DMS_POLICY.getValue() + "/dms");


    @Step("Успешное продление полиса ДМС")
    public static Response successfulPolicyExtension() {
        Map<String, Object> policyData = PolicyExtensionData.getPolicyData();
        Response response = given()
                .spec(requestSpecification(URL_POLICY))
                .log().all()
                .body(policyData)
                .post()
                .then()
                .spec(responseSpecificationCreated201())
                .extract()
                .response();

        addResponseAttachments(policyData, response, "Успешное продление полиса");
        return response;
    }

    @Step("Проверка продления полиса с некорректным URL")
    public static Response policyExtensionWithWrongURL() {
        Map<String, Object> policyData = PolicyExtensionData.getPolicyData();

        Response response = given()
                .spec(requestSpecification(INVALID_URL))
                .log().all()
                .body(policyData)
                .post()
                .then()
                .spec(responseSpecificationNotFound404())
                .extract()
                .response();

        addResponseAttachments(policyData, response, "Некорректный URL");
        return response;
    }

    @Step("Проверка продления полиса с отсутствием обязательного поля")
    public static Response policyExtensionWithoutField(PolicyExtensionValidationsTypes.RequiredPolicyField field) {
        Map<String, Object> requestData = PolicyExtensionData.getWithoutFieldPolicyData(field.getFieldName());

        Response response = given()
                .spec(requestSpecification(URL_POLICY))
                .log().all()
                .body(requestData)
                .post()
                .then()
                .spec(responseSpecificationBadRequest400())
                .extract()
                .response();

        addResponseAttachments(requestData, response, "Отсутствует поле: " + field.getFieldName());
        return response;
    }

    @Step("Проверка продления полиса с некорректными параметрами")
    public static Response policyExtensionWithWrongParameters(PolicyExtensionValidationsTypes.InvalidPolicyField invalidData) {
        Map<String, Object> requestData = PolicyExtensionData.getInvalidPolicyData(invalidData);

        Response response = given()
                .spec(requestSpecification(URL_POLICY))
                .log().all()
                .body(requestData)
                .post()
                .then()
                .spec(responseSpecificationBadRequest400())
                .extract()
                .response();

        addResponseAttachments(requestData, response, "Некорректное значение для поля: " + invalidData.getFieldName());
        return response;
    }


    @Step("Проверка продления полиса с  пустым телом запроса")
    public static Response policyExtensionWithEmptyRequestBody() {
        Map<String, Object> emptyBody = PolicyExtensionData.getEmptyRequestBodyData();
        Response response = given()
                .spec(requestSpecification(URL_POLICY))
                .log().all()
                .body(emptyBody)
                .post()
                .then()
                .spec(responseSpecificationBadRequest400())
                .extract()
                .response();

        addResponseAttachments(Map.of(), response, "Пустое тело запроса");
        return response;
    }

    @Step("Проверка продления полиса с пустым полем")
    public static Response policyExtensionWithEmptyField(PolicyExtensionValidationsTypes.RequiredPolicyField field) {
        Map<String, Object> requestData = PolicyExtensionData.getWithEmptyFieldPolicyData(field.getFieldName());

        Response response = given()
                .spec(requestSpecification(URL_POLICY))
                .log().all()
                .body(requestData)
                .post()
                .then()
                .spec(responseSpecificationBadRequest400())
                .extract()
                .response();
        addResponseAttachments(requestData, response, "Пустое поле: " + field.getFieldName());
        return response;
    }

    private static void addResponseAttachments(Map<String, Object> requestBody, Response response, String description) {
        Allure.addAttachment("Запрос", "application/json", requestBody.toString());
        Allure.addAttachment("Ответ (" + description + ")", "application/json", response.getBody().prettyPrint());
        Allure.addAttachment("Статус код", "text/plain", String.valueOf(response.getStatusCode()));
    }
}

