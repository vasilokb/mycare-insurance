package epics.epic_7.US_7_2_0_1;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.Assertions;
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
@Story(value = "US-7.2.0.1 Отправка заявки на оформление страхования (Дом) - Оформление")
@Link(value = "MYCR-1916", url = "https://jira.astondevs.ru/browse/MYCR-1916")
@TmsLink("https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_id=6949")
@DisplayName("Позитивные проверки отправки заявки на оформление страхования дома (страница оформления)")
public class SendApplicationHouseFormalizationValidTests extends BaseTests {

    private PropertyServiceSendApplicationHousePage houseFormalizationPage = new PropertyServiceSendApplicationHousePage();

    public void preconditions() {
        houseFormalizationPage.switchToFormalizationPage();
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Регион'")
    @Test
    public void regionTest() {
        preconditions();
        WebElement regionField = houseFormalizationPage.getRegionFieldPath();
        regionField.click();
        regionField.sendKeys("Саратовская область");
        Assertions.assertEquals("Саратовская область", regionField.getAttribute("value"),
                "Данные в поле 'Регион' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Район'")
    @Test
    public void districtTest() {
        preconditions();
        WebElement districtField = houseFormalizationPage.getDistrictField();
        districtField.click();
        districtField.sendKeys("Кировский");
        Assertions.assertEquals("Кировский", districtField.getAttribute("value"),
                "Данные в поле 'Район' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Город'")
    @Test
    public void cityTest() {
        preconditions();
        WebElement cityField = houseFormalizationPage.getCityFormalizationField();
        cityField.click();
        cityField.sendKeys("Саратов");
        Assertions.assertEquals("Саратов", cityField.getAttribute("value"),
                "Данные в поле 'Город' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Улица'")
    @Test
    public void streetTest() {
        preconditions();
        WebElement streetField = houseFormalizationPage.getStreetField();
        streetField.click();
        streetField.sendKeys("Московская");
        Assertions.assertEquals("Московская", streetField.getAttribute("value"),
                "Данные в поле 'Улица' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Дом'")
    @Test
    public void houseTest() {
        preconditions();
        WebElement houseField = houseFormalizationPage.getHouseField();
        houseField.click();
        houseField.sendKeys("215");
        Assertions.assertEquals("215", houseField.getAttribute("value"),
                "Данные в поле 'Дом' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Корпус'")
    @Test
    public void hullTest() {
        preconditions();
        WebElement hullField = houseFormalizationPage.getHullField();
        hullField.click();
        hullField.sendKeys("3");
        Assertions.assertEquals("3", hullField.getAttribute("value"),
                "Данные в поле 'Корпус' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Дата начала страхования'")
    @Test
    public void insuranceStartDateTest() {
        preconditions();
        WebElement insuranceStartDateField = houseFormalizationPage.getInsuranceStartDateField();
        insuranceStartDateField.click();
        insuranceStartDateField.sendKeys("05.04.2025");
        Assertions.assertEquals("05.04.2025", insuranceStartDateField.getAttribute("value"),
                "Данные в поле 'Дата начала страхования' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректного отображения данных в поле 'Дата окончания страхования'")
    @Test
    public void insuranceEndDateTest() {
        preconditions();
        WebElement insuranceEndDateField = houseFormalizationPage.getInsuranceEndDateField();
        insuranceEndDateField.click();
        insuranceEndDateField.sendKeys("05.07.2025");
        Assertions.assertEquals("05.07.2025", insuranceEndDateField.getAttribute("value"),
                "Данные в поле 'Дата окончания страхования' не соответствуют введенным.");
    }

    @DisplayName("Проверка корректной работы чекбокса 'Даю согласие на обработку данных'")
    @Test
    public void consentTest() {
        preconditions();
        WebElement consentCheckbox = houseFormalizationPage.getConsentCheckbox();
        consentCheckbox.click();
        Assertions.assertTrue(consentCheckbox.isSelected(), "Чекбокс не активен");
    }
}