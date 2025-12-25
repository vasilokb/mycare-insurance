package travel_service.TrSr_10;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.API)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Travel Service")
@Owner(value = "Морозова Александра")
@DisplayName("Продление полиса по страхованию путешествий")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-2316", url = "https://jira.astondevs.ru/browse/MYCR-2316")

public class TravelInsuranceRenewalPositiveTests {

    @Test
    @DisplayName("Успешное продление полиса по страхованию путешествия")
    public void successfulRenewalOfInsuranceAgreementTest(){
        TravelInsurance createTravelInsurance = new TravelInsurance();
        String travelInsuranceId = createTravelInsurance.createInsurance();

        TravelInsurance getAgreementId = new TravelInsurance();
        String travelAgreementId = getAgreementId.renewAgreement(travelInsuranceId);

        createTravelInsurance.deleteInsuranceRecords(travelInsuranceId, travelAgreementId);
    }
}

