package epics.epic_8.us_8_5;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebElement;
import pages.InsuranceAviationFormPage;

import java.util.List;

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(NEGATIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.5 Оформление полиса по страхованию авиаций")
@Owner(value = "Сергеева Анастасия")
@DisplayName(value = "Негативные тесты первого шага формы - Оформление полиса по страхованию авиаций")
@Link(value = "MYCR-1934", url = "https://jira.astondevs.ru/browse/MYCR-1934")
public class CheckFormAviationFirstStepNegativeTests extends BaseTests {

    private InsuranceAviationFormPage insuranceAviationFormPage;

    @BeforeEach
    public void precondition() {
        insuranceAviationFormPage = new InsuranceAviationFormPage();
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC", "A.B.C", "AA.BB.DDDD", "FG.AA.GHGFH"})
    @DisplayName(value = "Проверка возможности ввода букв в поля 'Дата начала действия полиса' и 'Дата окончания действия полиса'")
    public void verifyTextInputInDateFieldsTest(String invalidValue) {
        insuranceAviationFormPage.enterInsuranceAviationStartDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceAviationFormPage.getInsuranceAviationStartDate(), "В поле 'Дата начала действия полиса' присутствует возможность вводить буквы");
        insuranceAviationFormPage.enterInsuranceAviationEndDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceAviationFormPage.getInsuranceAviationEndDate(), "В поле 'Дата окончания действия полиса' присутствует возможность вводить буквы");
    }

    @ParameterizedTest
    @ValueSource(strings = {"%?@", "@././", "//.//.****"})
    @DisplayName(value = "Проверка возможности ввода спецсимволов в поля 'Дата начала действия полиса' и 'Дата окончания действия полиса'")
    public void verifySpecialCharacterInputInDateFieldsTest(String invalidValue) {
        insuranceAviationFormPage.enterInsuranceAviationStartDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceAviationFormPage.getInsuranceAviationStartDate(), "В поле 'Дата начала действия полиса' присутствует возможность вводить спецсимволы");
        insuranceAviationFormPage.enterInsuranceAviationEndDate(invalidValue);
        Assertions.assertEquals("ДД.ММ.ГГГГ", insuranceAviationFormPage.getInsuranceAviationEndDate(), "В поле 'Дата окончания действия полиса' присутствует возможность вводить спецсимволы");
    }

    @Test
    @DisplayName(value = "Проверка появления сообщений об ошибках без заполнения обязательных полей")
    public void verifyMandatoryFieldsAndContinueButtonStateTest() {
        insuranceAviationFormPage.clickToStepTwoButton();
        List<WebElement> allErrorFields = insuranceAviationFormPage.getAllEmptyFieldErrorsFirstStep();
        for (WebElement errorField : allErrorFields) {
            Assertions.assertFalse(errorField.getText().isEmpty(),
                    "Сообщение об ошибке валидации не появилось");
            Assertions.assertTrue(errorField.isDisplayed(),
                    "Ошибка не отображается: " + errorField.getText());
        }
    }

    @Test
    @DisplayName(value = "Проверка появления сообщения об ошибке при установке отрицательного кол-ва экипажа и пассажиров")
    public void verifyErrorMessageForNegativePeopleCountTest() {
        insuranceAviationFormPage.clickSeatCountMinusButtons(0);
        insuranceAviationFormPage.clickSeatCountMinusButtons(1);
        Assertions.assertAll("Проверка появления сообщения об ошибке",
                () -> Assertions.assertEquals("0", insuranceAviationFormPage.getSeatCountForCrew(), "При выборе кол-ва мест экипажа на борту есть возможность установки отрицательного кол-ва мест"),
                () -> Assertions.assertEquals("0", insuranceAviationFormPage.getSeatCountForPassenger(), "При выборе кол-ва мест пассажиров на борту есть возможность установки отрицательного кол-ва мест")
        );
    }

    @Test
    @DisplayName(value = "Проверка перехода к следующему этапу при вводе невалидной даты")
    public void verifyTransitionToNextStepWithInvalidDatesTest() {
        insuranceAviationFormPage.fillFormWithInvalidDates();
        insuranceAviationFormPage.clickToStepTwoButton();
        Assertions.assertNotEquals("CheckCircleIcon", insuranceAviationFormPage.getIconStepOne(), "Переход ко 2 этапу оформления произведен с невалидной датой");
    }

    @Test
    @DisplayName(value = "Проверка перехода ко второму этапу при нулевой сумме страхования")
    public void verifyTransitionToNextStepWithZeroInsuranceSumTest() {
        insuranceAviationFormPage.fillFormWithSameDates();
        insuranceAviationFormPage.clickToStepTwoButton();
        Assertions.assertNotEquals("CheckCircleIcon", insuranceAviationFormPage.getIconStepOne(), "Переход ко 2 этапу оформления произведен с нулевой суммой страхования");
    }

    @Test
    @DisplayName(value = "Проверка перехода ко второму этапу при отрицательной сумме страхования")
    public void verifyTransitionToNextStepWithNegativeInsuranceSumTest() {
        insuranceAviationFormPage.fillFormWithSameDates();
        insuranceAviationFormPage.clickToStepTwoButton();
        Assertions.assertNotEquals("CheckCircleIcon", insuranceAviationFormPage.getIconStepOne(), "Переход ко 2 этапу оформления произведен с отрицательной суммой страхования");
    }
}