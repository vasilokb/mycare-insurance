package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CommercialPropertyInsurancePage extends MainPageNew {

    @FindBy(xpath = "//*[text()='Оформить']")
    private WebElement submitButton;

    public CommercialRealEstateCalculationPage clickToSubmitButton() {
        customWaits.waitForClickable(submitButton).click();
        return new CommercialRealEstateCalculationPage();
    }
}
