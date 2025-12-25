package epics.epic_7.US_7_2_0_0;
import core.BaseTests;
import pages.PropertyServiceHouseMainPage;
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
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import java.util.List;

@DisplayName("Проверка дополнительной информации на стартовой странице страхования (Дом)")
public class OtherTypesOfInsuranceTests extends BaseTests {

    private static PropertyServiceHouseMainPage propertyServiceHouseMainPage;

    @BeforeAll
    public static void preconditions() {
        propertyServiceHouseMainPage = new PropertyServiceHouseMainPage();
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @Feature(value = "PROPERTY SERVICE")
    @Severity(SeverityLevel.NORMAL)
    @Owner(value = "Хашаев Мовлади")
    @Story(value = "US-7.2.0.0 Стартовая страница для оформления страхования имущества (Дом)")
    @DisplayName("Проверка отображения панели с страховыми категориями для корпоративных клиентов.")
    @Link(value = "MYCR-1786", url = "https://jira.astondevs.ru/browse/MYCR-1786")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/43227")
    @Test
    public void corporateClientsButtonTest() {
        WebElement corporateClientsButton = propertyServiceHouseMainPage.getCorporateClientsButton();
        corporateClientsButton.click();

        List<WebElement> corporateClientsPageButtons = propertyServiceHouseMainPage.getCorporateClientsPageButtons();
        for (int i = 0; i < corporateClientsPageButtons.size(); i++) {
            String actualText = corporateClientsPageButtons.get(i).getText();
            String expectedText = propertyServiceHouseMainPage.corporateClientsButtonsTexts.get(i);
            Assertions.assertEquals(expectedText, actualText,
                    "Актуальный текст элемента на индексе " + i + " не совпадает с ожидаемым.");
        }
    }

    @DisplayName("Проверка раскрытия списка с услугами страхования финансов")
    @Test
    public void serviceListTest() {
        WebElement financeButton = propertyServiceHouseMainPage.getFinanceButton();
        financeButton.click();

        List<WebElement> serviceList = propertyServiceHouseMainPage.getServiceList();
        for (int i = 0; i < serviceList.size(); i++) {
            String actualText = serviceList.get(i).getText();
            String expectedText = propertyServiceHouseMainPage.serviceListTexts.get(i);
            Assertions.assertEquals(expectedText, actualText,
                    "Актуальный текст элемента на индексе " + i + " не совпадает с ожидаемым.");
        }
    }

    @DisplayName("Проверка перехода на страницу регистрации")
    @Test
    public void goToRegistrationPageTest() {
        propertyServiceHouseMainPage.open(propertyServiceHouseMainPage.insuranceHousePageLink);
        WebElement registrationPageLink = propertyServiceHouseMainPage.getRegistrationPageLink();
        registrationPageLink.click();
        Assertions.assertEquals(propertyServiceHouseMainPage.registrationPageLink,
                propertyServiceHouseMainPage.getCurrentUrl(), "Переход на страницу регистрации не произошел");
    }

    @DisplayName("Проверка возможности вернуться на предыдущую страницу с помощью кнопки 'Назад' в браузере")
    @Test
    public void backToInsuranceHousePageTest() {
        propertyServiceHouseMainPage.back();
        Assertions.assertEquals(propertyServiceHouseMainPage.insuranceHousePageLink,
                propertyServiceHouseMainPage.getCurrentUrl(), "Переход на предыдущую страницу не произошел");
    }

    @DisplayName("Проверка перехода на страницу страхования дома с помощью кнопки 'Оформить'")
    @Test
    public void pressInsuranceButtonTest() {
        WebElement insuranceButton = propertyServiceHouseMainPage.getInsuranceButton();
        insuranceButton.click();
        Assertions.assertEquals(propertyServiceHouseMainPage.insuranceHouseIssuancePageLink,
                propertyServiceHouseMainPage.getCurrentUrl(), "Переход на страницу регистрации не произошел");
    }
}