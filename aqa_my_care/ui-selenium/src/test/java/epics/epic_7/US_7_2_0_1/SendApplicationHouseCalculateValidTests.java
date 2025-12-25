package epics.epic_7.US_7_2_0_1;
import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Epic;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Feature;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Link;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import pages.PropertyServiceSendApplicationHousePage;

@Tag(MyCareAnnotation.POSITIVE)
@Tag(AnnotationForTag.UI)
@Epic(AnnotationForEpic.EPIC_7)
@Feature(value = "PROPERTY SERVICE")
@Severity(SeverityLevel.NORMAL)
@Owner(value = "Хашаев Мовлади")
@Story(value = "US-7.2.0.1 Отправка заявки на оформление страхования (Дом) - Рассчет")
@Link(value = "MYCR-1783", url = "https://jira.astondevs.ru/browse/MYCR-1783")
@TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36907")
@DisplayName("Позитивные проверки отправки заявки на оформление страхования дома (страница расчета)")
public class SendApplicationHouseCalculateValidTests extends BaseTests {

    private PropertyServiceSendApplicationHousePage houseCalculatePage = new PropertyServiceSendApplicationHousePage();

    @BeforeEach
    public void test() {
        houseCalculatePage.open(PropertyServiceSendApplicationHousePage.sendApplicationHouseCalculatePageLink);
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Дата рождения'")
    @Test
    public void dateOfBirthTest() {
        WebElement dateOfBirthField = houseCalculatePage.getDateOfBirthField();
        dateOfBirthField.click();
        dateOfBirthField.sendKeys("15.11.2006");
        Assertions.assertEquals("15.11.2006", dateOfBirthField.getAttribute("value"),
                "Данные в поле 'Дата рождения' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Город'")
    @Test
    public void cityTest() {
        WebElement cityField = houseCalculatePage.getCityField();
        cityField.click();
        WebElement cityOption = houseCalculatePage.getCityOptionField();
        cityOption.click();
        Assertions.assertEquals("Москва", cityOption.getText(),
                "Данные в поле 'Город' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Год постройки дома'")
    @Test
    public void yearBuiltTest() {
        WebElement yearBuiltField = houseCalculatePage.getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys("2020");
        Assertions.assertEquals("2020", yearBuiltField.getAttribute("value"),
                "Данные в поле 'Год постройки дома' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Стены'")
    @Test
    public void wallsTest() {
        WebElement wallsField = houseCalculatePage.getWallsField();
        wallsField.click();
        WebElement wallsOption = houseCalculatePage.getWallsOptionField();
        wallsOption.click();
        Assertions.assertEquals("Дерево", wallsOption.getText(),
                "Данные в поле 'Стены' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Географическое расположение'")
    @Test
    public void locationTest() {
        WebElement locationField = houseCalculatePage.getLocationField();
        locationField.click();
        WebElement locationOption = houseCalculatePage.getLocationOptionField();
        locationOption.click();
        Assertions.assertEquals("Пригород", locationOption.getText(),
                "Данные в поле 'Географическое расположение' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в полях 'Программа страхования'")
    @Test
    public void insuranceProgramButtonTest() {
        WebElement insuranceProgramButton = houseCalculatePage.getInsuranceProgramButton();
        insuranceProgramButton.click();
        WebElement pressedInsuranceProgramButton = houseCalculatePage.getPressedInsuranceProgramButton();
        pressedInsuranceProgramButton.click();
        Assertions.assertEquals(insuranceProgramButton.getText(), pressedInsuranceProgramButton.getText(),
                "Данные в поле 'Программа страхования' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Переодичность оплаты'")
    @Test
    public void paymentIntervalsButtonTest() {
        WebElement paymentIntervalsButton = houseCalculatePage.getPaymentIntervalsButton();
        paymentIntervalsButton.click();
        WebElement pressedPaymentIntervalsButton = houseCalculatePage.getPressedPaymentIntervalsButtonButton();
        pressedPaymentIntervalsButton.click();
        Assertions.assertEquals(paymentIntervalsButton.getText(), pressedPaymentIntervalsButton.getText(),
                "Данные в поле 'Переодичность оплаты' не соответствуют введенным.");
    }

    @DisplayName("Проверка перехода на страницу оформления заявки после нажатия на кнопку 'Оформить'")
    @Test
    public void applicationButtonTest() {
        houseCalculatePage.settingValues();
        WebElement applicationButton = houseCalculatePage.getApplicationButton();
        applicationButton.click();
        WebElement applicationHouseProcessingFlag = houseCalculatePage.getApplicationHouseProcessingFlag();
        Assertions.assertTrue(applicationHouseProcessingFlag.isEnabled(),
                "Перехода на страницу оформления заявки не произошло.");
    }
}