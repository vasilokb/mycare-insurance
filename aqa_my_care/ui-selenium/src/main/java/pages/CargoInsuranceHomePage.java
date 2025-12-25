package pages;

import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;

import java.util.List;

@Getter
public class CargoInsuranceHomePage extends BasePage {

    private final ActionsUtil actions = new ActionsUtil(driver);

    @FindBy(xpath = "//button[text()='Информация']")
    private List<WebElement> infoField;

    @FindBy(xpath = "//button[text()='Условия']")
    private List<WebElement> conditionsField;

    @FindBy(xpath = "//button[text()='Частые вопросы']")
    private List<WebElement> questionsField;

    @FindBy(xpath = "//a[text()='Оформить']")
    private List<WebElement> checkoutButtonField;

    @FindBy(xpath = "//p[@class = 'MuiTypography-root MuiTypography-body1 cZVJ9rln css-tow03x']")
    private  List<WebElement> registrationButtonField;

    /* Блоки "Информация" */

    @FindBy(xpath = "(//div[@class = 'bM0sfbHh MuiBox-root css-1qm1lh'][1])")
    private List<WebElement> risksInfoField;

    @FindBy(xpath = "(//div[@class = 'bM0sfbHh MuiBox-root css-1qm1lh'][2])")
    private List<WebElement> exceptionInfoField;

    @FindBy(xpath = "//div[@class = 'bM0sfbHh MuiBox-root css-0']")
    private List<WebElement> documentsInfoField;

    /* Блоки "Условия" */

    @FindBy(xpath = "//div[@class = 'bM0sfbHh MuiBox-root css-1qm1lh']")
    private List<WebElement> apartmentInsuranceConditionsField;

    @FindBy(xpath = "//div[@class = 'bM0sfbHh MuiBox-root css-0']")
    private List<WebElement> summaryInsuranceConditionsField;

    /* Блоки "Частые Вопросы" */

    @FindBy(xpath = "//div[@id = 'panel1-header1']")
    private List<WebElement> commercialPurposesQuestionsField ;

    @FindBy(xpath = "//div[@id = 'panel2-header']")
    private List<WebElement> insuranceAmountQuestionsField ;

    @FindBy(xpath = "//div[@id = 'panel4-header']")
    private List<WebElement> insuranceEventQuestionsField ;

    public CargoInsuranceHomePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/corporate-insurance/insurance-cargo");
    }

    // Методы взаимодействия с элементами страницы
    @Step("Клик по кнопке 'Информация'")
    public void clickInfoField() {
        infoField.get(0).click();
    }

    @Step("Проверка видимости блоков 'Информация'")
    public boolean isInfoBlocksVisible() {
        return risksInfoField.stream().allMatch(WebElement::isDisplayed)
                && exceptionInfoField.stream().allMatch(WebElement::isDisplayed)
                && documentsInfoField.stream().allMatch(WebElement::isDisplayed);
    }

    @Step("Клик по кнопке 'Условия'")
    public void clickConditionsField() {
        conditionsField.get(0).click();
    }

    @Step("Проверка видимости блоков 'Условия'")
    public boolean isConditionsBlocksVisible() {
        return apartmentInsuranceConditionsField.stream().allMatch(WebElement::isDisplayed)
                && summaryInsuranceConditionsField.stream().allMatch(WebElement::isDisplayed);
    }

    @Step("Клик по вкладке 'Частые вопросы'")
    public void clickQuestionsField() {
        questionsField.get(0).click();
    }

    @Step("Проверка видимости блоков 'Частые вопросы'")
    public boolean isQuestionsBlocksVisible() {
        return commercialPurposesQuestionsField.stream().allMatch(WebElement::isDisplayed)
                && insuranceAmountQuestionsField.stream().allMatch(WebElement::isDisplayed)
                && insuranceEventQuestionsField.stream().allMatch(WebElement::isDisplayed);
    }

    @Step("Клик по кнопке 'Оформить'")
    public void clickCheckoutButton() {
        checkoutButtonField.get(0).click();
    }

    @Step("Клик по кнопке 'Регистрация'")
    public void clickRegistrationButton() {
        registrationButtonField.get(0).click();
    }
}
