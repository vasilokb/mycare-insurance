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
import org.junit.jupiter.api.Test;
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
@Link(value = "MYCR-1346", url = "https://jira.astondevs.ru/browse/MYCR-1346")
@Severity(SeverityLevel.NORMAL)
@DisplayName("Проверка содержания вкладки Условия")
public class CheckCorporateInsuranceTermsTests extends BaseTests {

    private InsuranceHomePage homePage = new InsuranceHomePage();

    String titleOne = "Страховая защита гарантирует застройщикам, заказчикам и потребителям благополучное завершение строительно-монтажных работ." +
            " Вы можете оформить полис страхования онлайн всего за несколько минут.";
    String headingOne = "Для оформления страхования потребуется:";

    private List<String> oneTextList = List.of("1. Выполнить расчет стоимости полиса и покрытия, заполнив параметры объекта страхования и выбрав покрываемый тип риска.",
            "2. Заполнить данные компании, вложить документы и отправить заявку на оформление полиса.",
            "3. После подтверждения данных менеджером договор страхования будет отправлен на e-mail, указанный при оформлении договора, для ознакомления и оплаты.");
    String headingTwo = "Основные условия";

    private List<String> twoTitleList = List.of("Объекты страхования", "Страховое покрытие", "Срок действия договора страхования", "Территория страхового покрытия");
    String firstTitle = "Объекты страхования\n" +
            "Незавершенное строительство(здание, строение, сооружение, строительство которого не завершено)," +
            " стройплощадки (временные здания и сооружения, складские помещения, строительные леса, инженерные коммуникации), жилые здания (реконструкция)," +
            " не жилые здания (реконструкция)";
    String secondTitle = "Страховое покрытие\n" +
            "устанавливается сумме стоимости объекта";
    String thirdTitle = "Срок действия договора страхования\n" +
            "1 год с возможностью пролонгации";
    String fourthTitle = "Территория страхового покрытия\n" +
            "Москва, Санкт-Петербург, Екатеринбург, Нижний Новгород, Новосибирск, Ростов-на-Дону, Казань, Саратов, " +
            "Самара, Челябинск, Красноярск, Хабаровск, Владивосток";

    @Test
    @DisplayName("Проверка содержания заголовков вкладки")
    public void checkTitleTest() {
        homePage.clickTabCarouselPositions(1);
        Assertions.assertEquals(titleOne, homePage.getTitle(), "Текст гарантии страховой не идентичен");
        Assertions.assertEquals(headingOne, homePage.getHeadingOne(), "Текст требований к страхованию не идентичен");
        Assertions.assertEquals(headingTwo, homePage.getHeadingTwo(), "Текст условий к страхованию не идентичен");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    @DisplayName("Проверка содержания описания требований к страхованию")
    public void checkHeadingOneTextTest(int index) {
        homePage.clickTabCarouselPositions(1);
        Assertions.assertEquals(homePage.getHeadingOneText().get(index), oneTextList.get(index), "Текст описания требований к страхованию не идентичен");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("Проверка содержания основных условий страхования")
    public void checkHeadingTwoTextTest(int index) {
        homePage.clickTabCarouselPositions(1);
        Assertions.assertEquals(homePage.getHeadingTwoTitle().get(index), twoTitleList.get(index), "Текст основных условий страхования не идентичен");
    }

    @Test
    @DisplayName("Проверка содержания текста описаний")
    public void checkHeadingTextTest() {
        homePage.clickTabCarouselPositions(1);
        Assertions.assertEquals(firstTitle, homePage.getOneTitleText(), "Текст описания объектов страхования не идентичен");
        Assertions.assertEquals(secondTitle, homePage.getTwoTitleText(), "Текст описания страхового покрытия не идентичен");
        Assertions.assertEquals(thirdTitle, homePage.getThreeTitleText(), "Текст описания срока действия договора не идентичен");
        Assertions.assertEquals(fourthTitle, homePage.getFourTitleText(), "Текст описания территории покрытия договора не идентичен");
    }
}