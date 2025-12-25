package propertyService.propertyService8;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CommercialPropertyServiceTests {

    private final CommercialPropertyServiceClient client = new CommercialPropertyServiceClient();

    @Test
    public void testSubmitCommercialPropertyClaim_Unauthorized() {
        Document document = new Document("PHOTOGRAPH", "https://sample.com/documents/damage_photo.jpg");

        ArrayList<Document> documents = new ArrayList<>();
        documents.add(document);

        Root requestBody = new Root(
                "123e4567-e89b-12d3-a456-426614174006",
                "250000",
                "Повреждение коммерческой недвижимости в результате затопления.",
                "2024-08-20",
                documents
        );

        client.postCommercialPropertyClaim(requestBody)
                .then()
                .statusCode(200) // Проверка статуса ответа
                .body("claimAmount", equalTo("250000")) // Проверка суммы страховой выплаты
                .body("dateOfIncident", equalTo("2024-08-20")) // Проверка даты инцидента
                .body("documents[0].documentType", equalTo("PHOTOGRAPH")) // Проверка типа документа
                .body("documents[0].documentUrl", equalTo("https://sample.com/documents/damage_photo.jpg")) // Проверка URL документа
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("commercial_claim_response_schema.json")); // Валидация JSON-схемы
    }
}