package epics.epic_6.us_6_1_1;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import dictionary.TypeOfTest;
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
@DisplayName("Проверка содержания вкладки Информация")
@Link(value = "MYCR-1346", url = "https://jira.astondevs.ru/browse/MYCR-1346")
@Severity(SeverityLevel.NORMAL)
public class CheckCorporateInsuranceInfoTests extends BaseTests {

    private InsuranceHomePage homePage = new InsuranceHomePage();
    private List<String> infoList = List.of(
            "Что входит в тип риска страхования Базовый?",
            "Что входит в тип риска страхования Полный?",
            "Что входит в тип риска страхования Максимальный?"
    );
    private List<String> contentInfoList = List.of(
            "Что входит в тип риска страхования Базовый?\n" + "Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или) стихийного бедствия.",
            "Что входит в тип риска страхования Полный?\n" + "Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или) стихийного бедствия, противоправных действий 3 лиц",
            "Что входит в тип риска страхования Максимальный?\n" + "Защита объекта от риска возникновения пожара и (или) взрыва, удара молнией и (или) стихийного бедствия, противоправных действий 3 лиц, аварий, столкновений и (или) удара"
    );

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    public void checkInfoTest(int index) {
        homePage.clickTabCarouselPositions(0);
        Assertions.assertEquals(infoList.get(index), homePage.getInfo().get(index), "Вопросы тип риска не идентичны");
        Assertions.assertEquals(contentInfoList.get(index), homePage.getContentInfoText().get(index), "Контент описание рисков не идентичен");
    }
}