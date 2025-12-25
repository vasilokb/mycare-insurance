package epics.epick_1.registration_authorization;

import core.BaseTestsNew;
import driver.WebDriverFactoryNew;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.LoginPageNew;
import pages.MainPageNew;
import utils.DriverSingleton;

public class AuthorizationByPhoneOrEmail extends BaseTestsNew {

    private MainPageNew mainPageNew = new MainPageNew();
    private LoginPageNew loginPageNew = new LoginPageNew();

    @Test
    void authorization() {
        String validLogin = "test@test.ru";
        String expectedUrl = "http://172.17.1.36/";
        String currentUrl = DriverSingleton.getDriver().getCurrentUrl();

        mainPageNew.clickToEnterButton();
        loginPageNew.sendToPhoneOrEmailTextField(validLogin)
            .clickToEnterButton();
        Assertions.assertEquals(expectedUrl, currentUrl, "URL не совпадает с ожидаемым");
    }
}
