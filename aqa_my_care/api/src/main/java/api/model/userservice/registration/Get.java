package api.model.userservice.registration;

import api.specification.Specification;
import constants.base.Constants;

import static io.restassured.RestAssured.given;

public class Get extends Specification {
    //не реализовано - отсутствует документация
/*    public Response checkingRegistrationStatus(String mobilePhone) {
        return given()
                .spec(requestSpec())
                .when()
                .get(mobilePhone)
                .then()
                .log().body()
                .log().status()
                .extract()
                .response();
    }*/

    public synchronized String getUserInformation(String userId) {
        return given()
                .spec(requestSpec())
                .when()
                .get(Constants.UserServiceConstants.USER_INFORMATION_DEV.getValue() + userId)
                .then()
                .log().body()
                .log().status()
                .extract()
                .asString();
    }
}