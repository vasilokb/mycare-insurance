package http.client.UserService;

import api.specification.Specification;
import constants.base.Constants;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class GetDataOfAnIndividual {

    private Response response;

    public GetDataOfAnIndividual getDataOfAnIndividual() {
        response = given()
                .spec(Specification.requestSpec())
                .when()
                .get(Constants.UserServiceConstants.USER_SERVICE_USERS.getValue() + "2aba7a8e-aebf-4a3c-a143-a7218fad749a");
        return this;
    }

    public GetDataOfAnIndividual getDataOfAnIndividualInvalidId() {
        response = given()
                .spec(Specification.requestSpec())
                .when()
                .get(Constants.UserServiceConstants.USER_SERVICE_USERS.getValue() + "INVALID_USER_ID");
        return this;
    }

    public GetDataOfAnIndividual positiveCheck() {
        System.out.println(response.getBody().prettyPrint());
        response.then().statusCode(200);
        return this;
    }

    public GetDataOfAnIndividual negativeCheckInvalidUserId() {
        System.out.println(response.getBody().prettyPrint());
        response.then().statusCode(400);
        return this;
    }
}
