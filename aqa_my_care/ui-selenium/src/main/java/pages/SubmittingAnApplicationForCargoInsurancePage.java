package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SubmittingAnApplicationForCargoInsurancePage extends MainPageNew {

    @FindBy(xpath = "//*[text()='Оформить']")
    private WebElement submitAnApplicationButton;

    public CalculationOfCargoInsurancePage clickToSubmitButton() {
        customWaits.waitForClickable(submitAnApplicationButton).click();
        return new CalculationOfCargoInsurancePage();
    }
}
