package pages;

import driver.CreateWebDriver;
import io.qameta.allure.Step;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;
@Deprecated
public class BasePage {

    protected static WebDriver driver;

    // Конструктор по умолчанию
    public BasePage() {
        // Если драйвер не инициализирован, инициализируем его здесь
        if (driver == null) {
            driver = CreateWebDriver.getChrome();  // Пример инициализации драйвера
        }
    }

    @Step("Инициализируем драйвер")
    public static void setDriver() {
        driver = CreateWebDriver.getChrome();
    }

    @Step("Устанавливаем безголовый режим драйвера")
    public static void setHeadlessDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    public void open(String url) {
        driver.get(url);
    }

    public static String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Обновление текущей веб-страницы")
    public void refreshPage() {
        driver.navigate().refresh();
    }

    @Step("Инициализирует вебэлементы FindBy")
    public void init() {
        PageFactory.initElements(driver, this);
    }

    @Step("Проверка видимости/отображения элемента")
    public boolean isElementPresent(WebElement element) {
        try {
            element.isDisplayed();
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
