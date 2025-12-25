package user_service.UsSr_14_2;

import api.utils.ChangeOfCompanyAddressDetailsFactory;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.UserService.PutChangeOfCompanyAddressDetails;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_2)
@TypeOfTest(NEGATIVE)
@Feature(value = "User Service")
@DisplayName("UsSr - 14.2 Изменение данных адреса компании(в профиле ЮЛ)")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3487")
@Severity(SeverityLevel.NORMAL)

public class CheckChangeOfCompanyAddressDetailsNegative {
    @Test
    @DisplayName("Изменение данных адреса компании(в профиле ЮЛ) - негативный автотест - некорректный Id")
    public void checkChangeOfCompanyAddressDetails() {
        String requestBody = ChangeOfCompanyAddressDetailsFactory.createRequestBody();
        new PutChangeOfCompanyAddressDetails().putChangeOfCompanyAddressDetailsNegative(requestBody).negativeCheck();
    }
}
