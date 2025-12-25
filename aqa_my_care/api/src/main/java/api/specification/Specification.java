package api.specification;

import constants.base.Constants;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public class Specification {

    public static RequestSpecification requestSpec() {
        return given()
                .log().uri()
                .log().method()
                .log().headers()
                .log().body()
                .contentType(ContentType.JSON)
                .baseUri(String.valueOf(Constants.BaseConstants.BASE_URI_DEV.getValue()));
    }
}