package user_service.UsSr_26;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_2)
@Feature(value = "User Service")
@Owner(value = "Ранковская Даяна")
@DisplayName("Регистрация пользователя администратором")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3141", url = "https://jira.astondevs.ru/browse/MYCR-3141")

public class RegistrationNegativeTest {
    @Test
    @DisplayName("Неверный URL")
    public void testRegistrationWithInvalidUrl() {
        var responce = Registration.registrationWithInvalidUrl();
        assertEquals(404, responce.statusCode());
        System.out.println("Status Code: " + responce.statusCode());
        System.out.println("Response Body: " + responce.statusCode());
    }

    @ParameterizedTest
    @EnumSource(Registration.RequiredField.class )
    @DisplayName("Регистрация без обязательных полей")
    public void testRegistrationWithoutRequiredField(Registration.RequiredField field) {
        var response = Registration.registrationWithoutRequiredField(field.getFieldName());
        assertEquals(400, response.statusCode());
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.asString());

    }

    @Test
    @DisplayName("Дублирование пользователя")
    public void testRegistrationUser() {
        var response = Registration.duplicateUser();
        assertEquals(409, response.statusCode());
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.asString());

    }

    @ParameterizedTest
    @EnumSource(Registration.FileValidation.class)
    @DisplayName("Некорректные данные")
        public void testIncorrectParameters(Registration.FileValidation fileValidation) {
        var response = Registration.incorrectParameters(fileValidation);
        assertEquals(400, response.statusCode());
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.asString());
    }
}
