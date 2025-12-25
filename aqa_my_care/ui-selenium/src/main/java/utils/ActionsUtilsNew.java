package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtilsNew {
    WebDriver driver;

    public ActionsUtilsNew(WebDriver driver) {
        this.driver = driver;
    }

    public void cleanTextField(WebElement element) {
        element.click();
        element.clear();
    }

    public void sendText(WebElement textField, String text) {
        textField.sendKeys(text);
   }

   public void moveToElement(WebElement element) {
       Actions actions = new Actions(driver);
       actions.moveToElement(element);
   }
}
