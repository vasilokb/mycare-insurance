package dms_service.DMSSr5;

import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static dictionary.MyCareAnnotation.POSITIVE;
import static dms_service.DMSSr5.PaymentSteps.sendValidRequest;
import static dms_service.DMSSr5.TestData.validRequest;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@Epic("DMS Service")
@Feature("DMS Sr5")
@Owner("Прокопьева Регина")
@Link(value = "MYCR-3532", url = "https://jira.astondevs.ru/browse/MYCR-3532")
@Severity(SeverityLevel.CRITICAL)
@TypeOfTest(POSITIVE)
public class DmsPaymentPositiveTests {
    @Test
    @DisplayName("Оформление заявки с валидными данными")
    void shouldCreatePaymentSuccessfully() {
        NewPaymentRequest request = validRequest();
        String responseId = sendValidRequest(request);
        assertNotNull(responseId);
     }
}
