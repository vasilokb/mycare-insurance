package epics.epic_7.US_7_2_0_0;
import core.BaseTests;
import pages.PropertyServiceHouseMainPage;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.MyCareAnnotation;
import io.qameta.allure.Epic;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Feature;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Link;
import io.qameta.allure.TmsLink;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;
import java.util.List;

@DisplayName("Проверка основной информации на стартовой странице страхования (Дом)")
public class StartPageInfoCheckTests extends BaseTests {

    private static PropertyServiceHouseMainPage propertyServiceHouseMainPage;

    @BeforeAll
    public static void preconditions() {
        propertyServiceHouseMainPage = new PropertyServiceHouseMainPage();
    }

    @Tag(MyCareAnnotation.POSITIVE)
    @Tag(AnnotationForTag.UI)
    @Epic(AnnotationForEpic.EPIC_7)
    @Feature(value = "PROPERTY SERVICE")
    @Severity(SeverityLevel.NORMAL)
    @Owner(value = "Хашаев Мовлади")
    @Story(value = "US-7.2.0.0 Стартовая страница для оформления страхования имущества (Дом)")
    @DisplayName("Проверка выбора кнопки 'Информация' по умолчанию")
    @Link(value = "MYCR-1786", url = "https://jira.astondevs.ru/browse/MYCR-1786")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/43226")
    @Test
    public void selectedInfoButtonTest() {
        propertyServiceHouseMainPage.open(propertyServiceHouseMainPage.insuranceHousePageLink);
        WebElement selectedButton = propertyServiceHouseMainPage.getSelectedInfoButton();
        Assertions.assertEquals(selectedButton.getText(), propertyServiceHouseMainPage.expectedInfoButtonTexts.getFirst(),
                "Кнопка 'Информация' должна быть выбрана по умолчанию");
    }

    @DisplayName("Проверка отображения информации, описывающую преимущества страхования дома")
    @Test
    public void advertisingBlockTest() {
        List<WebElement> texts = propertyServiceHouseMainPage.getAdvertisingBlock();
        for (int i = 0; i < texts.size(); i++) {
            String actualText = texts.get(i).getText();
            String expectedText = propertyServiceHouseMainPage.advertisingBlockTexts.get(i);
            Assertions.assertEquals(expectedText, actualText,
                    "Актуальный текст элемента на индексе " + i + " не совпадает с ожидаемым.");
        }
    }

    @DisplayName("Проверка отображения кнопки 'Оформить'")
    @Test
    public void submitButtonTest() {
        WebElement button = propertyServiceHouseMainPage.getSubmitButton();
        Assertions.assertTrue(button.isDisplayed(), "Кнопка 'Оформить' отсутствует на странице.");
    }

    @DisplayName("Проверка отображения ссылки на регистрацию в личном кабинете")
    @Test
    public void registrationLinkTest() {
        WebElement registrationLink = propertyServiceHouseMainPage.getRegistrationLink();
        Assertions.assertTrue(registrationLink.isDisplayed(), "Ссылка на регистрацию отсутствует на странице.");
    }

    @DisplayName("Проверка наличия кнопок 'Информация', 'Условия' и 'Частые вопросы'")
    @Test
    public void infoButtonsTest() {
        List<WebElement> infoButtons = propertyServiceHouseMainPage.getInfoButtons();
        for (int i = 0; i < infoButtons.size(); i++) {
            String buttonText = infoButtons.get(i).getText();
            Assertions.assertEquals(propertyServiceHouseMainPage.expectedInfoButtonTexts.get(i), buttonText,
                    "Кнопка отсутствует.");
        }
    }

    @DisplayName("Проверка отображения текста на вкладке 'Информация'")
    @Test
    public void insuranceCasesTest() {
        List<WebElement> insuranceCases = propertyServiceHouseMainPage.getInsuranceCases();
        for (int i = 0; i < propertyServiceHouseMainPage.insuranceCasesTexts.size(); i++) {
            String actualText = insuranceCases.get(i).getText();
            Assertions.assertEquals(propertyServiceHouseMainPage.insuranceCasesTexts.get(i), actualText,
                    "Актуальный текст элемента не соответствует ожидаемому.");
        }

        WebElement infoInsurance = propertyServiceHouseMainPage.getInfoInsuranceButton();
        Assertions.assertEquals(infoInsurance.getText(), propertyServiceHouseMainPage.infoInsuranceTexts,
                "Краткая инструкция по страхованию отсутствует");

        List<WebElement> insuranceExceptionsCases = propertyServiceHouseMainPage.getExceptionsInsuranceCases();
        for (int i = 0; i < propertyServiceHouseMainPage.insuranceExceptionsCasesTexts.size(); i++) {
            String actualText = insuranceExceptionsCases.get(i).getText();
            Assertions.assertEquals(propertyServiceHouseMainPage.insuranceExceptionsCasesTexts.get(i), actualText,
                    "Актуальный текст элемента не соответствует ожидаемому.");
        }
    }

    @DisplayName("Проверка отображения текста на вкладке 'Условия'")
    @Test
    public void conditionsCasesTest() {
        WebElement conditionsButton = propertyServiceHouseMainPage.getConditionsButton();
        conditionsButton.click();

        List<WebElement> conditionsCases = propertyServiceHouseMainPage.getConditionsCases();
        for (int i = 0; i < propertyServiceHouseMainPage.conditionsCasesTexts.size(); i++) {
            String actualText = conditionsCases.get(i).getText();
            Assertions.assertEquals(propertyServiceHouseMainPage.conditionsCasesTexts.get(i), actualText,
                    "Актуальный текст элемента не соответствует ожидаемому.");
        }

        WebElement infoInsurance = propertyServiceHouseMainPage.getInfoInsuranceButton();
        Assertions.assertEquals(propertyServiceHouseMainPage.infoInsuranceTexts, infoInsurance.getText(),
                "Краткая инструкция по страхованию отсутствует");

        List<WebElement> infoConditions = propertyServiceHouseMainPage.getInfoConditions();
        for (int i = 0; i < propertyServiceHouseMainPage.infoConditionsTexts.size(); i++) {
            String actualText = infoConditions.get(i).getText();
            Assertions.assertEquals(propertyServiceHouseMainPage.infoConditionsTexts.get(i), actualText,
                    "Актуальный текст элемента не соответствует ожидаемому.");
        }
    }

    @DisplayName("Проверка отображения текста на вкладке 'Частые вопросы'")
    @Test
    public void frequentQuestionsTest() {
        WebElement frequentQuestionsButton = propertyServiceHouseMainPage.getFrequentQuestionsButton();
        frequentQuestionsButton.click();

        List<WebElement> frequentQuestions = propertyServiceHouseMainPage.getFrequentQuestions();
        for (int i = 0; i < propertyServiceHouseMainPage.frequentQuestionsTexts.size(); i++) {
            String actualText = frequentQuestions.get(i).getText();
            Assertions.assertEquals(propertyServiceHouseMainPage.frequentQuestionsTexts.get(i), actualText,
                    "Актуальный текст элемента не соответствует ожидаемому.");
        }
    }

    @DisplayName("Проверка отображения ответа на вопрос на вкладке 'Частые вопросы'")
    @Test
    public void answerToQuestionTest() {
        WebElement frequentQuestionsButton = propertyServiceHouseMainPage.getFrequentQuestionsButton();
        frequentQuestionsButton.click();

        WebElement question = propertyServiceHouseMainPage.getQuestion();
        question.click();

        WebElement answerToQuestion = propertyServiceHouseMainPage.getAnswerToQuestion();
        Assertions.assertEquals(propertyServiceHouseMainPage.answerToQuestionText, answerToQuestion.getText(),
                "Актуальный текст ответа на вопрос не соответствует ожидаемому.");
    }
}