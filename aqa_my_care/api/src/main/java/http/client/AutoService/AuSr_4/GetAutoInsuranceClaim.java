package http.client.AutoService.AuSr_4;

import constants.base.Constants;
import http.models.AutoService.AutoInsuranceClaim;

import static io.restassured.RestAssured.given;

public class GetAutoInsuranceClaim {

    private String url = Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_AUTO_SERVICE.getValue();

    public AutoInsuranceClaim getAutoInsuranceClaim(String claimId, int statusCode) {
        return given()
                .baseUri(url)
                .when()
                .get("/api/v1/auto-service/claims/" + claimId)
                .then()
                .statusCode(statusCode)
                .extract()
                .as(AutoInsuranceClaim.class);
    }
}