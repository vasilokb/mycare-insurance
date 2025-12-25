package auto_service_AuSr_1;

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
@Epic(AnnotationForEpic.EPIC_10)
@Feature(value = "Auto Service")
@Owner(value = "Морозова Александра")
@DisplayName("Отправка заявления на оформление полиса по страхованию авто")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-2320", url = "https://jira.astondevs.ru/browse/MYCR-2320")
public class AutoInsuranceApplicationPositiveTest {

  @Test
  @DisplayName("Успешное оформление полиса по страхованию авто")
  public void successfulRegistrationOfAutoInsuranceTest() {
    AutoInsurance createInsurance = new AutoInsurance();
    String autoInsuranceId = createInsurance.createAndValidateAutoInsurance();
    createInsurance.deleteIds(autoInsuranceId);
  }
}
