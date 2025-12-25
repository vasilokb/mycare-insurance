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

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.API)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_2)
@Feature(value = "User Service")
@Owner(value = "Ранковская Даяна")
@DisplayName("Авторизация пользователя через логин и пароль")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-3209", url = "https://jira.astondevs.ru/browse/MYCR-3209")

public class PositiveAutorization {

    @Test
    @DisplayName("Успешная авторизация через email")
    public void testSuccsessfulAuthEmail() {
        var response = Authorization.successfulAuthEmail();
        assertEquals(200, response.statusCode());
        printResponseDetails(response);
    }

    @Test
    @DisplayName("Успешная авторизация через phone")
    public void testSuccsessfulAuthPhone() {
        var response = Authorization.successfulAuthPhone();
        assertEquals(200, response.statusCode());
        printResponseDetails(response);
    }

    private void printResponseDetails(Response response) {
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.asString());
    }
}



