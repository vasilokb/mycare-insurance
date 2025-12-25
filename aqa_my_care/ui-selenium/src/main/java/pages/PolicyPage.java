package pages;


import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class PolicyPage extends BasePage {

    @FindBy(xpath = "//button[contains(@class, '94ge7y')]")
    private List<WebElement> tab;

    @FindBy(xpath = "//label[text()='Продукт']/../div/div")
    private WebElement productSelectedOption;

    @FindBy(xpath = "//label[text()='Статус заявки']/../div/div")
    private WebElement statusSelectedOption;

    @FindBy(xpath = "//li[contains (@class, 'css-btjjxw')]")
    private List<WebElement> filterOptions;

    @FindBy(xpath = "//p[contains (@class, '1t1wxwn')]")
    private List<WebElement> statuses;

    @FindBy(xpath = "//h4")
    private List<WebElement> productNames;

    @FindBy(xpath = "//div[contains (@class, 'css-r3xo40')]")
    private List<WebElement> select;


    public PolicyPage() {
        init();
    }

    @Step("Выбор таба")
    public void clickTab(int indexTab) {
        tab.get(indexTab).click();
    }

    public String getWebElementText(WebElement webElement) {
        return webElement.getText();
    }

    public List<String> getListText(List<WebElement> listWebElement) {
        return listWebElement.stream().map(s -> s.getText()).collect(Collectors.toList());
    }

    public void selectProductOption(int index) {
        clickProductSelectedOption();
        filterOptions.get(index).click();
    }

    public void selectStatusOption(int index) {
        clickStatusSelectedOption();
        filterOptions.get(index).click();
    }

    public void clickProductSelectedOption() {
        productSelectedOption.click();
    }

    public void clickStatusSelectedOption() {
        statusSelectedOption.click();
    }

}


