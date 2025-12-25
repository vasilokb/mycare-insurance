package propertyService.propertyService3;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PropertyServiceTests {
    private static PropertyServiceClient client;

    private static final String BASE_URL = "http://172.17.1.36:7007/api/v1/property-service";
    private static final String CLAIM_ENDPOINT = "/claims/submit-house-apartment";
    private static final String PROPERTY_ENDPOINT = "/properties/";
    private static final String INVALID_PROPERTY_ID = "invalid-000";
    private static final String VALID_PROPERTY_ID = "123e4567-e89b-12d3-a456-426614174006";

    @BeforeAll
    public static void setUp() {
        client = new PropertyServiceClient(BASE_URL);
    }

    @Test
    @DisplayName("Проверка отправки заявления на получение страховой выплаты")
    public void testSubmitClaimWithoutAuth() {

        Document document = new Document("PHOTOGRAPH", "damage_photo.jpg", "https://example.com/documents/damage_photo.jpg");
        ArrayList<Document> documents = new ArrayList<>();
        documents.add(document);
        Root requestBody = new Root(
                VALID_PROPERTY_ID,
                150000,
                "Повреждение крыши из-за града...",
                "2024-07-01",
                documents
        );

        client.post(CLAIM_ENDPOINT, requestBody)
                .then()
                .statusCode(200)
                .body("propertyId", equalTo(VALID_PROPERTY_ID))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("claim_response_schema.json"));
    }

    @Test
    @DisplayName("Получение данных по несуществующему объекту недвижимости")
    public void getInvalidPropertyDetailsTest() {
        client.getPropertyDetails(INVALID_PROPERTY_ID)
                .then()
                .statusCode(404)
                .body("error", equalTo("Not Found"))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("error_response_schema.json"));
    }
}

