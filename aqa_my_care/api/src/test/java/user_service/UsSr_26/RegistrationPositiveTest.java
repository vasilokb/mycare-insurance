package user_service.UsSr_26;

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
@Epic(AnnotationForEpic.EPIC_2)
@Feature(value = "User Service")
@Owner(value = "Ранковская Даяна")
@DisplayName("Регистрация пользователя администратором")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3141", url = "https://jira.astondevs.ru/browse/MYCR-3141")
public class RegistrationPositiveTest {
    @Test
    @DisplayName("Успешная регистрация")
    public void testSuccsessfulRegistration() {
        var response = Registration.successfulRegistration();
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("User ID: " + response.jsonPath().getString("userId"));
        System.out.println("Message: " + response.jsonPath().getString("message"));

    }

}

