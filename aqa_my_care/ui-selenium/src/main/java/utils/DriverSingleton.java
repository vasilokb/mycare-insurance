package utils;

import org.openqa.selenium.WebDriver;

public abstract class DriverSingleton {

    private static WebDriver driver;
    private static final String CONFIG_PATH = "src/test/resources/properties/browser.properties";

    private DriverSingleton() {
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            WebDriverFactory wdf = new WebDriverFactory();
            driver = wdf.getFactoryDriver(CONFIG_PATH);
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static boolean isDriverInitialized() {
        return driver != null;
    }
}

