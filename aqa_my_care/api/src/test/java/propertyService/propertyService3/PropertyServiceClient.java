package propertyService.propertyService3;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PropertyServiceClient {
    private final String baseUrl;

    public PropertyServiceClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response post(String endpoint, Root body) {
        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(body) // Сериализация объекта в JSON
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();
    }

    public Response getPropertyDetails(String propertyId) {
        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .log().all()
                .when()
                .get("/properties/" + propertyId)
                .then()
                .extract()
                .response();
    }
}