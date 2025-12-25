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
import org.junit.jupiter.api.Test;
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

@DisplayName(value = "Проверка содержания вкладки ИНФОРМАЦИЯ")
public class CheckDMSInfoTests extends BaseTests {

    DMSMainPage dmsMainPage = new DMSMainPage();
    private static List<String> listInfo = List.of("Что покрывает полис", "Поликлиника",
            "Стоматология", "Стационар");
    private static List<String> listInfoContent = List.of("Объем медицинских услуг выбирается индивидуально: по умолчанию в полис входит Поликлиника, Помощь на дому, Стационар, а Стоматологию Вы можете добавить по желанию", "Очные приемы терапевта, педиатра и узких специалистов, анализы и исследования, вызов врача на дом",
            "Осмотры терапевта и хирурга, лечение кариеса, пульпита, травм челюсти и других заболеваний", "Лечение в стационаре по экстренным показаниям, а также выезд скорой с доставкой в больницу");
    String titleInfo = "Что такое ДМС?";
    String titleContentInfo = "ДМС или Добровольное медицинское страхование - это страховая программа, позволяющая обеспечить более высокий уровень медицинской помощи себе и близким: обслуживаться в современных клиниках, не терять время в очередях и быть уверенным в качестве профессиональной помощи.";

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
    @Description("Проверка содержания вкладки ИНФОРМАЦИЯ")
    @DisplayName(value = "Проверка содержания вкладки ИНФОРМАЦИЯ")
    @Link(value = "MYCR-1308", url = "https://jira.astondevs.ru/browse/MYCR-1308")
    @TmsLink(value = "C38792")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    public void checkInfoTest(int index) {
        dmsMainPage.clickCarouselPositions(0);
        Assertions.assertEquals(listInfo.get(index), dmsMainPage.getInfoTexts().get(index), "Вопросы не идентичны");
        Assertions.assertEquals(listInfoContent.get(index), dmsMainPage.getInfoContent().get(index), "Содержания ответов не идентичны");
    }

    @Tag(AnnotationForTag.UI)
    @TypeOfTest(POSITIVE)
    @Epic(AnnotationForEpic.EPIC_5)
    @Feature(value = "ДМС")
    @Story(value = "US-5.4 Стартовая страница для оформления полиса ДМС")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка содержания вкладки ИНФОРМАЦИЯ")
    @DisplayName(value = "Проверка содержания вкладки ИНФОРМАЦИЯ" )
    @Link(value = "MYCR-1308", url = "https://jira.astondevs.ru/browse/MYCR-1308")
    @TmsLink(value = "C38792")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkInfoTitleTest() {
        dmsMainPage.clickCarouselPositions(0);
        Assertions.assertEquals(titleInfo, dmsMainPage.getTitleInfo(), "Вопросы не идентичны");
        Assertions.assertEquals(titleContentInfo, dmsMainPage.getTitleContentInfo(), "Контент не идентичен");
    }
}