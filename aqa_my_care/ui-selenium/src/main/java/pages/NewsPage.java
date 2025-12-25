package pages;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NewsPage extends BasePage {

    @FindBy(xpath = "//*[text()='Назад']")
    private WebElement backButton;

    public NewsPage() {

    }

    public MainPageNew clickBackButton() {
        customWaits.waitForClickable(backButton).click();
        return new MainPageNew();
    }

    public void verifyNewsPageOpened() {
        assertTrue(driver.getCurrentUrl().contains("/news"));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
