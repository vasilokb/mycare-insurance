package epics.epic_5.US_5_4;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import core.BaseTests;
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

@DisplayName("Проверка содержания вкладки УСЛОВИЯ")
public class CheckInsuredEventTests extends BaseTests {

    DMSMainPage dmsMainPage = new DMSMainPage();
    String insuredEventQuestionSecond = "Что делать, если произошел страховой случай?";
    String insuredEventQuestionFirst = "Что делать, если произошел страховой случай?";
    String insuredEventContentFirst = "Если возникли жалобы на состояние здоровья, обратитесь с паспортом и полисом добровольного страхования в любую клинику из списка включенных в вашу программу," +
            " они указаны в личном кабинете на сайте.";
    private static List<String> listInsuredEventContentSecond = List.of("В какой медицинский центр лучше обратиться?", "В какие дни и часы принимает специалист?", "Какие услуги покрывает полис?",
            "Какие услуги нужно оплатить самостоятельно?", "Можно задать любой другой вопрос, связанный с получением медицинских услуг.");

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
    @Description("Проверка содержания вкладки УСЛОВИЯ")
    @DisplayName("Проверка содержания вкладки УСЛОВИЯ")
    @Link(value = "MYCR-1308", url = "https://jira.astondevs.ru/browse/MYCR-1308")
    @TmsLink(value = "C38795")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4})
    public void checkInsuredEventTest(int index) {
        dmsMainPage.clickCarouselPositions(3);
        Assertions.assertEquals(insuredEventQuestionSecond, dmsMainPage.getInsuredEventQuestionSecond(),"Текст QuestionSecond не соответсвует");
        Assertions.assertEquals(listInsuredEventContentSecond.get(index), dmsMainPage.getInsuredEventContentSecond().get(index), "Контент не идентичен");
        Assertions.assertEquals(insuredEventQuestionFirst, dmsMainPage.getInsuredEventQuestionFirst(), "Текст QuestionFirst не соответсвует");
        Assertions.assertEquals(insuredEventContentFirst, dmsMainPage.getInsuredEventContentFirst(), "Контент не соответсвует ожидаемому");
    }
}
