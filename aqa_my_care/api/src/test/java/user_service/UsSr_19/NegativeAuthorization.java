package user_service.UsSr_19;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_2)
@Feature(value = "User Service")
@Owner(value = "Ранковская Даяна")
@DisplayName("Авторизация пользователя через логин и пароль")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3210", url = "https://jira.astondevs.ru/browse/MYCR-3210")

public class NegativeAuthorization {

    @Test
    @DisplayName("Авторизация с некорректым email")
    public void testWrongEmail() {
        var response = Authorization.authWithWrongEmail();
        assertEquals(400, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация с некорректым phone")
    public void testWrongPhone() {
        var response = Authorization.authWithWrongPhone();
        assertEquals(404, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация с некорректным password")
    public void testWrongPassword() {
        var response = Authorization.authWithWrongPassword();
        assertEquals(401, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация с пустым email")
    public void testEmptyEmail() {
        var response = Authorization.authWithEmptyEmail();
        assertEquals(400, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация с пустым phone")
    public void testEmptyPhone() {
        var response = Authorization.authWithEmptyPhone();
        assertEquals(400, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация с пустым password")
    public void testEmptyPassword() {
        var response = Authorization.authWithEmptyPassword();
        assertEquals(401, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация НЕ зарегистрированного пользователя")
    public void testUnRegisteredUser() {
        var response = Authorization.authNotRegisteredUser();
        assertEquals(404, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация с НЕ правильным URL")
    public void testWithInvalidUrl() {
        var response = Authorization.authWithInvalidUrl();
        assertEquals(404, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Авторизация без подтверждения email")
    public void testWithoutConfirmEmail() {
        var response = Authorization.authWithoutConfirmEmail();
        assertEquals(403, response.statusCode());
        printResponseDetails(response);
    }

    private void printResponseDetails(Response response) {
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.asString());
    }
}



