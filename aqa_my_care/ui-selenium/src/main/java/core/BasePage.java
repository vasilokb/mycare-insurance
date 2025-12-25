package core;

import com.codeborne.selenide.webdriver.WebDriverFactory;
import driver.WebDriverFactoryNew;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ActionsUtilsNew;
import utils.DriverSingleton;
import waits.WaitsUtilsNew;

import java.time.Duration;

public abstract class BasePage {
   protected WebDriver driver;
   protected WaitsUtilsNew customWaits;
   protected WebDriverWait wait;
   protected ActionsUtilsNew customActions;

   public BasePage() {
       this.driver = DriverSingleton.getDriver();
       this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       this.customWaits = new WaitsUtilsNew(driver);
       this.customActions = new ActionsUtilsNew(driver);

       if (DriverSingleton.isDriverInitialized()) {
           PageFactory.initElements(driver, this);
       }
   }
}
