package core;

import driver.CreateWebDriver;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.MainPage;

public class BaseTests {
    protected static WebDriver driver;
    protected static MainPage mainPage;

    @BeforeAll
    public static void setUp() {
        driver = CreateWebDriver.getChrome();
        BasePage.setDriver();
        mainPage = new MainPage();
    }

    @AfterAll
    public static void tearDown() {
        driver.close();
        if (driver != null) {
            driver.quit();
        }
    }
}



