package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageNew extends MainPageNew {
    @FindBy(xpath = "//*[text()='Зарегистрироваться']")
    private WebElement registrationButton;

    @FindBy(xpath = "//input[@type='text'][@name='login']")
    private WebElement phoneOrEmailTextField;

    @FindBy(xpath = "//button[text() = 'Войти']")
    private WebElement enterButton;

    public LoginPageNew() {
        
    }

    public AuthorizationPageNew clickToRegistrationButton() {
        customWaits.waitForClickable(registrationButton).click();
        return new AuthorizationPageNew();
    }

    public LoginPageNew sendToPhoneOrEmailTextField(String text) {
        phoneOrEmailTextField.click();
        phoneOrEmailTextField.sendKeys(Keys.COMMAND + "a");
        phoneOrEmailTextField.sendKeys(Keys.BACK_SPACE);
        customActions.sendText(phoneOrEmailTextField, text);
        return this;
    }

    public LoginPageNew clickToEnterButton() {
        customWaits.waitForClickable(enterButton).click();
        return this;
    }
}
