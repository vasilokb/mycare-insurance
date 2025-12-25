package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AuthorizationPageNew extends MainPageNew {

    @FindBy(xpath = "//*[text()='Регистрация']")
    private WebElement registrationSwitch;

    @FindBy(xpath = "//*[text()='Физическое лицо']")
    private WebElement individualSwitch;

    @FindBy(xpath = "//input[@name='email'][@type='text']")
    private WebElement emailTextField;

    @FindBy(xpath = "//input[@name='password'][@type='password']")
    private WebElement passwordTextField;

    @FindBy(xpath = "//input[@name='repeatPassword'][@type='password']")
    private WebElement repeatPasswordTextField;

    @FindBy(xpath = "//input[@name='agreement']")
    private WebElement agreementCheckbox;

    @FindBy(xpath = "//button[text()='Далее']")
    private WebElement nextButton;

    @FindBy(xpath = "//input[@name='lastName'][@type='text']")
    private WebElement lastNameTextField;

    @FindBy(xpath = "//input[@name='firstName'][@type='text']")
    private WebElement firstNameTextField;

    @FindBy(xpath = "//input[@name='middleName'][@type='text']")
    private WebElement middleNameTextField;

    @FindBy(xpath = "//input[@name='phoneNumber'][@type='text']")
    private WebElement phoneNumberTextField;

    @FindBy(xpath = "//button[@value='MALE'][@type='button']")
    private WebElement chooseGenderButton;

    @FindBy(xpath = "//input[@name='dateOfBirth'][@type='text']")
    private WebElement dateOfBirthTextField;

    @FindBy(xpath = "//button[@class='Ugv2PWip']")
    private WebElement submitButton;

    public AuthorizationPageNew() {

    }

    public AuthorizationPageNew clickToRegistrationSwitch() {
        customWaits.waitForClickable(registrationSwitch).click();
        return this;
    }

    public AuthorizationPageNew clickToIndividualSwitch() {
        customWaits.waitForClickable(individualSwitch).click();
        return this;
    }

    public AuthorizationPageNew enterTextToEmailTextField(String email) {
        customActions.cleanTextField(emailTextField);
        customActions.sendText(emailTextField, email);
        return this;
    }

    public AuthorizationPageNew enterTextToPasswordTextField(String password) {
        customActions.cleanTextField(passwordTextField);
        customActions.sendText(passwordTextField, password);
        return this;
    }

    public AuthorizationPageNew enterTextToRepeatPasswordTextField(String repeatPassword) {
        customActions.cleanTextField(repeatPasswordTextField);
        customActions.sendText(repeatPasswordTextField, repeatPassword);
        return this;
    }

    public AuthorizationPageNew putATickInAllAgreementCheckbox() {
        if (!agreementCheckbox.isSelected()) {
            agreementCheckbox.click();
        }
        return this;
    }

    public AuthorizationPageNew clickNext() {
        customWaits.waitForClickable(nextButton).click();
        return this;
    }

    public AuthorizationPageNew enterTextToLastNameTextField(String lastName) {
        customActions.sendText(lastNameTextField, lastName);
        return this;
    }

    public AuthorizationPageNew enterTextToFirstNameTextField(String firstName) {
        customActions.sendText(firstNameTextField, firstName);
        return this;
    }

    public AuthorizationPageNew enterTextToMiddleNameTextField(String middleName) {
        customActions.sendText(middleNameTextField, middleName);
        return this;
    }

    public AuthorizationPageNew enterPhoneNumberToPhoneNumberTextField(String phoneNumber) {
        customWaits.waitForClickable(phoneNumberTextField).click();
        customActions.sendText(phoneNumberTextField, phoneNumber);
        return this;
    }

    public AuthorizationPageNew chooseGender() {
        customWaits.waitForClickable(chooseGenderButton).click();
        return this;
    }

    public AuthorizationPageNew enterBirthDateToBirthDateTextField(String birthDate) {
        customWaits.waitForClickable(dateOfBirthTextField).click();
        customActions.sendText(dateOfBirthTextField, birthDate);
        return this;
    }

    public AuthorizationPageNew clickSubmitButton() {
        customWaits.waitForClickable(submitButton).click();
        return this;
    }
}
