package pages;

import db.DataFromSQL;
import io.qameta.allure.Step;
import org.joda.time.LocalDate;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.Connection;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.util.Assert;
import utils.ActionsUtil;
import utils.DatesForTests;

import java.time.Duration;
import java.util.List;
import java.util.regex.Pattern;

public class AdminPanelPage extends BasePage {


    private String modalVar;

    @FindBy(xpath = "//*[contains(@class, 'V0N7JAvj') and .//p[text()='Путешествия']]")
    private WebElement travellingLoc;

    @FindBy(xpath = "//li[contains(@class, 'MuiMenuItem-root') and contains(text(), 'Авиация')]")
    private WebElement aviationLoc;

    @FindBy(xpath = "//td[*[contains(text(), 'На рассмотрении')]]")
    private WebElement statusUnderConsideration;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/*[2]/span)[5]")
    private WebElement surnameLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[6]")
    private WebElement nameLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[7]")
    private WebElement patronymicLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[8]")
    private WebElement dateOfBirth;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[9]")
    private WebElement seriesLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[10]")
    private WebElement numberLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[11]")
    private WebElement dateOfIssueLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[12]")
    private WebElement issuedByLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[13]")
    private WebElement countryLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[14]")
    private WebElement regionLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[15]")
    private WebElement cityLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[16]")
    private WebElement streetLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[17]")
    private WebElement houseNumberLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[18]")
    private WebElement buildingNumberLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[19]")
    private WebElement apartmentNumberLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[20]")
    private WebElement emailLocator;

    @FindBy(xpath = "(//li[contains(@class, 'css-ansuzi')]/div[2]/span)[21]")
    private WebElement phoneNumberLocator;

    @FindBy(xpath = "//li[@class='MuiListItem-root MuiListItem-gutters MuiListItem-padding listItem css-1q7qhyk'][1]")
    private WebElement validityPeriodLocator;

    @FindBy(xpath = "(//li[contains(@class, 'MuiListItem-root')]//div[contains(@class, 'MuiListItemText-root')][2]/span)[2]")
    private WebElement calculatedCostLocator;

    @FindBy(xpath = "//button[@type='button' and text()='Одобрить']")
    private WebElement buttonApproveLocator;

    @FindBy(xpath = "//p[@class='MuiTypography-root MuiTypography-body1 css-uch75n'][2]")
    private WebElement checkIdApproveLocator;

    @FindBy(xpath = "//button[contains(@class, 'MuiButton-root') and contains(@class, 'MuiButton-contained') and contains(@class, 'MuiButton-colorPrimary') and text()='Закрыть']")
    private WebElement buttonCloseLocator;

    @FindBy(xpath = "//a[@href=\"/admin-panel/application-individuals\"]")
    private WebElement listApplicationsLocator;

    @FindBy(xpath = "//div[contains(@class, \"MuiBox-root\")][p[text()=\"Финансы\"]]")
    private WebElement financeButtonLocator;

    @FindBy(xpath = "//*[contains(@class, 'MuiBox-root' )]/following::*[text()]")
    private List<WebElement> modalListWebElementsLocator;

    @FindBy(xpath = "//label[text()='Статус заявки']")
    private WebElement applicationsStatusLocator;

    @FindBy(xpath = "//label[text()='Сортировка']")
    private WebElement sortedLocator;

    @FindBy(xpath = "//input[@placeholder='Клиент...']")
    private WebElement clientLocator;




    public AdminPanelPage() {
        init(); //инициализация необходимых компонентов
        open("http:/" +
                "/172.17.1.36/admin-panel/application-individuals");//открывает браузер
    }

    @Step("Клик по разделу Путешествия")
    public AdminPanelPage clikOnTravelling() {

        travellingLoc.click();
        return this;
    }

    @Step("проверочный клик")
    public AdminPanelPage clikOnAviation() {
        aviationLoc.click();
        return this;
    }

    @Step("Клик на 'На рассмотрении'")
    public AdminPanelPage clikOnConsideration() {
        statusUnderConsideration.click();
        return this;
    }

    @Step("Проверка поля 'Фамилия'")
    public AdminPanelPage checkSurname() {
        surnameLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkName() {
        nameLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkPatronymic() {
        patronymicLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkDateOfBirth() {
        dateOfBirth.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkSeries() {
        seriesLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkNumber() {
        numberLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkDateOfIssue() {
        dateOfIssueLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkIssuedBy() {
        issuedByLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkCountry() {
        countryLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkRegion() {
        regionLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkCity() {
        cityLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkStreet() {
        streetLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkHouseNumber() {
        houseNumberLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkBuildingNumber() {
        buildingNumberLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkApartmentNumber() {
        apartmentNumberLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkEmail() {
        emailLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkPhoneNumber() {
        phoneNumberLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkValidityPeriod() {
        validityPeriodLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage checkCalculatedCost() {
        calculatedCostLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage clickOnApproveButton() {
        buttonApproveLocator.click();
        return this;
    }

    @Step
    public AdminPanelPage checkIdApprove() {
        checkIdApproveLocator.isDisplayed();
        return this;
    }

    @Step
    public AdminPanelPage clickCloseButton() {
        buttonCloseLocator.click();
        return this;
    }
    @Step
    public AdminPanelPage clickListApplications(){
        listApplicationsLocator.click();
        return this;
    }

    @Step
    public AdminPanelPage checkButtonFinance(){
        financeButtonLocator.isDisplayed();
        return this;
    }
    @Step
    public AdminPanelPage checkModalElements(int id){
        modalVar = modalListWebElementsLocator.get(id).getText();
        System.out.println(modalVar);
        return this;
    }
    @Step
    public AdminPanelPage bdIdAssert(){
        String bdId = DataFromSQL.getDataAsString("SELECT travel_agreement_id FROM travel_service.travel_agreement WHERE travel_agreement_id = '" + modalVar + "'");
        System.out.println("запрос из бд"+bdId);
        Assertions.assertEquals(bdId, modalVar, "id doesn't match");
        return this;
    }
    @Step
    public AdminPanelPage checkPlaceholderApplication(){
        String statusText = applicationsStatusLocator.getText();
        Assertions.assertEquals("Статус заявки", statusText, "Текст плейсхолдера не соответствует ожидаемому значению");
        return this;
    }
    @Step
    public AdminPanelPage checkPlaceholderSorted(){
        String sortedText = sortedLocator.getText();
        Assertions.assertEquals("Сортировка", sortedText, "Текст плейсхолдера не соответствует ожидаемому значению");
        return this;
    }
    @Step
    public AdminPanelPage checkClient(){
        String sortedText = clientLocator.getAttribute("placeholder");
        Assertions.assertEquals("Клиент...", sortedText, "Текст плейсхолдера не соответствует ожидаемому значению");
        return this;
    }
    @Step
    public AdminPanelPage checkDataFormat(){
        String dateValueBirth = dateOfBirth.getText();
        String dateValueIssue = issuedByLocator.getText();
        String datePattern = "\\d{2}-\\d{2}-\\d{4}"; // Формат дд-мм-гггг
        boolean matches1 = Pattern.matches(datePattern, dateValueBirth);
        boolean matches2 = Pattern.matches(datePattern, dateValueIssue);
        System.out.println(dateValueBirth);
        System.out.println(dateValueIssue);
        Assertions.assertTrue(matches1, "Дата не соответствует формату дд-мм-гггг: " + dateValueBirth);
        Assertions.assertTrue(matches2, "Дата не соответствует формату дд-мм-гггг: " + dateValueIssue);
        return this;
    }
}
