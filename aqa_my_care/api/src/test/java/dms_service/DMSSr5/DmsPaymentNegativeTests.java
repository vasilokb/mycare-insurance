package dms_service.DMSSr5;

import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import utils.ErrorResponse;
import static dictionary.MyCareAnnotation.NEGATIVE;
import static dms_service.DMSSr5.PaymentSteps.sendInvalidRequest;
import static dms_service.DMSSr5.PaymentSteps.sendWrongMethodRequest;
import static dms_service.DMSSr5.TestData.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@Epic("DMS Service")
@Feature("DMS Sr5")
@Owner("Прокопьева Регина")
@Link(value = "MYCR-3533", url = "https://jira.astondevs.ru/browse/MYCR-3533")
@Severity(SeverityLevel.NORMAL)
@TypeOfTest(NEGATIVE)
public class DmsPaymentNegativeTests {
    @Test
    @DisplayName("Отправка заявления с нулевым значением поля AgreementId")
    void shouldFailWhenAgreementIdIsNull() {
        ErrorResponse error = sendInvalidRequest(withNullAgreementId());
        assertEquals(400, error.getStatus());
        assertFalse(error.getMessage().toLowerCase().contains("UUID договора"));
    }

    @Test
    @DisplayName("Отправка заявления с пустым полем CompanyId")
    void shouldFailWhenCompanyIdIsEmpty() {
        ErrorResponse error = sendInvalidRequest(withEmptyCompanyId());
        assertEquals(400, error.getStatus());
        assertTrue(error.getMessage().toLowerCase().contains("company"));
    }

    @Test
    @DisplayName("Отправка заявления с неверным статусом")
    void shouldFailWithInvalidStatus() {
        ErrorResponse error = sendInvalidRequest(withInvalidStatus());
        assertEquals(400, error.getStatus());
        assertTrue(error.getMessage().toLowerCase().contains("status"));
    }

    @Test
    @DisplayName("Отправка заявления с нулевым PaymentMethod")
    void shouldFailWithNullPaymentMethod() {
        ErrorResponse error = sendInvalidRequest(withNullPaymentMethod());
        assertEquals(400, error.getStatus());
        assertTrue(error.getMessage().toLowerCase().contains("payment"));
    }

    @Test
    @DisplayName("Отправка заявления без вложения")
    void shouldFailWithNullAttachments() {
        ErrorResponse error = sendInvalidRequest(withNullAttachments());
        assertEquals(400, error.getStatus());
        assertFalse(error.getMessage().toLowerCase().contains("attachment"));
    }

    @Test
    @DisplayName("Отправка заявления с отрицательной суммой в claimAmount")
    void shouldFailWithNegativeAmount() {
        ErrorResponse error = sendInvalidRequest(withNegativeAmount());
        assertEquals(400, error.getStatus());
        assertTrue(error.getMessage().toLowerCase().contains("amount"));
    }

    @Test
    @DisplayName("Отправка заявления с 0 в claimAmount")
    void shouldFailWithNullAmount() {
        ErrorResponse error = sendInvalidRequest(withNullAmount());
        assertEquals(400, error.getStatus());
        assertTrue(error.getMessage().toLowerCase().contains("amount"));
    }

    @Test
    @DisplayName("Отправка заявления с InvalidHttpMethod ")
    void shouldFailWithInvalidHttpMethod() {
        sendWrongMethodRequest(); // проверка на 405
    }
}
