package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import java.util.stream.Collectors;

public class DMSMainPage extends BasePage {

    @FindBy(xpath = "//div[contains(@class, 'vertical MuiCollapse-entered')]")
    private List<WebElement> sectionContent;

    @FindBy(xpath = "//div[contains(@class, 'MuiAccordionSummary-content')]/h6")
    private List<WebElement> questions;

    @FindBy(xpath = "//button[contains (@class , 'MuiButtonBase-root MuiTab-root MuiTab-textColorPrimary')]")
    private List<WebElement> carousel;

    @FindBy(xpath = "//div[@class='l0Y15Acw']//h4")
    private List<WebElement> info;

    @FindBy(xpath = "//div[@class='l0Y15Acw']//p")
    private List<WebElement> infoContent;

    @FindBy(xpath = "//div[@class='iN5qQsut']/h4")
    private WebElement titleInfo;

    @FindBy(xpath = "//div[@class='iN5qQsut']//h6")
    private WebElement titleContentInfo;

    @FindBy(xpath = "//dt[@class = 'cT5t34D4']")
    private List<WebElement> condition;

    @FindBy(xpath = "//dd[@class = 'Tuc5HpHC']")
    private List<WebElement> conditionContent;

    @FindBy(xpath = "//h5[contains (@class, 'MuiTypography-root MuiTypography-h4')]")
    private WebElement insuredEventQuestionFirst;

    @FindBy(xpath = "//h5[contains (@class, 'MuiTypography-root MuiTypography-h4')]/following-sibling::p[1]")
    private WebElement insuredEventContentFirst;

    @FindBy(xpath = "//p[contains (@class, 'MuiTypography-root MuiTypography-h')]")
    private WebElement insuredEventQuestionSecond;

    @FindBy(xpath = "//li[@class= 'KcOdXnat']")
    private List<WebElement> insuredEventContentSecond;

    public DMSMainPage() {
        init();
    }

    @Step("Клик по карусели")
    public void clickCarouselPositions(int indexPosition) {
        carousel.get(indexPosition).click();
    }

    @Step("Чтение текста-ответа")
    public String getSectionContent(int index) {
        return sectionContent.get(index).getText();
    }

    @Step("Отображение текста-ответа")
    public boolean isContentPresent(int index) {
        return isElementPresent(sectionContent.get(index));
    }

    @Step("Клик по вопросу")
    public void clickQuestion(int indexQuestion) {
        questions.get(indexQuestion).click();
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getQuestionTexts() {
        return questions.stream().map(q -> q.getText()).collect(Collectors.toList());
    }

    @Step("Чтение текста-вопроса")
    public String getTitleInfo() {
        return titleInfo.getText();
    }

    @Step("Чтение текста-ответа")
    public String getTitleContentInfo() {
        return titleContentInfo.getText();
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getInfoTexts() {
        return info.stream().map(q -> q.getText()).collect(Collectors.toList());
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getInfoContent() {
        return infoContent.stream().map(q -> q.getText()).collect(Collectors.toList());
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getConditionTexts() {
        return condition.stream().map(q -> q.getText()).collect(Collectors.toList());
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getConditionContent() {
        return conditionContent.stream().map(q -> q.getText()).collect(Collectors.toList());
    }

    @Step("Читает текст каждого вебэлемента и сохраняет в список")
    public List<String> getInsuredEventContentSecond() {
        return insuredEventContentSecond.stream().map(q -> q.getText()).collect(Collectors.toList());
    }

    @Step("Чтение текста-вопроса")
    public String getInsuredEventQuestionSecond() {
        return insuredEventQuestionSecond.getText();
    }

    @Step("Чтение текста-вопроса")
    public String getInsuredEventQuestionFirst() {
        return insuredEventQuestionFirst.getText();
    }

    @Step("Чтение текста-ответа")
    public String getInsuredEventContentFirst() {
        return insuredEventContentFirst.getText();
    }
}