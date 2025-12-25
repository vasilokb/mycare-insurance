package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

public class InsuranceAviationPage extends BasePage {

    @FindBy(xpath = "//section//a[@href='/insurance/aviation/filling']")
    private WebElement buttonExecution;

    @FindBy(xpath = "//button [contains (@class, 'MuiButtonBase-root MuiTab-root MuiTab-textColorPrimary')]")
    private List<WebElement> carousel;

    @FindBy(xpath = "//div[contains(@class, 'MuiAccordionSummary-content')]")
    private List<WebElement> questions;

    @FindBy(xpath = "//div[contains(@class, 'vertical MuiCollapse-entered')]")
    private List<WebElement> sectionContent;

    @FindBy(xpath = "//div[@class='wJYZFDwx']/h4")
    private WebElement titleInfo;

    @FindBy(xpath = "//div[@class='hGrOxxXZ']//h6")
    private WebElement priceInfo;

    @FindBy(xpath = "//div[@class = 'wJYZFDwx']/h6")
    private WebElement titleHelp;

    @FindBy(xpath = "//div[@class='OHuFAnI0']/h4")
    private WebElement titleCondition;

    @FindBy(xpath = "//div[@class='OHuFAnI0']//li")
    private List<WebElement> conditions;

    @FindBy(xpath = "//ul[@class='cWTQhxrp']/li")
    private List<WebElement> information;

    @FindBy(xpath = "//div[@class='OHuFAnI0']/div/div[@class='MuiBox-root css-0']")
    private WebElement titleRequirements;

    @FindBy(xpath = "//div[@class='MuiBox-root css-0']/h6[contains(@class, 'css-ud39yk')]")
    private List<WebElement> attributes;

    @FindBy(xpath = "//div[@class='MuiBox-root css-0']/h6[contains(@class, 'css-1w5ans0')]")
    private List<WebElement> attributesDetails;

    public InsuranceAviationPage() {
        init();
        open("http://172.17.1.36/insurance/aviation");
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getInfoContent() {
        return information.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Клик по карусели")
    public void clickCarouselPositions(int indexPosition) {
        carousel.get(indexPosition).click();
    }

    @Step("Клик по вопросу")
    public void clickQuestion(int indexQuestion) {
        questions.get(indexQuestion).click();
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getQuestionTexts() {
        return questions.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Чтение текста-ответа")
    public String getSectionContent(int index) {
        return sectionContent.get(index).getText();
    }

    @Step("Чтение заглавия из вкладки")
    public String getTitleInfo() {
        return titleInfo.getText();
    }

    @Step("Отображение текста-ответа")
    public boolean isContentPresent(int index) {
        return isElementPresent(sectionContent.get(index));
    }

    @Step("Чтение текста из вкладки")
    public String getPriceInfo() {
        return priceInfo.getText();
    }

    @Step("Чтение заглавия из вкладки")
    public String getTitleCondition() {
        return titleCondition.getText();
    }

    @Step("Чтение списка условий из вкладки")
    public List<String> getConditionContent() {
        return conditions.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Чтение текста из вкладки")
    public String getTitleRequirement() {
        return titleRequirements.getText();
    }

    @Step("Чтение списка атрибутов из вкладки")
    public List<String> getAttributes() {
        return attributes.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Чтение списка деталей атрибутов из вкладки")
    public List<String> getAttributesDetails() {
        return attributesDetails.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Нажатие на кнопку - Оформить")
    public void clickButtonExecution() {
        buttonExecution.click();
    }

    @Step ("Получение URL-адреса")
    public String getInsuranceAviationFormUrl() {
        return driver.getCurrentUrl();
    }
}