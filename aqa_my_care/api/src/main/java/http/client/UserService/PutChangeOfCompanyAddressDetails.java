package http.client.UserService;
import api.specification.Specification;
import constants.base.Constants;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PutChangeOfCompanyAddressDetails {
    private Response response;

    public PutChangeOfCompanyAddressDetails putChangeOfCompanyAddressDetailsPositive(String requestBody) {
        response = given()
                .spec(Specification.requestSpec())
                .body(requestBody)
                .when()
                .put(Constants.UserServiceConstants.USER_CLIENT_CHANGE_OF_COMPANY_ADDRESS_DETAILS.getValue() + "c40eba41-a69c-46d8-888e-4215e7504fad" + "/address");
        return this;
    }

    public PutChangeOfCompanyAddressDetails putChangeOfCompanyAddressDetailsNegative(String requestBody) {
        response = given()
                .spec(Specification.requestSpec())
                .body(requestBody)
                .when()
                .put(Constants.UserServiceConstants.USER_CLIENT_CHANGE_OF_COMPANY_ADDRESS_DETAILS.getValue() + "c40eba41-a69c-46d8-888e-4215e7504fae" + "/address");
        return this;
    }

    public PutChangeOfCompanyAddressDetails positiveCheck() {
        response.then().statusCode(200);
        return this;
    }

    public PutChangeOfCompanyAddressDetails negativeCheck() {
        response.then().statusCode(404);
        return this;
    }
}
