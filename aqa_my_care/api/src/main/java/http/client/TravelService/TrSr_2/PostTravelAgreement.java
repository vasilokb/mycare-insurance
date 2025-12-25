package http.client.TravelService.TrSr_2;


import constants.base.Constants;
import http.models.TravelService.TravelInsurance;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class PostTravelAgreement {

    public TravelInsurance postTravelAgreement(String travelInsuranceId, int statusCode) {
        return given()
                .contentType(ContentType.JSON)
                .when()
                .post(Constants.TravelServiceConstants.TRAVEL_AGREEMENT_DEV.getValue() + travelInsuranceId)
                .then()
                .statusCode(statusCode)
                .extract()
                .as(TravelInsurance.class);
    }
}