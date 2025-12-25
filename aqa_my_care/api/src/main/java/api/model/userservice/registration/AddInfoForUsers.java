package api.model.userservice.registration;

import api.model.userservice.AddPhoneForCompanyRequest;
import api.specification.Specification;
import constants.base.Constants;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;

import static io.restassured.RestAssured.given;

public class AddInfoForUsers extends Specification {

    public synchronized Response userRegistration(JSONObject requestBody) {
        return given()
                .spec(requestSpec())
                .body(requestBody.toString())
                .when()
                .post(String.valueOf(Constants.UserServiceConstants.USER_REGISTRATION_DEV.getValue()))
                .then()
                .log().body()
                .log().status()
                .extract()
                .response();
    }

    public synchronized Response userAddNumber(String type, String number) {
        String jsonBody = String.format("{\"type\": \"%s\", \"phone\": \"%s\"}", type, number);
        String individualId = "/b8a4de83-eb76-4021-aa9e-124dcebb7f8f";
        String phonesParam = "/phones";
        return given()
                .spec(requestSpec())
                .contentType(ContentType.JSON)
                .body(jsonBody)
                .when()
                .post(Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA.getValue() + Constants.UserServiceConstants.USER_INDIVIDUALS.getValue() + individualId + phonesParam)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public synchronized Response companyAddNumber(AddPhoneForCompanyRequest request) {
        String individualId = "/d290f1ee-6c54-4b01-90e6-d701748f0851";
        return given()
                .spec(requestSpec())
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post(Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_USER_DATA.getValue() + Constants.UserServiceConstants.USER_COMPANY.getValue() + individualId)
                .then()
                .log().all()
                .extract()
                .response();
    }
}