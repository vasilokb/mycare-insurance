package waits;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;


public class WaitsUtils {

    protected static WebDriver driver;

    public static WebElement waitElementsIsClickable(WebElement webElement) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(webElement));
    }

    public static WebElement waitElementsIsVisible(WebElement webElement) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(webElement));
    }

    public static Alert waitAlertIsPresent() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.alertIsPresent());
    }

    public static WebElement waitElementsIsVisible(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebDriver.Timeouts implicitlyWaits() {
        return (driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1)));
    }

    public static boolean waitUrlContent(String value) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains(value));
    }

    public static List<WebElement> waitElementsAreVisible(List<WebElement> elements) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public static WebElement waitPresenceOfElementLocated(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }
}