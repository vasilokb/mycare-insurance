package http.client.DMSService;

import api.specification.Specification;
import constants.base.Constants;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GetDMSSr10ReceivingAListOfApplicationsForPayments {

    private Response response;

    public GetDMSSr10ReceivingAListOfApplicationsForPayments getDMSSr10() {
        response = given()
                .spec(Specification.requestSpec())
                .when()
                .queryParam("individualId", "3fa85f64-5717-4562-b3fc-2c963f66afa9")
                .get(String.valueOf(Constants.DMSServiceConstants.DMS_SERVICE_RECEIVING_A_LIST_OF_APPLICATIONS_FOR_PAYMENTS.getValue()));
        return this;
    }

    public GetDMSSr10ReceivingAListOfApplicationsForPayments getDMSSr10InvalidId() {
        response = given()
                .spec(Specification.requestSpec())
                .when()
                .queryParam("individualId", "3fa85f64-5717-4562-b3fc-2c963f66afa1")
                .get(String.valueOf(Constants.DMSServiceConstants.DMS_SERVICE_RECEIVING_A_LIST_OF_APPLICATIONS_FOR_PAYMENTS.getValue()));
        return this;
    }

    public GetDMSSr10ReceivingAListOfApplicationsForPayments positiveCheck() {
        response.then().statusCode(200);
        response.getBody().prettyPrint();
        return this;
    }

    public GetDMSSr10ReceivingAListOfApplicationsForPayments negativeCheck() {
        response.then().statusCode(404);
        response.getBody().prettyPrint();
        return this;
    }
}
