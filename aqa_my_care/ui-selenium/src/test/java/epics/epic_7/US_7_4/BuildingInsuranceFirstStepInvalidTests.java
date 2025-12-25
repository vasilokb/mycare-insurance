package epics.epic_7.US_7_4;
import core.BaseTests;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.BuildingsInsurancePage;
import static org.junit.jupiter.api.Assertions.*;

    @DisplayName("Тесты на заполнение форм валидными данными")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    public class BuildingInsuranceFirstStepInvalidTests extends BaseTests {

    static BuildingsInsurancePage buildingsPage;

    @BeforeAll
    public static void preConditions() {
        buildingsPage = new BuildingsInsurancePage();
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Переход на этап \"Оформление\" с незаполненными полями")
    @Description("Тест проверяет валидацию полей, не заполненных данными")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36403")
    @Owner("Бусыгин Виталий")
    @Order(1)
    @Test
    @Severity(value = SeverityLevel.CRITICAL)
    public void emptyFieldsCheck(){
        buildingsPage.getSendApplicationButton().click();
        Assertions.assertAll(
        () -> assertFalse(buildingsPage.getEmptyLocationFieldError().getText().isEmpty(),
                        "Отсутсвует ошибка под полем \"Местонахождение\""),
        () -> assertFalse(buildingsPage.getWrongYearError().getText().isEmpty(),
                "Отсутсвует ошибка под полем \"Год постройки\""),
        () -> assertFalse(buildingsPage.getWrongBuildingSquareError().getText().isEmpty(),
                "Отсутсвует ошибка под полем \"Площадь здания\"" ),
        () -> assertFalse(buildingsPage.getWrongBuildingSquareError().getText().isEmpty(),
                "Отсутсвует ошибка под чек-боксами" )
        );
    }


    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка валидации поля \"Год постройки\"")
    @Description("Тест проверяет валидацию данных в поле \"Год постройки\"")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36403")
    @Owner("Бусыгин Виталий")
    @Order(2)
    @ParameterizedTest
    @Severity(value = SeverityLevel.CRITICAL)
    @ValueSource(strings = {"1929", "2025", "!\"'~)(", "АбвAbc"})
    public void wrongYearCheck(String year){
        buildingsPage.setYearOfConstruction(year);
        buildingsPage.getSendApplicationButton().click();
        Assertions.assertFalse(buildingsPage.getWrongYearError().getText().isEmpty(),
                "Отсутствует валидация в поле");
    }

    @Epic(value = "Epic 7")
    @Feature(value = "Страхование зданий")
    @Story(value = "US-7.4 Оформление страхования имущества предприятий")
    @DisplayName("Проверка валидации поля \"Площадь здания\"")
    @Description("Тест проверяет валидацию данных в поле \"Площадь здания\"")
    @TmsLink("https://testrailaston.testrail.io/index.php?/cases/view/36422")
    @Owner("Бусыгин Виталий")
    @Order(3)
    @ParameterizedTest
    @Severity(value = SeverityLevel.CRITICAL)
    @ValueSource(strings = {"0", "Абв", "äöüÄÖÜß", "àâçéèêë", "NÑO", "éàòù", "한국의", "中国的", "日本の",
            "123456", "~@#$%^&*(€)_+|-", "-25"})
    public void wrongSquareCheck(String year){
        buildingsPage.setBuildingsSquare(year);
        buildingsPage.getSendApplicationButton().click();
        Assertions.assertFalse(buildingsPage.getWrongBuildingSquareError().getText().isEmpty(),
                "Отсутствует валидация в поле");
    }
}
