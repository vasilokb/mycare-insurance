package propertyService.propertyService8;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CommercialPropertyServiceClient {
    private static final String BASE_URL = "http://172.17.1.36:7005/api/v1/property-service";

    public Response postCommercialPropertyClaim(Root requestBody) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(requestBody) // Сериализация объекта в JSON
                .post("/claims/submit-commercial-apartment")
                .then()
                .log().all()
                .extract()
                .response();
    }
    public Response getCommercialPropertyClaims(String individualId, int expectedStatusCode) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .get("/property-insurance/" + individualId)
                .then()
                .statusCode(expectedStatusCode)
                .extract()
                .response();
    }
}