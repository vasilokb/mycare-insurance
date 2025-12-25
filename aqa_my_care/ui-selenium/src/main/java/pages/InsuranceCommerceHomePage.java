package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import java.util.List;
import java.util.stream.Collectors;

public class InsuranceCommerceHomePage extends BasePage {

    ActionsUtil actions = new ActionsUtil(driver);

    // Выбор вкладки("Информация", "Условия", "Частые вопросы")

    @FindBy(xpath = "//button[contains (@class , 'MuiButtonBase-root MuiTab-root MuiTab-textColorPrimary')]")
    private List<WebElement> tabButton;

    // Элементы вкладки "Информация"

    @FindBy(xpath = "//div[@class='Uxg8i3Q7']")
    private List<WebElement> info;

    // Элементы вкладки "Условия"

    @FindBy(xpath = "//div[@class='d9ARZUss']")
    private List<WebElement> title;

    // Элементы вкладки "Частые вопросы"

    @FindBy(xpath = "//div[contains(@class,'MuiAccordionSummary-content')]/p")
    private List<WebElement> questions;

    @FindBy(xpath = "//div[contains(@class, 'vertical MuiCollapse-entered')]")
    private List<WebElement> contentsQuestion;

    public InsuranceCommerceHomePage() {
        PageFactory.initElements(driver, this); //инициализируем данный класс
        open("http://172.17.1.36/corporate-insurance/commercial");
    }

    @Step("Клик по кнопке")
    public void clickTabPositions(int indexPosition) {
        tabButton.get(indexPosition).click();
    }

    // Методы вкладки "Информация"

    @Step("Получаем текст из вкладки информация для каждого элемента и сохраняем в список")
    public List<String> getInfo() {
        return info.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    // Методы вкладки "Условия"

    @Step("Получаем текст из вкладки условия для каждого элемента и сохраняем в список")
    public List<String> getTitle() {
        return title.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    // Методы вкладки "Частые вопросы"

    @Step("Клик по вопросу")
    public void clickQuestion(int indexQuestion) {
        questions.get(indexQuestion).click();
    }

    @Step("Получаем текст из вкладки частые вопросы каждого элемента содержащого вопрос и сохраняем в список")
    public List<String> getQuestionTexts() {
        return questions.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Получаем текст из вкладки частые вопросы каждого элемента содержащого ответ и сохраняем в список")
    public String getQuestionContent(int index) {
        return contentsQuestion.get(index).getText();
    }

    @Step("Отображение текста-ответа")
    public boolean isContentQuestion(int index) {
        return isElementPresent(contentsQuestion.get(index));
    }
}