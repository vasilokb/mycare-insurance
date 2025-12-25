package http.client.TravelService.TrSr_6;
import constants.base.Constants;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.matchesPattern;

public class PostAviationInsuranceContract {

    private static final String url = Constants.BaseConstants.BASE_URI_PROD.getValue() + Constants.PortsConstants.PORT_TRAVEL_SERVICE.getValue();
    private static final String uuidPattern = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$";

    public Response postAviationAgreement(String travelInsuranceId) {
        return RestAssured.given()
                .baseUri(url)
                .contentType(ContentType.JSON)
                .when()
                .post("/api/v1/travel-service/aviation-agreement/" + travelInsuranceId);
    }

    public void validAviationAgreementResponse( String travelInsuranceId, int expectedStatusCode) {
        Response response = postAviationAgreement(travelInsuranceId);
        response.then()
                .statusCode(expectedStatusCode)
                .body("travelAgreementId", matchesPattern(uuidPattern));
    }

    public void invalidAviationAgreementResponse( String travelInsuranceId, int expectedStatusCode) {
        Response response = postAviationAgreement(travelInsuranceId);
        response.then()
                .statusCode(expectedStatusCode)
                .body("message", equalTo("Неверный аргумент: Invalid UUID string: invalidId"));
    }
}