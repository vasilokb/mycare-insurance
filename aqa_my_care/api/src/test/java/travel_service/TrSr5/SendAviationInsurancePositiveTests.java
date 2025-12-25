package travel_service.TrSr5;

import api.utils.AviationInsuranceFactory;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.TravelService.TrSr_5.PostAviationInsurance;
import http.models.TravelService.AviationInsurance;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.*;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_8)
@TypeOfTest(POSITIVE)
@Feature(value = "Travel Service")
@DisplayName("Проверка отправки заявки на оформление страхования авиации")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-2738")
@Severity(SeverityLevel.NORMAL)
public class SendAviationInsurancePositiveTests {

    @Test
    @DisplayName("Позитивный сценарий: успешное создание заявления")
    public void sendPositiveAviationInsuranceTest() {
        String requestBody = AviationInsuranceFactory.createValidInsuranceRequest();
        new PostAviationInsurance()
                .postAviationInsurance(requestBody)
                .positiveCheck()
                .checkingRecordInDatabase()
                .deleteTravelInsuranceFromDataBase();
    }
}