package epics.epic_6.us_6_1_1;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import dictionary.TypeOfTest;
import enums.SectionForInsuranceHomePage;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.InsuranceHomePage;

import java.util.List;

@Tag(AnnotationForTag.UI)
@TypeOfTest(MyCareAnnotation.POSITIVE)
@Epic(AnnotationForEpic.EPIC_6)
@Feature(value = "Страхование строительно-монтажных работ")
@Story(value = "US-6.1.1 Стартовая страница для оформления полиса страхования строительно-монтажных работ")
@Owner(value = "Белейченко Иван")
@DisplayName("Проверка содержания вкладки Частые вопросы")
@Link(value = "MYCR-1346", url = "https://jira.astondevs.ru/browse/MYCR-1346")
@Severity(SeverityLevel.NORMAL)
public class CheckCorporateInsuranceQuestionsTests extends BaseTests {

    private InsuranceHomePage homePage = new InsuranceHomePage();
    private List<String> list = List.of(
            "Что влияет на стоимость полиса?",
            "Какие есть исключения из страхового покрытия?",
            "Перечень необходимых документов при заключении договора страхования строительно-монтажных рисков?"
    );

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    public void checkQuestionTest(int index) {
        homePage.clickTabCarouselPositions(2);
        homePage.clickQuestion(index);
        Assertions.assertEquals(homePage.getQuestionTexts().get(index), list.get(index), "Вопросы о полисе СМР не идентичны");
        Assertions.assertEquals(homePage.getQuestionContent(0), SectionForInsuranceHomePage.values()[index].getContent(), "Содержания ответов о полис СМР не идентичны");
        Assertions.assertTrue(homePage.isContentQuestion(0), "Содержание ответа о полис СМР не отображается");
        homePage.clickQuestion(index);
    }
}