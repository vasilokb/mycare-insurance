package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Properties;

public class WebDriverFactory {
    private WebDriver driver;
    private final String WINDOW_DIMENSION = "--window-size=1920,1080";
    private final String HEADLESS = "--headless";

    public WebDriver getFactoryDriver(String config) {
        Properties properties = PropertyReader.getProperties(config);
        boolean isHeadlessModeOn = Boolean.parseBoolean(properties.getProperty("headlessMode"));
        switch (properties.getProperty("browser")) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments(WINDOW_DIMENSION);
                if (isHeadlessModeOn) {
                    chromeOptions.addArguments(HEADLESS);
                }
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments(WINDOW_DIMENSION);
                if (isHeadlessModeOn) {
                    firefoxOptions.addArguments(HEADLESS);
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments(WINDOW_DIMENSION);
                if (isHeadlessModeOn) {
                    edgeOptions.addArguments(HEADLESS);
                }
                driver = new EdgeDriver(edgeOptions);
                break;
            default:
                throw new IllegalArgumentException("Wrong browser choose!");
        }
        return driver;
    }
}
