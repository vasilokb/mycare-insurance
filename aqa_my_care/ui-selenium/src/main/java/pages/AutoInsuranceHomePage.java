package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;

import java.util.List;

public class AutoInsuranceHomePage extends BasePage {

    private final ActionsUtil actions = new ActionsUtil(driver);

    @FindBy(xpath = "//button[text()='Информация']")
    private List<WebElement> infoField;

    @FindBy(xpath = "//button[text()='Условия']")
    private List<WebElement> conditionsField;

    @FindBy(xpath = "//button[text()='Частые вопросы']")
    private List<WebElement> questionsField;

    @FindBy(xpath = "//a[text()='Оформить']")
    private List<WebElement> checkoutButtonField;

    @FindBy(xpath = "//p[@class = 'MuiTypography-root MuiTypography-body1 ymh7NjCx css-tow03x']")
    private List<WebElement> registrationButtonField;

    /* Блок "Информация" */
    @FindBy(xpath = "//h4[contains(text(), 'Вы можете оформить полис')]")
    private List<WebElement> insurancePolicyDescription;

    @FindBy(xpath = "//h6[contains(text(), 'В каких случаях')]")
    private List<WebElement> policyHelpCases;

    @FindBy(xpath = "//div[@class = 'rZKP6KGT']")
    private List<WebElement> policyDocumentsInfo;

    /* Блок "Условия" */

    @FindBy(xpath = "//h4[contains(text(), 'Автострахование в «MyCare» ')]")
    private WebElement autoInsuranceOverview;

    @FindBy(xpath = "//div[contains(text(), 'Для оформления страхового полиса авто необходимо:')]/following-sibling::ul")
    private List<WebElement> autoRequirementsList;

    @FindBy(xpath = "//div[@class = 'E2pI1Oke MuiBox-root css-0']")
    private List<WebElement> summaryInsuranceConditionsField;

    /* Блок "Частые вопросы" */

    @FindBy(xpath = "//div[@id = 'panel1-header']")
    private List<WebElement> policyExclusionsQuestion;

    @FindBy(xpath = "//div[@id = 'panel2-header']")
    private List<WebElement> multiCountryPolicyQuestion;

    @FindBy(xpath = "(//div[@id='panel3-header'])[1]")
    private List<WebElement> travelPolicyInTripQuestion;

    @FindBy(xpath = "(//div[@id='panel3-header'])[2]")
    private List<WebElement> osagoVsKaskoQuestion;

    @FindBy(xpath = "(//div[@id='panel3-header'])[3]")
    private List<WebElement> insuranceCaseActionQuestion;

    public AutoInsuranceHomePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/insurance/car");
    }

    /* Методы взаимодействия с элементами страницы */

    @Step("Клик по вкладке 'Информация'")
    public void clickInfoField() {
        infoField.get(0).click();
    }

    @Step("Клик по вкладке 'Условия'")
    public void clickConditionsField() {
        conditionsField.get(0).click();
    }

    @Step("Клик по вкладке 'Частые вопросы'")
    public void clickQuestionsField() {
        questionsField.get(0).click();
    }

    @Step("Клик по кнопке 'Оформить'")
    public void clickCheckoutButton() {
        checkoutButtonField.get(0).click();
    }

    @Step("Клик по кнопке 'Регистрация'")
    public void clickRegistrationButton() {
        registrationButtonField.get(0).click();
    }

    @Step("Получение текста из описания полиса")
    public String getInsurancePolicyDescription() {
        return insurancePolicyDescription.get(0).getText();
    }

    @Step("Проверка видимости блока 'В каких случаях поможет полис'")
    public boolean isPolicyHelpCasesVisible() {
        return policyHelpCases.get(0).isDisplayed();
    }

    @Step("Проверка видимости информации о документах")
    public boolean isPolicyDocumentsInfoVisible() {
        return policyDocumentsInfo.get(0).isDisplayed();
    }

    @Step("Получение текста из блока 'Автострахование в «MyCare»'")
    public String getAutoInsuranceOverviewText() {
        return autoInsuranceOverview.getText();
    }

    @Step("Получение списка требований для автострахования")
    public List<WebElement> getAutoRequirementsList() {
        return autoRequirementsList;
    }

    @Step("Проверка видимости блока 'Частые вопросы: Исключения'")
    public boolean isPolicyExclusionsQuestionVisible() {
        return policyExclusionsQuestion.get(0).isDisplayed();
    }

    @Step("Проверка видимости блока 'Как оформить полис на несколько стран'")
    public boolean isMultiCountryPolicyQuestionVisible() {
        return multiCountryPolicyQuestion.get(0).isDisplayed();
    }

    @Step("Проверка видимости блока 'Могу ли я оформить полис, находясь в поездке'")
    public boolean isTravelPolicyInTripQuestionVisible() {
        return travelPolicyInTripQuestion.get(0).isDisplayed();
    }

    @Step("Проверка видимости блока 'Чем отличается ОСАГО от КАСКО'")
    public boolean isOsagoVsKaskoQuestionVisible() {
        return osagoVsKaskoQuestion.get(0).isDisplayed();
    }

    @Step("Проверка видимости блока 'Что делать при наступлении страхового случая'")
    public boolean isInsuranceCaseActionQuestionVisible() {
        return insuranceCaseActionQuestion.get(0).isDisplayed();
    }

}
