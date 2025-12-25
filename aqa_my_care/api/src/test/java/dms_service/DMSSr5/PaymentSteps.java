package dms_service.DMSSr5;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import utils.ApiTestUtils;
import utils.ErrorResponse;

import static io.restassured.RestAssured.given;

public class PaymentSteps {
    public static String sendValidRequest(NewPaymentRequest request) {
        return given()
                .spec(ApiTestUtils.getRequestSpec())
                .contentType("application/json")
                .body(request)
                .log().all()
                .when()
                .post("/api/v1/dms-service/claims/new-payment")
                .then()
                .log().all()
                .statusCode(201)
                .extract().asString();
    }


    public static ErrorResponse sendInvalidRequest(NewPaymentRequest request) {
        return given()
                .spec(ApiTestUtils.getRequestSpec())
                .contentType("application/json")
                .body(request)
                .log().all()
                .when()
                .post("/api/v1/dms-service/claims/new-payment")
                .then()
                .log().all()
                .statusCode(400)
                .extract().as(ErrorResponse.class);
    }


    public static void sendWrongMethodRequest() {
        given()
                .spec(ApiTestUtils.getRequestSpec())
                .log().all()
                .when()
                .get("/api/v1/dms-service/claims/new-payment")
                .then()
                .log().all()
                .statusCode(405);
    }
}
