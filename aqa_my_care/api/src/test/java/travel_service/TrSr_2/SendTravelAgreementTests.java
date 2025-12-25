package travel_service.TrSr_2;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import http.client.TravelService.TrSr_2.PostTravelAgreement;
import http.models.TravelService.TravelInsurance;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Travel Service")
@Owner(value = "Сергеева Анастасия")
@DisplayName("Проверка создания договора туристического страхования")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-1897", url = "https://jira.astondevs.ru/browse/MYCR-1897")
@TmsLink(value = "https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_order=asc&display_deleted_cases=0&group_id=8167")
public class SendTravelAgreementTests {

    @Test
    @Tag(MyCareAnnotation.POSITIVE)
    @DisplayName("Проверка статуса позитивного сценария")
    public void sendPositiveTravelAgreementTest() {
        PostTravelAgreement postRequest = new PostTravelAgreement();
        String travelInsuranceId = "5a12fc61-05d3-45e9-a7d0-f920712a3241";
        TravelInsurance response = postRequest.postTravelAgreement(travelInsuranceId, 201);
        Assertions.assertNotNull(response.getTravelAgreementId(), "Идентификатор страховки не должен быть пустым");
    }

    @Test
    @Tag(MyCareAnnotation.NEGATIVE)
    @DisplayName("Проверка статуса негативного сценария")
    public void sendNegativeTravelAgreementTest() {
        PostTravelAgreement postRequest = new PostTravelAgreement();
        String negativeTravelInsuranceId = "5a12fc61-05d3-45e9-a7d0-f920712a3247";
        TravelInsurance response = postRequest.postTravelAgreement(negativeTravelInsuranceId, 400);
        Assertions.assertEquals("Неверный аргумент: Travel insurance not found", response.getMessage(), "Сообщение не соответствует");
    }
}