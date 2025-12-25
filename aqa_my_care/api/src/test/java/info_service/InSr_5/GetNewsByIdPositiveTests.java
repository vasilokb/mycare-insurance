package info_service.InSr_5;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.POSITIVE;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_3)
@Feature(value = "INFO_SERVICE")
@Owner(value = "Разумейко Кристина")
@DisplayName("Получение новости по id")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4749", url = "https://jira.astondevs.ru/browse/MYCR-4749")

public class GetNewsByIdPositiveTests {

    @Test
    @DisplayName("Успешное получение новости по id")
    public void testSuccessfulGetNewsById() {
        var response = GetNewsById.successfulGetNewsById();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Проверка наличия обязательных полей в ответе")
    public void testResponseContainsRequiredFields() {
        var response = GetNewsById.ResponseContainsRequiredFields();

        assertNotNull(response.jsonPath().get("newsId"),"Поле newsId отсутствует");
        assertNotNull(response.jsonPath().get("title"), "Поле title отсутствует");
        assertNotNull(response.jsonPath().get("text"),"Поле text отсутствует");
        assertNotNull(response.jsonPath().get("publicationDateTime"), "Поле publicationDateTime отсутствует");
    }

    @Test
    @DisplayName("Проверка, что обязательные поля непустые")
    public void testRequiredFieldsAreNotEmpty() {
        var response = GetNewsById.requiredFieldsAreNotEmpty();

        assertFalse(response.jsonPath().getString("newsId").isEmpty(), "newsId пустой");
        assertFalse(response.jsonPath().getString("title").isEmpty(), "title пустой");
        assertFalse(response.jsonPath().getString("text").isEmpty(), "text пустой");
        assertFalse(response.jsonPath().getString("publicationDateTime").isEmpty(), "publicationDateTime пустой");
    }
}