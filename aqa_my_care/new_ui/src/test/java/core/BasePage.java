package core;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class BasePage {

    private static final Logger log = LoggerFactory.getLogger(BasePage.class);

    public void openPage(String url) {
        log.info("Opening page: {}", url);
        Selenide.open(url);
    }

    public String getTitle() {
        String title = Selenide.title();
        log.info("Getting title: {}", title);
        return title;
    }

    public String getCurrentUrl() {
        String currentUrl = WebDriverRunner.url();
        log.info("Getting current URL: {}", currentUrl);
        return currentUrl;
    }


    public void waitForElementToBeVisible(SelenideElement element){
        log.info("Waiting for element to be visible...");
        element.shouldBe(Condition.visible);
    }

    public void waitForElementToBePresent(SelenideElement element){
        log.info("Waiting for element to be present...");
        element.shouldBe(Condition.exist);
    }

    public void click(SelenideElement element) {
        log.info("Clicking on element...");
        element.click();
    }

    public void setText(SelenideElement element, String text) {
        log.info("Setting text: '{}' for element...", text);
        element.setValue(text);
    }

    public String getText(SelenideElement element) {
        String text = element.getText();
        log.info("Getting text: '{}' from element...", text);
        return text;
    }

    public String getAttribute(SelenideElement element, String attribute) {
        String attrValue = element.getAttribute(attribute);
        log.info("Getting attribute: '{}' with value: '{}' from element...", attribute, attrValue);
        return attrValue;
    }

    public void waitForElementToDisappear(SelenideElement element){
        log.info("Waiting for element to disappear...");
        element.shouldBe(Condition.disappear);
    }

    public void waitForElementToBeClickable(SelenideElement element){
        log.info("Waiting for element to be clickable...");
        element.shouldBe(Condition.enabled);
    }

    public boolean isElementVisible(SelenideElement element) {
        boolean isVisible = element.is(Condition.visible);
        log.info("Checking if element is visible: {}", isVisible);
        return isVisible;
    }

    public boolean hasElementAttribute(SelenideElement element, String attributeName) {
        boolean hasAttribute = element.has(Condition.attribute(attributeName));
        log.info("Checking if element has attribute '{}': {}", attributeName, hasAttribute);
        return hasAttribute;
    }

    public void scrollIntoView(SelenideElement element) {
        log.info("Scrolling element into view...");
        element.scrollIntoView(true);
    }

    public void waitForElementToBeStale(SelenideElement element)  {
        log.info("Waiting for element to be stale...");
        element.shouldNot(Condition.exist);
    }

    public String getCssValue(SelenideElement element, String cssProperty) {
        String cssValue = element.getCssValue(cssProperty);
        log.info("Getting CSS value: '{}' of property: '{}' from element...", cssValue, cssProperty);
        return cssValue;
    }

}