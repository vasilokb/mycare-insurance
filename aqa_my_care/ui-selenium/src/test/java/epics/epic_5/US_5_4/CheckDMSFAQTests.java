package epics.epic_5.US_5_4;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import core.BaseTests;
import enums.Section;
import io.qameta.allure.Description;
import io.qameta.allure.Link;
import io.qameta.allure.TmsLink;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.BasePage;
import pages.DMSMainPage;
import java.util.List;
import static dictionary.MyCareAnnotation.POSITIVE;

@DisplayName(value = "Проверка аккордиона FAQ")
public class CheckDMSFAQTests extends BaseTests {

    DMSMainPage dmsMainPage = new DMSMainPage();
    private static List<String> list = List.of("Что влияет на стоимость полиса?", "Как можно сэкономить на полисе ДМС?", "В каких ситуациях мне поможет ДМС?",
            "Есть ли ограничения диагнозам, с которыми можно обращаться по полису?", "В каких городах я могу пользоваться ДМС?", "Когда начинает действовать период страхования по полису?");

    @BeforeAll
    public static void precondition() {
        BasePage basePage = new BasePage();
        basePage.open("http://172.17.1.36/insurance/dms");
    }

    @Tag(AnnotationForTag.UI)
    @TypeOfTest(POSITIVE)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС")
    @Story(value = "US-5.4 Стартовая страница для оформления полиса ДМС")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка аккордиона FAQ при нажатии на текст")
    @DisplayName(value = "Проверка аккордиона FAQ при нажатии на текст")
    @Link(value = "MYCR-1037", url = "https://jira.astondevs.ru/browse/MYCR-1037")
    @TmsLink(value = "C36278")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5})
    public void checkQuestionTest(int index) {
        dmsMainPage.clickCarouselPositions(2);
        dmsMainPage.clickQuestion(index);
        Assertions.assertEquals(dmsMainPage.getQuestionTexts().get(index), list.get(index), "Вопросы не идентичны");
        Assertions.assertEquals(dmsMainPage.getSectionContent(0), Section.values()[index].getContent(), "Содержания ответов не идентичны");
        Assertions.assertTrue(dmsMainPage.isContentPresent(0), "Содержание ответа не отображается");
        dmsMainPage.clickQuestion(index);
    }
}

