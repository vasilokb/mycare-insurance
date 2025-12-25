package pages;

import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import static waits.WaitsUtils.waitElementsIsVisible;

@Getter
public class RegistrationPage extends BasePage {

    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstNameField;
    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameField;
    @FindBy(xpath = "//input[@name='middleName']")
    private WebElement middleNameField;
    @FindBy(xpath = "//input[@name='phoneNumber']")
    private WebElement phoneNumberField;
    @FindBy(xpath = "//input[@name='dateOfBirth']")
    private WebElement birthDateField;
    @FindBy(xpath = "//button[text()='Далее']")
    private WebElement nextButton;
    @FindBy(xpath = "//input[@name='email']")
    private WebElement emailField;
    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordField;
    @FindBy(xpath = "//input[@name='repeatPassword']")
    private WebElement repeatPasswordField;
    @FindBy(xpath = "//input[@name='agreement']")
    private WebElement policyAgreementButton;
    @FindBy(xpath = "//button[text()='Регистрация']")
    private WebElement registrationButton;
    @FindBy(xpath = "//button[text()='Регистрация']/preceding-sibling::button")
    private WebElement backButton;
    @FindBy(xpath = "//input[@name='firstName']/parent::div/following-sibling::p")
    private WebElement firstNameBlock;
    @FindBy(xpath = "//button[text()='Физическое лицо']")
    private WebElement physicalPersonButton;
    @FindBy(css = "p[id*='-helper-text']")
    private WebElement errorMessage;
    public RegistrationPage() {
        PageFactory.initElements(driver, this); //инициализируем данный класс
    }

    public void setValidDataFirstStep(String firstName, String lastName, String middleName, String phoneNumber, String birthDate){
        clearField(this.getFirstNameField());
        setDataToField(this.getFirstNameField(), firstName);
        clearField(this.getLastNameField());
        setDataToField(this.getLastNameField(), lastName);
        clearField(this.getMiddleNameField());
        setDataToField(this.getMiddleNameField(), middleName);
        setDataToField(this.getPhoneNumberField(), phoneNumber);
        setDataToField(this.getBirthDateField(), birthDate);
    }

    public void setValidDataSecondStep(String email, String password){
        clearField(this.getEmailField());
        setDataToField(this.getEmailField(), email);
        clearField(this.getPasswordField());
        setDataToField(this.getPasswordField(), password);
        clearField(this.getRepeatPasswordField());
        setDataToField(this.getRepeatPasswordField(), password);
    }

    public void setDataToField (WebElement element, String data){
        clearField(element);
        element.sendKeys(data);
    }

    public void clearField(WebElement element){
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.BACK_SPACE);
    }

    public void clickNextButton(){
        nextButton.click();
    }
    public boolean checkErrorFillingOfElement(){
        try {
            waitElementsIsVisible(By.cssSelector("p[id*='-helper-text']"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAgreementCheckBox(){
        policyAgreementButton.click();
    }
    public void clickRegistrationButton(){
        registrationButton.click();
    }
    public boolean checkRegistrationButton(){
        try {
            registrationButton.click();
            return true;
        } catch (Exception e) {
            // Если произошло исключение, кнопка не кликабельна
            return false;
        }
    }

    public void clickBackRegistrationButton(){
        backButton.click();
    }

    public static String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }
}