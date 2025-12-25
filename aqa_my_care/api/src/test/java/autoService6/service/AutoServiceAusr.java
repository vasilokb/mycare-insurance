package autoService6.service;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AutoServiceAusr {
    private static final String BASE_URL = "http://172.17.1.36:7007/api/v1/auto-service/auto-agreement/";

    public Response testSuccessfulRenewal(Object requestBody, String id) {
        return given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .log().all()
                .when()
                .post(BASE_URL + id + "/renew");
    }

    public Response testRenewalWithoutAuth(Object requestBody, String autoAgreementId) {
        return given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .log().all()
                .when()
                .post(BASE_URL + autoAgreementId + "/renew");
    }
}