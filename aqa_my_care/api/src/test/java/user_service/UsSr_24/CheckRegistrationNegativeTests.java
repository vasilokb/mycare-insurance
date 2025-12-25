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

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_2)
@TypeOfTest(NEGATIVE)
@Feature(value = "User Service")
@DisplayName("Регистрация пользователя (Физ. лицо) через логин и пароль")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3045")
@Severity(SeverityLevel.NORMAL)

public class CheckRegistrationNegativeTests {

    @Test
    @DisplayName("Регистрация пользователя (Физ. лицо) через логин и пароль без обязательного поля birthDate")
    public void checkRegistrationWithoutBirthDate() {
        String requestBody = RegistrationOfAnIndividualFactory.invalidResponse();
        new PostRegistrationOfAnIndividual().postRegistrationOfAnIndividual(requestBody).negativeCheckWithoutBirthDate();
    }

    @Test
    @DisplayName("Повторная регистрация пользователя (Физ. лицо) через логин и пароль с вводом тех же данных")
    public void checkRegistrationRepeatData() {
        String response = RegistrationOfAnIndividualFactory.createResponseRepeatData();
        new PostRegistrationOfAnIndividual().postRegistrationOfAnIndividual(response).negativeCheckRepeatRegistrationData();
    }
}
