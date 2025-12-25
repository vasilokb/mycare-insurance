package http.client.DMSService;

import constants.base.Constants;
import http.models.DMSService.DMSInsurance;
import io.restassured.http.ContentType;

import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;

public class GetDMSInsurance {
    public List<DMSInsurance> getDmsAgreement(String individualId, int expectedStatusCode) {
        if (expectedStatusCode >= 400) {
            return Collections.emptyList();
        }
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .when()
                .get(Constants.DMSServiceConstants.DMS_INSURANCE_DEV.getValue() + individualId)
                .then()
                .statusCode(expectedStatusCode)
                .extract()
                .body()
                .jsonPath()
                .getList("", DMSInsurance.class);
    }
}
