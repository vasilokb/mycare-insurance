package travel_service.TrSr_6;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import http.client.TravelService.TrSr_6.PostAviationInsuranceContract;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "TRAVEL SERVICE")
@Severity(SeverityLevel.NORMAL)
@Owner(value = "Хашаев Мовлади")
@Story(value = "US-8.6 Создание договора страхования авиаций")
@Link(value = "MYCR-1917", url = "https://jira.astondevs.ru/browse/MYCR-1917")
@TmsLink("https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_id=6947")
@DisplayName("Проверка работы API-запроса на создание договора страхования авиаций")
public class CreatingAviationInsuranceContractTests {

    @DisplayName("Проверка кода состояния и тела ответа с валидным travelInsuranceId")
    @Tag(MyCareAnnotation.POSITIVE)
    @Test
    public void postAviationInsuranceContractValidTest() {
        PostAviationInsuranceContract client = new PostAviationInsuranceContract();
        client.validAviationAgreementResponse("771857bd-5777-4d06-9321-ec4eddf1c00c", 201);
    }

    @DisplayName("Проверка кода состояния и тела ответа с невалидным travelInsuranceId")
    @Tag(MyCareAnnotation.NEGATIVE)
    @Test
    public void postAviationInsuranceContractInvalidTest() {
        PostAviationInsuranceContract client = new PostAviationInsuranceContract();
        client.invalidAviationAgreementResponse("invalidId", 400);
    }
}