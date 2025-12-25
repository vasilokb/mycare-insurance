package travel_service.TrSr5;

import api.utils.AviationInsuranceFactory;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.TravelService.TrSr_5.PostAviationInsurance;
import http.models.TravelService.AviationInsurance;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_8)
@TypeOfTest(NEGATIVE)
@Feature(value = "Travel Service")
@DisplayName("Проверка отправки заявки на оформление страхования авиации")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-2948")
@Severity(SeverityLevel.NORMAL)

public class SendAviationInsuranceNegativeTests {

    @Test
    @DisplayName("Негативный сценарий: некорректный id в запросе")
    public void sendNegativeAviationInsuranceTest() {
        String invalidRequestBody = AviationInsuranceFactory.createInvalidInsuranceRequest();
        new PostAviationInsurance().postAviationInsurance(invalidRequestBody).negativeCheckWrongTravelInsuranceId();
    }

    @Test
    @DisplayName("Негативный сценарий: Выполнение запроса без обязательного параметра sumInsured")
    public void sendNegativeAviationInsuranceWithoutSumInsuranceTest() {
        String invalidRequestBody = AviationInsuranceFactory.createInvalidInsuranceRequestWithoutSumInsurance();
        new PostAviationInsurance().postAviationInsurance(invalidRequestBody).negativeCheckWithoutSumInsurance();
    }

    @Test
    @DisplayName("Негативный сценарий: Выполнение запроса без обязательного параметра operatorName")
    public void sendNegativeAviationInsuranceWithoutOperatorNameTest() {
        String invalidRequestBody = AviationInsuranceFactory.createInvalidInsuranceRequestWithoutOperatorName();
        new PostAviationInsurance().postAviationInsurance(invalidRequestBody).negativeCheckWithoutOperatorName();
    }

    @Test
    @DisplayName("Негативный сценарий: Выполнение запроса без обязательного параметра registrationNumber")
    public void sendNegativeAviationInsuranceWithoutRegistrationNumberTest() {
        String invalidRequestBody = AviationInsuranceFactory.createInvalidInsuranceRequestWithoutRegistrationNumber();
        new PostAviationInsurance().postAviationInsurance(invalidRequestBody).negativeCheckWithoutRegistrationNumber();
    }
}
