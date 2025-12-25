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


@DisplayName(value = "Проверка содержания вкладки УСЛОВИЯ")
public class CheckConditionTests extends BaseTests {

    DMSMainPage dmsMainPage = new DMSMainPage();
    private static List<String> listParametr = List.of("Возраст страхователя", "Возраст застрахованных", "Страховое покрытие", "Длительность страхового покрытия",
            "Где действует полис", "Франшиза");
    private static List<String> listCondition = List.of("От 18 лет", "От 0 до 69 полных лет на дату начала действия договора", "Амбулаторно-поликлинические услуги — 2 000 000 ₽\n" +
                    "Скорая помощь и экстренный стационар — 3 000 000 ₽\n" +
                    "Стоматология — 1 000 000 ₽", "1 год",
            "В населённом пункте, который вы выбрали при оформлении", "Франшиза – необходимость оплачивать % стоимости услуг, не покрываемых страховой компанией.");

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
    @DisplayName(value = "Проверка содержания вкладки УСЛОВИЯ")
    @Link(value = "MYCR-1308", url = "https://jira.astondevs.ru/browse/MYCR-1308")
    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5})
    public void checkConditionsTest(int index) {
        dmsMainPage.clickCarouselPositions(1);
        Assertions.assertEquals(listParametr.get(index), dmsMainPage.getConditionTexts().get(index), "Параметры не идентичны");
        Assertions.assertEquals(listCondition.get(index), dmsMainPage.getConditionContent().get(index), "Контент не идентичен");
    }
}