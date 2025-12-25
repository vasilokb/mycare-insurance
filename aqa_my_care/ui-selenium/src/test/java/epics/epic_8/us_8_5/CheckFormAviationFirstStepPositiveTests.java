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
import pages.InsuranceAviationFormPage;

import static dictionary.MyCareAnnotation.POSITIVE;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.5 Оформление полиса по страхованию авиаций")
@Owner(value = "Сергеева Анастасия")
@DisplayName(value = "Позитивные тесты первого шага формы - Оформление полиса по страхованию авиаций")
@Link(value = "MYCR-1931", url = "https://jira.astondevs.ru/browse/MYCR-1931")
public class CheckFormAviationFirstStepPositiveTests extends BaseTests {

    private InsuranceAviationFormPage insuranceAviationFormPage;

    @BeforeEach
    public void precondition() {
        insuranceAviationFormPage = new InsuranceAviationFormPage();
    }

    @Test
    @DisplayName(value = "Проверка полей на отсутствие значений перед заполнением формы")
    public void checkAmountSelectionFieldsAreEmptyTest() {
        Assertions.assertAll("Проверка полей на отсутствие значений",
                () -> Assertions.assertTrue(insuranceAviationFormPage.checkAmountSelectionFieldsForFirstStep("Дата начала действия полиса"), "Поле 'Дата начала действия полиса' не пустое"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.checkAmountSelectionFieldsForFirstStep("Дата окончания действия полиса"), "Поле 'Дата окончания действия полиса' не пустое")
        );
    }

    @Test
    @DisplayName(value = "Проверка наличия плейсхолдеров в полях")
    public void verifyPlaceholderPresenceInFieldsTest() {
        Assertions.assertAll("Проверка полей на наличие плейсхолдеров",
                () -> Assertions.assertNotNull(insuranceAviationFormPage.getAttributePlaceholderForFirstStep("Дата начала действия полиса"), "Поле 'Дата начала действия полиса' не содержит плейсхолдер"),
                () -> Assertions.assertNotNull(insuranceAviationFormPage.getAttributePlaceholderForFirstStep("Дата окончания действия полиса"), "Поле 'Дата окончания действия полиса' не содержит плейсхолдер")
        );
    }

    @Test
    @DisplayName(value = "Проверка отображения заголовков")
    public void checkBlockInfoLabelsTest() {
        Assertions.assertAll("Проверка заголовков блока информации",
                () -> Assertions.assertEquals("Выберите тип воздушного судна", insuranceAviationFormPage.inputAviationInfoLabels("Выберите тип воздушного судна"), "Заголовок 'Выберите тип воздушного судна' не соответствует ожидаемому"),
                () -> Assertions.assertEquals("Страхование гражданской ответственности перед третьими лицами", insuranceAviationFormPage.inputAviationInfoLabels("Страхование гражданской ответственности перед третьими лицами"), "Заголовок 'Страхование гражданской ответственности перед третьими лицами' не соответствует ожидаемому"),
                () -> Assertions.assertEquals("Цели полета*:", insuranceAviationFormPage.inputAviationInfoLabels("Цели полета*:"), "Заголовок 'Цели полета*:' не соответствует ожидаемому"),
                () -> Assertions.assertEquals("Страхование экипажа", insuranceAviationFormPage.inputAviationInfoLabels("Страхование экипажа"), "Заголовок 'Страхование экипажа' не соответствует ожидаемому"),
                () -> Assertions.assertEquals("Страхование пассажиров", insuranceAviationFormPage.inputAviationInfoLabels("Страхование пассажиров"), "Заголовок 'Страхование пассажиров' не соответствует ожидаемому"),
                () -> Assertions.assertEquals("Дополнительная защита лиц на борту", insuranceAviationFormPage.inputAviationInfoLabels("Дополнительная защита лиц на борту"), "Заголовок 'Дополнительная защита лиц на борту' не соответствует ожидаемому"),
                () -> Assertions.assertEquals("Периодичность оплаты", insuranceAviationFormPage.inputAviationInfoLabels("Периодичность оплаты"), "Заголовок 'Периодичность оплаты' не соответствует ожидаемому")
        );
    }

    @Test
    @DisplayName(value = "Проверка введенных значений без дополнительных функций")
    public void verifyValuesWithoutExtrasTest() {
        insuranceAviationFormPage.fillValidInsuranceDatesWithoutExtras();
        Assertions.assertAll("Проверка значений блока Быстрого расчета",
                () -> Assertions.assertEquals("СВЕРХЛЁГКОЕ ВС", insuranceAviationFormPage.getAircraftType(), "Тип судна не соответсвует ожидаемому"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.isPilotQualificationChecked(), "Чекбокс 'Квалификация пилота соответствует требованиям оферты' не выбран"),
                () -> Assertions.assertEquals("Авиация общего назначения", insuranceAviationFormPage.getFlightPurpose("Авиация общего назначения"), "Цель полета 'Авиация общего назначения' не выбрана"),
                () -> Assertions.assertEquals("1000000", insuranceAviationFormPage.getInsuranceAmount(), "Страховая сумма не соответсвует ожидаемой"),
                () -> Assertions.assertEquals("2", insuranceAviationFormPage.getSeatCountForCrew(), "Количество экипажа не соответсвует ожидаемому"),
                () -> Assertions.assertEquals("1000000", insuranceAviationFormPage.getInsuranceAmountPerCrewMember(), "Страховая сумма на одного члена экипажа не соответсвует ожидаемой"),
                () -> Assertions.assertEquals("1", insuranceAviationFormPage.getSeatCountForPassenger(), "Количество пассажиров не соответсвует ожидаемому"),
                () -> Assertions.assertEquals("1000000", insuranceAviationFormPage.getInsuranceAmountPerPassenger(), "Страховая сумма на одного пассажира на борту не соответствует ожидаемой"),
                () -> Assertions.assertEquals("Оплата сразу", insuranceAviationFormPage.getPaymentFrequency(), "Количество платежей не соответствует ожидаемому")
        );
    }

    @Test
    @DisplayName(value = "Проверка введенных значений с дополнительными функциями")
    public void verifyValuesWithExtrasTest() {
        insuranceAviationFormPage.fillValidInsuranceDatesWithExtras();
        Assertions.assertAll("Проверка значений блока Быстрого расчета",
                () -> Assertions.assertEquals("ЛЁГКОЕ ВС", insuranceAviationFormPage.getAircraftType(), "Тип судна не соответсвует ожидаемому"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.isPilotQualificationChecked(), "Чекбокс 'Квалификация пилота соответствует требованиям оферты' не выбран"),
                () -> Assertions.assertEquals("Авиаработы", insuranceAviationFormPage.getFlightPurpose("Авиаработы"), "Цель полета 'Авиаработы' не выбрана"),
                () -> Assertions.assertEquals("Учебно-тренировочные полеты", insuranceAviationFormPage.getFlightPurpose("Учебно-тренировочные полеты"), "Цель полета 'Учебно-тренировочные полеты' не выбрана"),
                () -> Assertions.assertEquals("2000000", insuranceAviationFormPage.getInsuranceAmount(), "Страховая сумма не соответсвует ожидаемой"),
                () -> Assertions.assertEquals("1", insuranceAviationFormPage.getSeatCountForCrew(), "Количество экипажа не соответсвует ожидаемому"),
                () -> Assertions.assertEquals("2000000", insuranceAviationFormPage.getInsuranceAmountPerCrewMember(), "Страховая сумма на одного члена экипажа не соответсвует ожидаемой"),
                () -> Assertions.assertEquals("2", insuranceAviationFormPage.getSeatCountForPassenger(), "Количество пассажиров не соответсвует ожидаемому"),
                () -> Assertions.assertEquals("2000000", insuranceAviationFormPage.getInsuranceAmountPerPassenger(), "Страховая сумма на одного пассажира на борту не соответствует ожидаемой"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.isMedicineProtectionChecked(), "Чекбокс 'Экстренные медицинские расходы' не выбран"),
                () -> Assertions.assertTrue(insuranceAviationFormPage.isPersonalItemsProtectionChecked(), "Чекбокс 'Личные вещи' не выбран"),
                () -> Assertions.assertEquals("Рассрочка на 3 месяца", insuranceAviationFormPage.getPaymentFrequency(), "Количество платежей не соответствует ожидаемому")
        );
    }

    @Test
    @DisplayName(value = "Проверка перехода на 2 шаг при заполнении формы валидными значениями")
    public void checkAircraftTypeDisplayTest() {
        insuranceAviationFormPage.fillValidInsuranceDatesWithoutExtras();
        insuranceAviationFormPage.clickToStepTwoButton();
        Assertions.assertEquals("CheckCircleIcon", insuranceAviationFormPage.getIconStepOne(), "Переход ко 2 этапу оформления не произведен");
    }
}