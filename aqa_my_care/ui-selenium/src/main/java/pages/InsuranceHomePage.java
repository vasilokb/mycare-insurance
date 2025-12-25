package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;
import java.util.stream.Collectors;

public class InsuranceHomePage extends BasePage{

    // Выбор вкладки
    @FindBy(xpath = "//button[contains (@class , 'MuiButtonBase-root MuiTab-root MuiTab-textColorPrimary')]")
    private List<WebElement> tabCarousel;

    /*---------------Элементы вкладки "Информация"---------------*/

    @FindBy(xpath = "//div[@class='MuiGrid-root MuiGrid-container MuiGrid-spacing-xs-3 css-1adzbbp']//h6")
    private List<WebElement> info;

    @FindBy(xpath = "//div[h6 and text()]")
    private List<WebElement>  contentInfo;

    /*---------------Элементы вкладки "Условия"---------------*/

    @FindBy(xpath = "//div[@class=\"bM0sfbHh MuiBox-root css-1qm1lh\"]/div")
    private WebElement  title;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-1qm1lh']//h6")
    private WebElement  headingOne;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-1qm1lh']//ul/li")
    private List<WebElement> headingOneText;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-0']//h4")
    private WebElement  headingTwo;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-0']//h6")
    private List<WebElement> headingTitleTwo;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-0']//div[1]")
    private WebElement   oneTitleText;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-0']//div[2]")
    private WebElement   twoTitleText;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-0']//div[3]")
    private WebElement   threeTitleText;

    @FindBy(xpath = "//div[@class='bM0sfbHh MuiBox-root css-0']//div[4]")
    private WebElement   fourTitleText;

    /*---------------Элементы вкладки "Частые вопросы"---------------*/

    @FindBy(xpath = "//div[contains(@class, 'MuiAccordionSummary-content')]/p")
    private List<WebElement> questions;

    @FindBy(xpath = "//div[contains(@class, 'vertical MuiCollapse-entered')]")
    private List<WebElement> contentsQuestion;

    public InsuranceHomePage() {
        PageFactory.initElements(driver, this);
        open("http://172.17.1.36/corporate-insurance/construction-installation-work");
    }

    @Step("Клик по карусели")
    public void clickTabCarouselPositions(int indexPosition) {
        tabCarousel.get(indexPosition).click();
    }

    /*---------------Методы вкладки "Информация"---------------*/

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getInfo() {
        return info.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getContentInfoText() {
        return contentInfo.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    /*---------------Методы вкладки "Условия"---------------*/

    @Step("Чтение текста")
    public String getTitle() {
        return title.getText();
    }

    @Step("Чтение текста")
    public String getHeadingOne() {
        return headingOne.getText();
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getHeadingOneText() {
        return headingOneText.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Чтение текста")
    public String getHeadingTwo() {
        return headingTwo.getText();
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getHeadingTwoTitle() {
        return headingTitleTwo.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Чтение текста")
    public String getOneTitleText() {
        return oneTitleText.getText();
    }

    @Step("Чтение текста")
    public String getTwoTitleText() {
        return twoTitleText.getText();
    }

    @Step("Чтение текста")
    public String getThreeTitleText() {
        return threeTitleText.getText();
    }

    @Step("Чтение текста")
    public String getFourTitleText() {
        return fourTitleText.getText();
    }

    /*---------------Методы вкладки "Частые вопросы"---------------*/

    @Step("Клик по вопросу")
    public void clickQuestion(int indexQuestion) {
        questions.get(indexQuestion).click();
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getQuestionTexts() {
        return questions.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Чтение текста-ответа")
    public String getQuestionContent(int index) {
        return contentsQuestion.get(index).getText();
    }

    @Step("Отображение текста-ответа")
    public boolean isContentQuestion(int index) {
        return isElementPresent(contentsQuestion.get(index));
    }
}