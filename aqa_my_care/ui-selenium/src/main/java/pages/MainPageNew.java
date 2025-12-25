package pages;

import core.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MainPageNew extends BasePage {

    @FindBy(xpath = "//*[text()='Войти']")
    protected WebElement enterButton;

    @FindBy(xpath = "//*[text()='Частным клиентам']")
    protected WebElement privateClientsButton;

    @FindBy(xpath = "//*[text()='Корпоративным клиентам']")
    protected WebElement forCorporateClientsButton;

    @FindBy(xpath = "//*[text()='Контакты']")
    protected WebElement contactsButton;

    @FindBy(xpath = "//button[@aria-label='Тема оформления']")
    protected WebElement designThemeButton;

    @FindBy(xpath = "//button[@aria-label = 'Язык']")
    protected WebElement languageButton;

    @FindBy(xpath = "//*[text()='Финансы']")
    protected WebElement financeButton;

    @FindBy(xpath = "//span[text()='Страхование кредитов']")
    protected WebElement financialRisksButton;

    @FindBy(xpath = "//span[text()='Финансовые риски']")
    protected WebElement creditInsuranceButton;

    @FindBy(xpath = "//*[text()='Здоровье']")
    protected WebElement healthButton;

    @FindBy(xpath = "//span[text()='ДМС для бизнеса']")
    protected WebElement DMSForBusinessButton;

    @FindBy(xpath = "//span[text()='Несчастный случай']")
    protected WebElement accidentButton;

    @FindBy(xpath = "//*[text()='Риски']")
    protected WebElement risksButton;

    @FindBy(xpath = "//span[text()='Страхование строительно-монтажных работ']")
    protected WebElement insuranceOfConstructionAndInstallationWorksButton;

    @FindBy(xpath = "//span[text()='Страхование грузов']")
    protected WebElement cargoInsuranceButton;

    @FindBy(xpath = "//*[text()='Недвижимость']")
    protected WebElement realEstateButton;

    @FindBy(xpath = "//span[text()='Страхование зданий']")
    protected WebElement buildingInsuranceButton;

    @FindBy(xpath = "//span[text()='Страхование коммерческой недвижимости']")
    protected WebElement commercialPropertyInsuranceButton;

    @FindBy(xpath = "//*[text()='Авиация']")
    protected WebElement aviationButton;

    @FindBy(xpath = "//*[text()='Авто']")
    protected WebElement autoButton;

    @FindBy(xpath = "//*[text()='Имущество']")
    protected WebElement propertyButton;

    @FindBy(xpath = "//span[text()='Дом']")
    protected WebElement homeButton;

    @FindBy(xpath = "//span[text()='Квартира']")
    protected WebElement apartmentButton;

    @FindBy(xpath = "//*[text()='Отдых']")
    protected WebElement restButton;

    @FindBy(xpath = "//span[text()='Путешествие']")
    protected WebElement journeyButton;

    @FindBy(xpath = "//span[text()='ДМС']")
    protected WebElement DMSButton;

    @FindBy(xpath = "//*[text()='Отзывы клиентов ']")
    protected WebElement customerReviewsButton;

    @FindBy(xpath = "//*[text()='Вакансии ']")
    protected WebElement vacanciesButton;

    @FindBy(xpath = "//*[text()='Наши офисы ']")
    protected WebElement ourOfficesButton;

    @FindBy(xpath = "//*[text()='О компании ']")
    protected WebElement aboutTheCompanyButton;

    @FindBy(xpath = "//div[contains(@class, 'swiper-slide-active')]//button[contains(., 'Читать полностью')]")
    private WebElement newsButton;

    public MainPageNew() {

    }

    public void scrollPageDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public NewsPage clickNewsButton() {
        scrollPageDown();
        customWaits.waitForClickable(newsButton).click();
        return new NewsPage();
    }

    public LoginPageNew clickToEnterButton() {
        customWaits.waitForClickable(enterButton).click();
        return new LoginPageNew();
    }

    public MainPageNew clickToCorporateClientsButton() {
        customWaits.waitForClickable(forCorporateClientsButton).click();
        return this;
    }

    public MainPageNew pointToRisc() {
        customWaits.waitForClickable(risksButton).click();
        return this;
    }

    public CommercialPropertyInsurancePage clickToInsuranceOfConstructionAndInstallationWorksButton() {
        customWaits.waitForClickable(insuranceOfConstructionAndInstallationWorksButton).click();
        return new CommercialPropertyInsurancePage();
    }

    public ReviewsPage clickToReviewsButton() {
        customWaits.waitForClickable(customerReviewsButton).click();
        return new ReviewsPage();
    }

    public SubmittingAnApplicationForCargoInsurancePage clickToCargoInsuranceButton() {
        customWaits.waitForClickable(cargoInsuranceButton).click();
        return new SubmittingAnApplicationForCargoInsurancePage();
    }
}