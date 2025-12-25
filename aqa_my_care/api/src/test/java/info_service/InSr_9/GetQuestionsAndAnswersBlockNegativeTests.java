package info_service.InSr_9;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.*;

@Tag(AnnotationForTag.API)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_3)
@Feature(value = "INFO_SERVICE")
@Owner(value = "Разумейко Кристина")
@DisplayName("Получение данных о полисах из блока Вопросы и Ответы")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4824", url = "https://jira.astondevs.ru/browse/MYCR-4824")

public class GetQuestionsAndAnswersBlockNegativeTests {

    @Test
    @DisplayName("Получение данных из блока Вопросы и Ответы c неверным форматом tag")
    public void testQuestionsAndAnswersBlockWithWrongTagFormat() {
        var response = GetQuestionsAndAnswersBlock.getQuestionsAndAnswersBlockWithWrongTagFormat();
        assertEquals(400, response.statusCode());
    }

    @Test
    @DisplayName("Получение данных из блока Вопросы и Ответы c неверным методом = POST")
    public void testQuestionsAndAnswersBlockWithWrongMethod() {
        var response = GetQuestionsAndAnswersBlock.getQuestionsAndAnswersBlockWithWrongMethod();
        assertEquals(405, response.statusCode());
    }

    @Test
    @DisplayName("Проверка, что блок Вопросы и Ответы возвращает непустой массив")
    public void testQuestionsAndAnswersBlockIsArrayAndNotEmpty() {
        var response = GetQuestionsAndAnswersBlock.getQuestionsAndAnswersBlock();

        assertEquals(200, response.statusCode());

        // Извлекаем тело как список
        List<Object> faqList = response.jsonPath().getList("$");

        assertNotNull(faqList, "Ответ сервера - массив");
        assertFalse(faqList.isEmpty(), "Массив не пустой");
    }
}
