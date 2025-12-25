package epics.epic_2.US_2_4;

import dictionary.TypeOfTest;
import core.BaseTests;
import io.qameta.allure.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.BasePage;
import pages.PolicyPage;
import java.util.Arrays;
import java.util.List;

import static dictionary.MyCareAnnotation.POSITIVE;

public class ViewListApplicationsTests extends BaseTests {

    PolicyPage policyPage = new PolicyPage();
    private List<String> productNames = Arrays.asList("ДМС", "Путешествие", "Квартира");
    private static List<String> statusOptions = List.of("Одобренные", "На рассмотрении", "Отклоненные", "Все");
    private static List<String> statusNames = List.of("Одобрено", "На расмотрении", "Отклонено");
    private static List<String> productOptions = List.of("Здоровье", "Путешествия", "Имущество", "Все");
    List<String> actualProducts = policyPage.getListText(policyPage.getProductNames());


    @BeforeAll
    public static void precondition() {
        BasePage basePage = new BasePage();
        basePage.open("http://172.17.1.36/policies");

    }

    @TypeOfTest(POSITIVE)
    @Epic(value = "UI")
    @Feature(value = "USER SERVICE")
    @Story(value = "US-2.4")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка отображения заявок по фильтру ПРОДУКТ - ВСЕ")
    @Link(value = "MYCR-1036", url = "https://jira.astondevs.ru/browse/MYCR-1036")
//    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDefaultFilterProduct() {
        policyPage.clickTab(1);
        //проверка идентичности выпадающего списка по полю ПРОДУКТ
        Assertions.assertEquals(productOptions.get(3), policyPage.getWebElementText(policyPage.getProductSelectedOption()), "Фильтр не верен");
        policyPage.clickProductSelectedOption();
        Assertions.assertEquals(productOptions, policyPage.getListText(policyPage.getFilterOptions()), "Выпадающий список не соответствует ожидаемому");
        Assertions.assertTrue(actualProducts.stream().anyMatch(p -> p.matches("Квартира")), "Имя продукта КВАРТИРА не найдено");
        Assertions.assertTrue(actualProducts.stream().anyMatch(p -> p.matches("ДМС")), "Имя продукта ДМС не найдено");
        Assertions.assertTrue(actualProducts.stream().anyMatch(p -> p.matches("Путешествие")), "Имя продукта ПУТЕШЕСТВИЕ не найдено");
    }

    @TypeOfTest(POSITIVE)
    @Epic(value = "UI")
    @Feature(value = "USER SERVICE")
    @Story(value = "US-2.4")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка отображения заявок по фильтру СТАТУС ЗАЯВКИ - ВСЕ")
    @Link(value = "MYCR-1036", url = "https://jira.astondevs.ru/browse/MYCR-1036")
//    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDefaultFilterStatus() {
        policyPage.clickTab(1);
        policyPage.clickStatusSelectedOption();
        Assertions.assertEquals(statusOptions.get(3), policyPage.getWebElementText(policyPage.getStatusSelectedOption()), "Фильтр не верен");
        Assertions.assertEquals(statusOptions, policyPage.getListText(policyPage.getFilterOptions()), "Выпадающий список не соответствует ожидаемому");
        //статус продукта
        List<String> actualStatuses = policyPage.getListText(policyPage.getStatuses());
        Assertions.assertTrue(actualStatuses.stream().anyMatch(p -> p.matches("Одобрено")), "Статус продукта ОДОБРЕНО не найден");
        Assertions.assertTrue(actualStatuses.stream().anyMatch(p -> p.matches("На расмотрении")), "Статус продукта НА РАСМОТРЕНИИ не найден");
        Assertions.assertTrue(actualStatuses.stream().anyMatch(p -> p.matches("Отклонено")), "Статус продукта ОТКЛОНЕНО не найден");
    }

    @TypeOfTest(POSITIVE)
    @Epic(value = "UI")
    @Feature(value = "USER SERVICE")
    @Story(value = "US-2.4")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка фильтра в поле ПРОДУКТ")
    @Link(value = "MYCR-1036", url = "https://jira.astondevs.ru/browse/MYCR-1036")
//    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    public void checkProductFilter(int index) {
        policyPage.clickTab(1);
        policyPage.selectProductOption(index);
        Assertions.assertEquals(productOptions.get(index), policyPage.getWebElementText(policyPage.getProductSelectedOption()), "Фильтр не верен");
        Assertions.assertTrue(policyPage.getListText(policyPage.getProductNames()).stream().allMatch(p -> p.matches(productNames.get(index))), "Имя продукта не найдено");
    }

    @TypeOfTest(POSITIVE)
    @Epic(value = "UI")
    @Feature(value = "USER SERVICE")
    @Story(value = "US-2.4")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка фильтра в поле СТАТУС ЗАЯВКИ")
    @Link(value = "MYCR-1036", url = "https://jira.astondevs.ru/browse/MYCR-1036")
//    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2})
    public void checkStatusFilter(int index) {
        policyPage.clickTab(1);
        policyPage.selectStatusOption(index);
        Assertions.assertEquals(statusOptions.get(index), policyPage.getWebElementText(policyPage.getStatusSelectedOption()), "Фильтр не верен");
        //статус продукта
        Assertions.assertTrue(policyPage.getListText(policyPage.getStatuses()).stream().allMatch(p -> p.matches(statusNames.get(index))), "Статус продукта не найден");
    }

    @TypeOfTest(POSITIVE)
    @Epic(value = "UI")
    @Feature(value = "USER SERVICE")
    @Story(value = "US-2.4")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка ВСЕ в полях ПРОДУКТ и СТАТУС ЗАЯВКИ")
    @Link(value = "MYCR-1036", url = "https://jira.astondevs.ru/browse/MYCR-1036")
//    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkVerifyAllOptionInFilter() {
        policyPage.clickTab(1);
        policyPage.selectProductOption(3);
        Assertions.assertEquals(productOptions.get(3), policyPage.getWebElementText(policyPage.getProductSelectedOption()), "Фильтр не верен");
        Assertions.assertTrue(actualProducts.stream().anyMatch(p -> p.matches("Квартира")), "Имя продукта КВАРТИРА не найдено");
        Assertions.assertTrue(actualProducts.stream().anyMatch(p -> p.matches("ДМС")), "Имя продукта ДМС не найдено");
        Assertions.assertTrue(actualProducts.stream().anyMatch(p -> p.matches("Путешествие")), "Имя продукта ПУТЕШЕСТВИЕ не найдено");
        policyPage.selectStatusOption(3);
        Assertions.assertEquals(statusOptions.get(3), policyPage.getWebElementText(policyPage.getStatusSelectedOption()), "Фильтр не верен");
        List<String> actualStatuses = policyPage.getListText(policyPage.getStatuses());
        Assertions.assertTrue(actualStatuses.stream().anyMatch(p -> p.matches("Одобрено")), "Статус продукта ОДОБРЕНО не найден");
        Assertions.assertTrue(actualStatuses.stream().anyMatch(p -> p.matches("На расмотрении")), "Статус продукта НА РАСМОТРЕНИИ не найден");
        Assertions.assertTrue(actualStatuses.stream().anyMatch(p -> p.matches("Отклонено")), "Статус продукта ОТКЛОНЕНО не найден");

    }

    @TypeOfTest(POSITIVE)
    @Epic(value = "UI")
    @Feature(value = "USER SERVICE")
    @Story(value = "US-2.4")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка комбинаций фильтров в полях ПРОДУКТ и СТАТУС ЗАЯВКИ")
    @Link(value = "MYCR-1036", url = "https://jira.astondevs.ru/browse/MYCR-1036")
//    @TmsLink(value = "C38794")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBothFilterWorkTogether() {
        policyPage.clickTab(1);
        policyPage.selectProductOption(0);
        policyPage.selectStatusOption(1);
        Assertions.assertTrue(policyPage.getListText(policyPage.getProductNames()).stream().allMatch(p -> p.matches(productNames.get(0))), "Имя продукта по индексу 0 не найдено");
        Assertions.assertTrue(policyPage.getListText(policyPage.getStatuses()).stream().allMatch(p -> p.matches(statusNames.get(1))), "Статус продукта по индексу 1 не найде");

        policyPage.selectProductOption(1);
        policyPage.selectStatusOption(0);
        Assertions.assertTrue(policyPage.getListText(policyPage.getProductNames()).stream().allMatch(p -> p.matches(productNames.get(1))), "Имя продукта по индексу 1 не найдено");
        Assertions.assertTrue(policyPage.getListText(policyPage.getStatuses()).stream().allMatch(p -> p.matches(statusNames.get(0))), "Статус продукта по индексу 0 не найден");

        policyPage.selectProductOption(2);
        policyPage.selectStatusOption(2);
        Assertions.assertTrue(policyPage.getListText(policyPage.getProductNames()).stream().allMatch(p -> p.matches(productNames.get(2))), "Имя продукта по индексу 2 не найдено");
        Assertions.assertTrue(policyPage.getListText(policyPage.getStatuses()).stream().allMatch(p -> p.matches(statusNames.get(2))), "Статус продукта по индексу 2 не найден");

        policyPage.selectProductOption(2);
        policyPage.selectStatusOption(3);
        Assertions.assertTrue(policyPage.getListText(policyPage.getProductNames()).stream().allMatch(p -> p.matches(productNames.get(2))), "Имя продукта по индексу 2 не найдено");
        Assertions.assertTrue(policyPage.getListText(policyPage.getStatuses()).stream().anyMatch(p -> p.matches("^(Одобрено|На расмотрении|Отклонено)$")), "Статус продукта по индексу 3 не найден");

        policyPage.selectProductOption(3);
        policyPage.selectStatusOption(1);
        Assertions.assertTrue(policyPage.getListText(policyPage.getProductNames()).stream().anyMatch(p -> p.matches("^(ДМС|Путешествия|Квартира)$")), "Имя продукта по индексу 3 не найдено");
        Assertions.assertTrue(policyPage.getListText(policyPage.getStatuses()).stream().allMatch(p -> p.matches(statusNames.get(1))), "Статус продукта по индексу 1 не найден");
    }
}
