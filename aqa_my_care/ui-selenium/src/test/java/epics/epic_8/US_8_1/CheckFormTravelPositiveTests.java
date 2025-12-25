package epics.epic_8.US_8_1;

import static dictionary.MyCareAnnotation.POSITIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import core.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import io.qameta.allure.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pages.InsuranceTravelFormPage;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_8)
@Feature(value = "Оформление полиса")
@Story(value = "US-8.1 Оформление полиса по страхованию путешествий")
@Owner(value = "Морозова Александра")
@DisplayName(value = "Позитивные тесты - Оформление полиса по страхованию путешествий")
@Link(value = "MYCR-2173", url = "https://jira.astondevs.ru/browse/MYCR-2173")
    public class CheckFormTravelPositiveTests extends BaseTests {

    private InsuranceTravelFormPage insuranceTravelFormPage;

    @BeforeEach
    public void precondition() {
        insuranceTravelFormPage = new InsuranceTravelFormPage();
    }

        @Test
        @DisplayName(value = "Проверка полей на отсутствие значений перед заполнением формы")
        public void checkFieldsForEmptySpacesTest() {
            Assertions.assertAll("Проверка полей на отсутствие значений",
                    () -> assertTrue(insuranceTravelFormPage.checkFieldsForEmptySpaces("Id user"), "Поле 'Id user' не пустое"),
                    () -> assertTrue(insuranceTravelFormPage.checkFieldsForEmptySpaces("Страна посещения"),"Поле 'Страна посещения' не пустое"),
                    () -> assertTrue(insuranceTravelFormPage.checkFieldsForEmptySpaces("Дата рождения застрахованного"),"Поле 'Дата рождения застрахованного' не пусто"),
                    () -> assertTrue(insuranceTravelFormPage.checkFieldsForEmptySpaces("Начало поездки"),"Поле 'Начало поездки'"),
                    () -> assertTrue(insuranceTravelFormPage.checkFieldsForEmptySpaces("Конец поездки"),"Поле 'Конец поездки' не пусто"),
                    () -> assertTrue(insuranceTravelFormPage.checkFieldsForEmptySpaces("Виды спорта"),"Поле 'Виды спорта' не пустое")
            );
        }

        @Test
        @DisplayName(value = "Проверка поля на наличие плейсхолдера")
        public void checkAttributePlaceholderTest() {
            Assertions.assertAll("Проверка поля на наличие плейсхолдера",
                    () -> Assertions.assertNotNull(insuranceTravelFormPage.checkAttributePlaceholder("Дата рождения застрахованного"), "Поле 'Дата рождения застрахованного' не содержит плейсхолдер"),
                    () -> Assertions.assertNotNull(insuranceTravelFormPage.checkAttributePlaceholder("Начало поездки"), "Поле 'Начало поездки' не содержит плейсхолдер"),
                    () -> Assertions.assertNotNull(insuranceTravelFormPage.checkAttributePlaceholder("Конец поездки"), "Поле 'Конец поездки' не содержит плейсхолдер")
            );
        }

        @DisplayName(value = "Получение заголовков блоков формы")
        @ParameterizedTest(name = "{0}")
        @MethodSource("provideTitleNames")
        public void checkTitleNamesTest(String titleName, String expectedTitle) {
            assertEquals(expectedTitle, insuranceTravelFormPage.getTitleNames(titleName),
                "Заголовок '" + titleName + "' не соответствует ожидаемому");
    }
        private static Stream<Arguments> provideTitleNames() {
            return Stream.of(
                    Arguments.of("Выберите параметры страховки", "Выберите параметры страховки"),
                    Arguments.of("Выберите пакет страхования", "Выберите пакет страхования"),
                    Arguments.of("Выберите нужные услуги страхования", "Выберите нужные услуги страхования"),
                    Arguments.of("Дополнительные услуги", "Дополнительные услуги")
        );
    }

        @DisplayName(value = "Получение названий услуг страхования")
        @ParameterizedTest(name = "{0}")
        @MethodSource("provideInsuranceServices")
        public void checkNamesInsuranceServicesTest(String serviceName, String expectedTitle) {
            assertEquals(expectedTitle, insuranceTravelFormPage.getNamesInsuranceServices(serviceName),
                "Заголовок '" + serviceName + "' не соответствует ожидаемому");
    }
        private static Stream<Arguments> provideInsuranceServices() {
            return Stream.of(
                    Arguments.of("Медицинские расходы", "Медицинские расходы"),
                    Arguments.of("Медицинская транспортировка", "Медицинская транспортировка"),
                    Arguments.of("Репатриация", "Репатриация"),
                    Arguments.of("Транспортные расходы", "Транспортные расходы"),
                    Arguments.of("Отправка срочных сообщений", "Отправка срочных сообщений"),
                    Arguments.of("Потеря и похищение документов", "Потеря и похищение документов"),
                    Arguments.of("Экстренная стоматология", "Экстренная стоматология"),
                    Arguments.of("Юридическая помощь", "Юридическая помощь"),
                    Arguments.of("Ответственность перед третьими лицами", "Ответственность перед третьими лицами"),
                    Arguments.of("Страхование багажа", "Страхование багажа"),
                    Arguments.of("Обсервация", "Обсервация"),
                    Arguments.of("Отмена поездки", "Отмена поездки"),
                    Arguments.of("Несчастный случай", "Несчастный случай"),
                    Arguments.of("Страхование личных вещей", "Страхование личных вещей"),
                    Arguments.of("Страхование квартиры на время путешествия", "Страхование квартиры на время путешествия"),
                    Arguments.of("На случай осложнения беременности", "На случай осложнения беременности")
        );
    }

    @Test
    @DisplayName(value = "Проверка заполнения формы валидными значениями c дополнительными функциями и тарифом BASIC")
    public void testFillWithValidValuesAndExtrasBasicTest() {
        insuranceTravelFormPage.fillWithValidValuesWithExtrasBasic();
        Assertions.assertAll("Проверка заполненных значений",
                () -> assertEquals("Абхазия", insuranceTravelFormPage.getCountry(), "Страна посещения не соответствует ожидаемой"),
                () -> assertEquals("Вейкборд", insuranceTravelFormPage.getSportTypes(), "Выбранные виды спорта не соответствуют ожидаемы"),
                () -> assertEquals("CLASSIC", insuranceTravelFormPage.getSelectedInsurancePackage(), "Выбранный пакет страхования не соответствует ожидаемому"),
                () -> assertTrue(insuranceTravelFormPage.isCancelVisitChecked(), "Чекбокс 'Отмена поездки' не выбран"),
                () -> assertTrue(insuranceTravelFormPage.isAccidentChecked(), "Чекбокс 'Несчастный случай' не выбран"),
                () -> assertTrue(insuranceTravelFormPage.isPersonalBelongingsChecked(), "Чекбокс 'Страхование личных вещей' не выбран"),
                () -> assertTrue(insuranceTravelFormPage.isApartmentChecked(), "Чекбокс 'Страхование квартиры на время путешествия' не выбран"),
                () -> assertTrue(insuranceTravelFormPage.isPregnancyComplicationChecked(), "Чекбокс 'На случай осложнения беременности' не выбран"),
                () -> assertEquals("3 платёжа", insuranceTravelFormPage.getPaymentFrequency(), "Частота оплаты не соответствует ожидаемой"),
                () -> assertTrue(insuranceTravelFormPage.clickButtonSubmitAnApplication(), "Заявка не оформлена")
        );
    }

    @Test
    @DisplayName(value = "Проверка заполнения формы валидными значениями без дополнительных функций и тарифом CLASSIC")
    public void testFillWithValidValuesAndWithoutExtrasClassicTest() {
        insuranceTravelFormPage.fillWithValidValuesWithoutExtrasClassic();
        Assertions.assertAll("Проверка заполненных значений",
                () -> assertEquals("Абхазия", insuranceTravelFormPage.getCountry(), "Страна посещения не соответствует ожидаемой"),
                () -> assertEquals("Альпинизм", insuranceTravelFormPage.getSportTypes(), "Выбранные виды спорта не соответствуют ожидаемы"),
                () -> assertEquals("BASIC", insuranceTravelFormPage.getSelectedInsurancePackage(), "Выбранный пакет страхования не соответствует ожидаемому"),
                () -> assertEquals("2 платёжа", insuranceTravelFormPage.getPaymentFrequency(), "Частота оплаты не соответствует ожидаемой"),
                () -> assertTrue(insuranceTravelFormPage.clickButtonSubmitAnApplication(), "Заявка не оформлена")
        );
    }

    @Test
    @DisplayName(value = "Проверка заполнения формы валидными значениями c дополнительными функциями и тарифом MAXIMUM")
    public void testFillWithValidValuesAndWithExtrasMaximumTest() {
        insuranceTravelFormPage.fillWithValidValuesWithExtrasMaximum();
        Assertions.assertAll("Проверка заполненных значений",
                () -> assertEquals("Абхазия", insuranceTravelFormPage.getCountry(), "Страна посещения не соответствует ожидаемой"),
                () -> assertEquals("Альпинизм", insuranceTravelFormPage.getSportTypes(), "Выбранные виды спорта не соответствуют ожидаемы"),
                () -> assertEquals("BASIC", insuranceTravelFormPage.getSelectedInsurancePackage(), "Выбранный пакет страхования не соответствует ожидаемому"),
                () -> assertTrue(insuranceTravelFormPage.isApartmentChecked(), "Чекбокс 'Страхование квартиры на время путешествия' не выбран"),
                () -> assertTrue(insuranceTravelFormPage.isPregnancyComplicationChecked(), "Чекбокс 'На случай осложнения беременности' не выбран"),
                () -> assertEquals("1 платёж", insuranceTravelFormPage.getPaymentFrequency(), "Частота оплаты не соответствует ожидаемой"),
                () -> assertTrue(insuranceTravelFormPage.clickButtonSubmitAnApplication(), "Заявка не оформлена")
        );
    }
}


