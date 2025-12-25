package info_service.InSr_9;

import static constants.base.Constants.BaseConstants.BASE_URI_INFO;
import static constants.base.Constants.InfoService.INFO_SERVICE_FAQS;
import static constants.base.Constants.PortsConstants.PORT_INFO_SERVICE;

import static specifications.Specifications.*;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;


public class GetQuestionsAndAnswersBlock {

    public static final String baseURL = (BASE_URI_INFO.getValue() + PORT_INFO_SERVICE.getValue() + INFO_SERVICE_FAQS.getValue());

    @Step("Получение данных из блока Вопросы и Ответы без параметров")
    public static Response getQuestionsAndAnswersBlock() {
        Response response = given()
                .spec(requestSpecification(baseURL))
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200()) // ожидаем 200 OK
                .extract()
                .response();

        addResponseAttachments(null, response, "Получение данных из блока Вопросы и Ответы без параметров");
        return response;
    }


    @Step("Получение данных из блока Вопросы и Ответы по тегу = AUTO")
    public static Response getQuestionsAndAnswersBlockTagAuto() {
        Response response = given()
                .spec(requestSpecification(baseURL))
                .queryParam("tag", "AUTO")
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Получение данных из блока Вопросы и Ответы по тегу = AUTO");
        return response;
    }

    @Step("Получение данных из блока Вопросы и Ответы по тегу = DMS")
    public static Response getQuestionsAndAnswersBlockTagDms() {
        Response response = given()
                .spec(requestSpecification(baseURL))
                .queryParam("tag", "DMS")
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationOK200())
                .extract()
                .response();

        addResponseAttachments(null, response, "Получение данных из блока Вопросы и Ответы по тегу = DMS");
        return response;
    }


    //Negative tests
    @Step("Получение данных из блока Вопросы и Ответы c неверным форматом tag")
    public static Response getQuestionsAndAnswersBlockWithWrongTagFormat() {
        Response response = given()
                .spec(requestSpecification(baseURL))
                .queryParam("tag", 12346544)
                .log().all()
                .when()
                .get()
                .then()
                .spec(responseSpecificationBadRequest400())
                .extract()
                .response();

        addResponseAttachments(null,response, "Получение данных из блока Вопросы и Ответы c неверным форматом tag");
        return response;
    }


    @Step("Получение данных из блока Вопросы и Ответы c неверным методом = POST")
    public static Response getQuestionsAndAnswersBlockWithWrongMethod() {
        Response response = given()
                .spec(requestSpecification(baseURL))
                .log().all()
                .when()
                .post() //wrong method POST
                .then()
                .spec(responseSpecificationMethodNotAllowed405())
                .extract()
                .response();

        addResponseAttachments(null,response, "Получение данных из блока Вопросы и Ответы c неверным методом = POST");
        return response;
    }


    private static void addResponseAttachments(Map<String, Object> requestBody, Response response, String description) {
        if (requestBody != null) {
            Allure.addAttachment("Запрос", "application/json", requestBody.toString());
        } else {
            Allure.addAttachment("Запрос", "text/plain", "GET-запрос без параметров");
        }
        Allure.addAttachment("URL", "text/plain", baseURL);
        Allure.addAttachment("Ответ (" + description + ")", "application/json", response.getBody().prettyPrint());
        Allure.addAttachment("Статус код", "text/plain", String.valueOf(response.getStatusCode()));
    }

}
