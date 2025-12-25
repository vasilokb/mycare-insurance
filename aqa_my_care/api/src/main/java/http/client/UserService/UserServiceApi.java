package http.client.UserService;

import api.model.userservice.PassportData;
import api.model.userservice.PassportUpdate;
import api.specification.Specification;
import constants.base.Constants;
import io.restassured.response.Response;

import java.util.UUID;

import static io.restassured.RestAssured.given;

public class UserServiceApi {
    public Response addUserPassportData (String userId, PassportData request) {
        return given()
                .spec(Specification.requestSpec())
                .body(request)
                .when()
                .patch(
                Constants.BaseConstants.BASE_URI_DEV.getValue()
                        + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue()
                        + Constants.UserServiceConstants.PASSPORT.getValue()
                        + "?userId=" + userId
                );
    }

    public Response patchUserPassportData (PassportUpdate request) {
         return given()
                .spec(Specification.requestSpec())
                .body(request)
                .when()
                .patch(
                        Constants.BaseConstants.BASE_URI_DEV.getValue()
                        + Constants.PortsConstants.PORT_USER_DATA_NEW.getValue()
                        + Constants.UserServiceConstants.PASSPORT_UPDATES.getValue());
    }

    public Response deleteUser(UUID userId) {
        return given()
                .spec(Specification.requestSpec())
                .when()
                .delete(Constants.UserServiceConstants.USER_SERVICE_USERS.getValue() + userId);
    }
}
