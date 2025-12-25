package dms_service.DMSSr_10;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.DMSService.GetDMSSr10ReceivingAListOfApplicationsForPayments;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_5)
@TypeOfTest(NEGATIVE)
@Feature(value = "DMS Service")
@DisplayName("DMSSr - 10 Получение списка заявок на выплаты пользователем на полис ДМС по id - негативные автотесты")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3049")
@Severity(SeverityLevel.NORMAL)

public class ReceivingAListOfApplicationsForPaymentsNegativeTests {
    @Test
    @DisplayName("Негативный сценарий: невалидный id")
    public void sendNegativeDMSServiceTest() {
        new GetDMSSr10ReceivingAListOfApplicationsForPayments().getDMSSr10InvalidId().negativeCheck();
    }
}
