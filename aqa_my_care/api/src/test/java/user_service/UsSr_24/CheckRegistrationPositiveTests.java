package user_service.UsSr_24;

import api.utils.RegistrationOfAnIndividualFactory;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.UserService.PostRegistrationOfAnIndividual;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_2)
@TypeOfTest(POSITIVE)
@Feature(value = "User Service")
@DisplayName("Регистрация пользователя (Физ. лицо) через логин и пароль")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3044")
@Severity(SeverityLevel.NORMAL)

public class CheckRegistrationPositiveTests {

    @Test
    @DisplayName("Позитивный сценарий - регистрация физического лица по логину и паролю")
    public void checkRegistration() {
        String requestBody = RegistrationOfAnIndividualFactory.createResponseRandomBody();
        new PostRegistrationOfAnIndividual().postRegistrationOfAnIndividual(requestBody).positiveCheck();
    }
}
