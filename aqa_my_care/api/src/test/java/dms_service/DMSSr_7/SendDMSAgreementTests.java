package dms_service.DMSSr_7;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import http.client.DMSService.PostDMSAgreement;
import http.models.DMSService.DMSAgreement;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_5)
@Feature(value = "DMS Service")
@Owner(value = "Домбровская Елизавета")
@DisplayName("Проверка создания договора ДМС")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-2502", url = "https://jira.astondevs.ru/browse/MYCR-2502")
public class SendDMSAgreementTests {

    private static final String TEST_DMS_INSURANCE_ID = "19a03b87-811e-464b-ab79-3590d3345fe4";

    @Test
    @Tag("POSITIVE")
    @DisplayName("Проверка успешного создания договора ДМС")
    public void sendPositiveDmsAgreementTest() {
        PostDMSAgreement postRequest = new PostDMSAgreement();
        DMSAgreement response = postRequest.postDmsAgreement(TEST_DMS_INSURANCE_ID, 201);

        Assertions.assertNotNull(response.getDmsAgreementId(), "ID договора не должен быть пустым");
        Assertions.assertNotNull(response.getDmsAgreementNumber(), "Номер договора не должен быть пустым");
    }

    @Test
    @Tag("NEGATIVE")
    @DisplayName("Проверка ошибки при неверном ID страховки")
    public void sendNegativeDmsAgreementTest() {
        PostDMSAgreement postRequest = new PostDMSAgreement();
        String invalidDmsInsuranceId = "11111111-2222-3333-4444-555555555555";

        DMSAgreement response = postRequest.postDmsAgreement(invalidDmsInsuranceId, 404);

        // Проверяем корректное сообщение об ошибке
        Assertions.assertEquals("Заявка не найдена", response.getMessage(), "Сообщение не соответствует");
    }
}
