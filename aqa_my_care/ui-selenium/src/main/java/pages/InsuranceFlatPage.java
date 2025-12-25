package pages;

import endpoints.Endpoints;
import io.qameta.allure.Step;
import lombok.Getter;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class InsuranceFlatPage extends BasePage {

    public InsuranceFlatPage () {
        PageFactory.initElements(driver, this);
        open(Endpoints.DEV_URL_START_PAGE.getValue());
    }

    @FindBy(xpath = "//button[contains(@class, 'css-94ge7y')]")
    private List<WebElement> carousel;

    @FindBy(xpath = "//div/h6")
    private List<WebElement> questions;

    @FindBy(xpath = "//div[contains(@class, 'vertical MuiCollapse-entered')]")
    private List<WebElement> contentSection;

    @FindBy(xpath = "//div[@class ='kYCTlzyL']")
    private WebElement contentCondition;

    @FindBy(xpath = "//div[@class= 'GHok3w5X']")
    private WebElement contentInfo;

    @Step("Клик по карусели")
    public void clickCarouselPositions(int indexCarousel) {
        carousel.get(indexCarousel).click();
    }

    @Step("Клик по вопросу")
    public void clickQuestion(int indexQuestion) {
        questions.get(indexQuestion).click();
    }

    @Step("Отображение текста-ответа")
    public boolean isContentNotPresent() {
        return contentSection.isEmpty();
    }

    public List<String> getQuestionText() {
        return questions.stream().map(s -> s.getText()).collect(Collectors.toList());
    }

    public List<String> getContentSection() {
        return contentSection.stream().map(s -> s.getText()).collect(Collectors.toList());
    }

    public String getContentInfo() {
        return contentInfo.getText();
    }

    public String getContentCondition() {
        return contentCondition.getText();
    }
}