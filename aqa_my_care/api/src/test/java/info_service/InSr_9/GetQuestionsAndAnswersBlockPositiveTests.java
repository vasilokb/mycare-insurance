package info_service.InSr_9;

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
@DisplayName("Получение данных о полисах из блока Вопросы и Ответы")
@Severity(SeverityLevel.NORMAL)
@Link(value = "MYCR-4824", url = "https://jira.astondevs.ru/browse/MYCR-4824")

public class GetQuestionsAndAnswersBlockPositiveTests {

    @Test
    @DisplayName("Получение данных из блока Вопросы и Ответы без параметров")
    public void testGetQuestionsAndAnswersBlockWithoutTag() {
        var response = GetQuestionsAndAnswersBlock.getQuestionsAndAnswersBlock();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Получение данных из блока Вопросы и Ответы по тегу = AUTO")
    public void testGetQuestionsAndAnswersBlockTagAuto() {
        var response = GetQuestionsAndAnswersBlock.getQuestionsAndAnswersBlockTagAuto();
        assertEquals(200, response.statusCode());
    }

    @Test
    @DisplayName("Получение данных из блока Вопросы и Ответы по тегу = DMS")
    public void testGetQuestionsAndAnswersBlockTagDms() {
        var response = GetQuestionsAndAnswersBlock.getQuestionsAndAnswersBlockTagDms();
        assertEquals(200, response.statusCode());
    }
}
