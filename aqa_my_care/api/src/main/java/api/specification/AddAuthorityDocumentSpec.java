package api.specification;

import constants.base.Constants;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class AddAuthorityDocumentSpec extends Specification {

    public static Response postAddAuthorityDocument(String newAuthorityDoc) {
        return given()
                .spec(requestSpec())
                .body(newAuthorityDoc)
                .when()
                .post(Constants.BaseConstants.BASE_URI_TEST.getValue() + Constants.UserServiceConstants.AUTHORITY.getValue())
                .then()
                .log().body()
                .log().status()
                .extract()
                .response();
    }
}
