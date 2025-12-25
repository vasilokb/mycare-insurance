package epics.epic_7.US_7_2_0_1;
import core.BaseTests;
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
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebElement;
import java.util.List;
import pages.PropertyServiceSendApplicationHousePage;

@Tag(MyCareAnnotation.POSITIVE)
@Tag(AnnotationForTag.UI)
@Epic(AnnotationForEpic.EPIC_7)
@Feature(value = "PROPERTY SERVICE")
@Severity(SeverityLevel.CRITICAL)
@Owner(value = "Хашаев Мовлади")
@Story(value = "US-7.2.0.1 Отправка заявки на оформление страхования (Дом) - Рассчет")
@Link(value = "MYCR-1784", url = "https://jira.astondevs.ru/browse/MYCR-1784")
@TmsLink("https://testrailaston.testrail.io/index.php?/suites/view/3&group_by=cases:section_id&group_id=6947")
@DisplayName("Негативные проверки отправки заявки на оформление страхования дома (страница расчета)")
public class SendApplicationHouseCalculateInvalidTests extends BaseTests {

    private static PropertyServiceSendApplicationHousePage houseCalculatePage;

    @BeforeAll
    public static void preconditions() {
        houseCalculatePage = new PropertyServiceSendApplicationHousePage();
    }

    @BeforeEach
    public void refresh() {
        houseCalculatePage.open(PropertyServiceSendApplicationHousePage.sendApplicationHouseCalculatePageLink);
    }

    @DisplayName("Проверка валидации поля 'Дата рождения' при вводе значения большего или меньшего допустимого")
    @ParameterizedTest
    @ValueSource(strings = {"08.07.2024", "08.07.1934", "22.07.2222", "01.01.0001"})
    public void inputDateOfBirthWithinAllowedAgeRangeTest(String invalidData) {
        WebElement dateOfBirthField = houseCalculatePage.getDateOfBirthField();
        dateOfBirthField.click();
        dateOfBirthField.sendKeys(invalidData);
        Assertions.assertFalse(houseCalculatePage.getErrorAgeDateOfBirth().getText().isEmpty(),
                "Сообщение об ошибке валидации не появилось.");
    }

    @DisplayName("Проверка возможности ввода букв в поле 'Дата рождения'")
    @ParameterizedTest
    @ValueSource(strings = {"ABC", "A.B.C", "AA.BB.CCCC", "ШШ.РР.ЩЩЩЩ"})
    public void inputLettersInDateOfBirthFieldTest(String invalidData) {
        WebElement dateOfBirthField = houseCalculatePage.getDateOfBirthField();
        dateOfBirthField.click();
        dateOfBirthField.sendKeys(invalidData);
        Assertions.assertEquals("ДД.ММ.ГГГГ", dateOfBirthField.getAttribute("value"),
                "В поле присутсвтует возможность вводить буквы.");
    }

    @DisplayName("Проверка возможности ввода спец. символов в поле 'Дата рождения'")
    @ParameterizedTest
    @ValueSource(strings = {"!@#?", "!O.o).@`~&", "A!.^B.::::", "//////"})
    public void inputSpecialSymbolsInDateOfBirthFieldTest(String invalidData) {
        WebElement dateOfBirthField = houseCalculatePage.getDateOfBirthField();
        dateOfBirthField.click();
        dateOfBirthField.sendKeys(invalidData);
        Assertions.assertEquals("ДД.ММ.ГГГГ", dateOfBirthField.getAttribute("value"),
                "В поле присутсвтует возможность вводить спец. символы.");
    }

    @DisplayName("Проверка валидации поля 'Год постройки' при вводе значения меньшего допустимого\"")
    @ParameterizedTest
    @ValueSource(strings = {"1949", "0001"})
    public void inputYearBuiltBelowMinimumTest(String invalidData) {
        WebElement yearBuiltField = houseCalculatePage.getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys(invalidData);
        Assertions.assertFalse(houseCalculatePage.getErrorMinimumYearBuilt().getText().isEmpty(),
                "Сообщение об ошибке валидации не появилось.");
    }

    @DisplayName("Проверка валидации поля 'Год постройки' при вводе значения большего допустимого\"")
    @ParameterizedTest
    @ValueSource(strings = {"2026", "9999"})
    public void inputYearBuiltBelowMaximumTest(String invalidData) {
        WebElement yearBuiltField = houseCalculatePage.getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys(invalidData);
        Assertions.assertFalse(houseCalculatePage.getErrorMaximumYearBuilt().getText().isEmpty(),
                "Сообщение об ошибке валидации не появилось.");
    }

    @DisplayName("Проверка возможности ввода букв в поле 'Год постройки'")
    @ParameterizedTest
    @ValueSource(strings = {"ABCD", "DataData"})
    public void inputLettersInYearBuiltFieldTest(String invalidData) {
        WebElement yearBuiltField = houseCalculatePage.getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys(invalidData);
        Assertions.assertEquals("ГГГГ", yearBuiltField.getAttribute("value"),
                "В поле присутсвтует возможность вводить буквы.");
    }

    @DisplayName("Проверка возможности ввода спец. символов в поле 'Год постройки'")
    @ParameterizedTest
    @ValueSource(strings = {"!@#?", "!O.o).@`~&", "A!.^B.::::", "//////"})
    public void inputSpecialSymbolsInYearBuiltFieldTest(String invalidData) {
        WebElement yearBuiltField = houseCalculatePage.getYearBuiltField();
        yearBuiltField.click();
        yearBuiltField.sendKeys(invalidData);
        Assertions.assertEquals("ГГГГ", yearBuiltField.getAttribute("value"),
                "В поле присутсвтует возможность вводить спец. символы.");
    }

    @DisplayName("Проверка валидации незаполненных обязательных полей при нажатии на кнопку 'Оформить'")
    @Test
    public void emptyAllFieldsValidationOnSubmitTest() {
        WebElement applicationButton = houseCalculatePage.getApplicationButton();
        applicationButton.click();
        List<WebElement> allErrorFields = houseCalculatePage.getAllErrorEmptyFields();
        for (WebElement errorField : allErrorFields) {
            Assertions.assertFalse(errorField.getText().isEmpty(),
                    "Сообщение об ошибке валидации не появилось.");
        }
    }
}