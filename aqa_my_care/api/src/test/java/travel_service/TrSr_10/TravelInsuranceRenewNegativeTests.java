package travel_service.TrSr_10;

import constants.base.Constants;
import db.DataFromSQL;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.hc.core5.http.HttpStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Travel Service")
@Owner(value = "Морозова Александра")
@DisplayName("Продление полиса по страхованию путешествий")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-2318", url = "https://jira.astondevs.ru/browse/MYCR-2318")

public class TravelInsuranceRenewNegativeTests {

  private static final String URL =
          (Constants.BaseConstants.BASE_URI_DEV.getValue() + Constants.PortsConstants.PORT_TRAVEL_SERVICE.getValue() + "/api/v1/travel-service");

    @Test
    @DisplayName("Продление полиса по страхованию путешествия с несуществующим ID")
    public void renewalOfInsuranceAgreementWithNonexistentId(){
        Specifications.installSpecification(Specifications.requestSpecification(URL), Specifications.responseSpecificationBadRequest400());
        String nonExistentId = UUID.randomUUID().toString(); // генерация рандомного travelInsuranceId
        String fullUrl = URL + "/travel-agreement/" + nonExistentId;
        Response postResponseWithNonexistentId = RestAssured.given()
                .post(fullUrl)
                .then()
                .log().all()
                .extract().response();

        assertEquals(HttpStatus.SC_BAD_REQUEST, postResponseWithNonexistentId.statusCode(), "Ожидался статус код 400");

    }

    @Test
    @DisplayName("Продление полиса по страхованию путешествия с oшибкой в URL")
    public void renewalOfInsuranceAgreementWithErrorInUrl(){
        TravelInsurance createTravelInsurance = new TravelInsurance();
        String travelInsuranceId = createTravelInsurance.createAndValidateInsurance();

        try {
            Specifications.installSpecification(
                    Specifications.requestSpecification(TravelInsurance.URL),
                    Specifications.responseSpecificationNotFound404());

            // Формируем URL с ошибкой
            String invalidUrl = TravelInsurance.URL + "/$travel-agreement/" + travelInsuranceId;

            Response response = RestAssured.given()
                    .post(invalidUrl)
                    .then()
                    .log().all()
                    .extract().response();

            assertEquals(HttpStatus.SC_NOT_FOUND, response.statusCode(),
                    "Ожидался статус код 404 при ошибке в URL");

            // Проверяем, что travelAgreementId не был создан
            String agreementCheckQuery = "SELECT COUNT(*) FROM travel_service.travel_agreement " +
                    "WHERE travel_insurance_id = ?::uuid";
            String agreementCount = DataFromSQL.getDataAsString(agreementCheckQuery, travelInsuranceId);
            assertEquals("0", agreementCount.trim(),
                    "Не должно быть создано соглашений для ошибочного запроса");

        } finally {
            // Очищаем данные
            createTravelInsurance.deleteInsuranceRecords(travelInsuranceId, null);
        }
    }
}
