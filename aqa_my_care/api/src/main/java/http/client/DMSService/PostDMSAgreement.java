package http.client.DMSService;

import constants.base.Constants;
import http.models.DMSService.DMSAgreement;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

public class PostDMSAgreement {

    public DMSAgreement postDmsAgreement(String dmsInsuranceId, int expectedStatusCode) {
        return given()
                .contentType(ContentType.JSON)  // Отправляем JSON
                .accept(ContentType.JSON)      // Ожидаем JSON в ответе
                .when()
                .post(Constants.DMSServiceConstants.DMS_AGREEMENT_DEV.getValue() + dmsInsuranceId) // Запрос как в cURL
                .then()
                .statusCode(expectedStatusCode) // Проверяем статус-код
                .extract()
                .as(DMSAgreement.class); // Преобразуем JSON в объект
    }
}
