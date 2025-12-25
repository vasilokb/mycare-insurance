package utils;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.List;
import java.util.NoSuchElementException;
import static org.openqa.selenium.Keys.CONTROL;
import static org.openqa.selenium.Keys.DELETE;

public class ActionsUtil {
    private WebDriver driver;
    private Actions actions;

    public ActionsUtil(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    public static void chooseElementFromList(WebElement field, List<WebElement> elements, String targetElement) {
        field.click();
        elements.stream()
                .filter(element -> element.getText().equals(targetElement))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Элемент не найден: " + targetElement))
                .click();
    }

    // Метод очистки поля
    public void clearField(WebElement webElement) {
        webElement.click();
        actions.keyDown(CONTROL).sendKeys("a").keyUp(CONTROL).sendKeys(DELETE).perform();
    }

    // Метод заполнения поля
    public void setValue(WebElement webElement, String value) {
        clearField(webElement);
        actions.keyDown(CONTROL).sendKeys("a").keyUp(CONTROL).sendKeys(webElement, value).perform();
    }

    // Альтернативный метод заполнения поля
    public void setFieldValue(WebElement webElement, String value) {
        actions.moveToElement(webElement).click()
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .sendKeys(value)
                .build()
                .perform();
    }

    // Альтернативный метод заполнения поля
    public void altSetValue(WebElement webElement, String value) {
        clearField(webElement);
        webElement.click();
        actions.doubleClick().sendKeys(webElement, value).perform();
    }

    // Метод для выбора радиокнопки из списка
    public void selectRadioButton(List<WebElement> radioButtons, String value) {
        for (WebElement radioButton : radioButtons) {
            if (radioButton.getAttribute("value").equals(value)) {
                radioButton.click();
                break;
            }
        }
    }

    // Метод для выбора элемента из выпадающего списка
    public void selectElementFromDropdown(List<WebElement> dropdownOptions, String value) {
        for (WebElement option : dropdownOptions) {
            if (option.getText().equals(value)) {
                option.click();
                actions.perform();
                break;
            }
        }
    }

    // Альтернативный метод для выбора элемента из выпадающего списка
    public void alternativeSelectElementFromDropdown(List<WebElement> dropdownOptions, String value) {
        for (WebElement option : dropdownOptions) {
            if (option.getText().equals(value)) {
                actions.moveToElement(option).click().perform();
                break;
            }
        }
    }

    // Метод для работы с чекбоксами
    public void setCheckbox(WebElement checkbox, boolean isChecked) {
        if (checkbox.isSelected() != isChecked) {
            checkbox.click();
        }
    }

    // Метод для прокрутки к элементу и клику по нему
    public void moveToElementAndClick(WebElement webElement) {
        actions.moveToElement(webElement).click().perform();
    }
}