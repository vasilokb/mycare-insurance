package pages;

import core.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ReviewsPage extends BasePage {

    @FindBy(xpath = "//button[@aria-label='Go to page 1']")
    private WebElement tabOneButton;

    @FindBy(xpath = "//button[@aria-label='Go to page 2']")
    private WebElement tabTwoButton;

    @FindBy(xpath = "//button[@aria-label='Go to page 3']")
    private WebElement tabThreeButton;

    @FindBy(xpath = "//button[@aria-label='Go to previous page']")
    private WebElement tabPreviousButton;

    @FindBy(xpath = "//button[@aria-label='Go to next page']")
    private WebElement tabNextButton;

    public ReviewsPage() {

    }

    public ReviewsPage switchToTab(int tabNumber) {
        switch (tabNumber) {
            case 1:
                return switchToTabOne();
            case 2:
                return switchToTabTwo();
            case 3:
                return switchToTabThree();
            default:
                throw new IllegalArgumentException("Tab " + tabNumber + " не существует");
        }
    }

    public ReviewsPage switchToTabOne() {
        customWaits.waitForClickable(tabOneButton).click();
        return this;
    }

    public ReviewsPage switchToTabTwo() {
        customWaits.waitForClickable(tabTwoButton).click();
        return this;
    }

    public ReviewsPage switchToTabThree() {
        customWaits.waitForClickable(tabThreeButton).click();
        return this;
    }

    public ReviewsPage goToPreviousTab() {
        customWaits.waitForClickable(tabPreviousButton).click();
        return this;
    }

    public ReviewsPage goToNextTab() {
        customWaits.waitForClickable(tabNextButton).click();
        return this;
    }
}
