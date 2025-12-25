package epics.epic_7.US_7_7_1;

import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import core.BaseTests;
import enums.SectionForInsuranceFlatPage;
import io.qameta.allure.Description;
import io.qameta.allure.Link;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.InsuranceFlatPage;
import java.util.List;
import static dictionary.MyCareAnnotation.POSITIVE;
import static io.qameta.allure.Allure.step;

@Tag(AnnotationForTag.UI)
@TypeOfTest(POSITIVE)
@Epic(AnnotationForEpic.EPIC_7)
@Feature(value = "Просмотр FAQ")
@Story(value = "US-7.7.1 Просмотр FAQ")
@Owner(value = "Фигурина Наташа")
@Link(value = "MYCR-1460", url = "https://jira.astondevs.ru/browse/MYCR-1460")
@DisplayName(value = "Проверка карусели на стартовой странице страхования квартиры")
public class CheckFlatTests extends BaseTests {

    static InsuranceFlatPage insuranceFlatPage = new InsuranceFlatPage();

    @Description("Проверка аккордиона FAQ при нажатии на текст")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    public void checkQuestionTest(int index) {
        insuranceFlatPage.clickCarouselPositions(2);
        insuranceFlatPage.clickQuestion(index);
        List<String> listFaq = List.of("Квартира используется как офис и сдается в аренду. Можно ли ее застраховать?", "Что такое страховая сумма? Разве полис не покроет всю стоимость ремонта?", "Можно ли застраховать квартиру с незарегистрированной перепланировкой?",
                "Что делать при наступлении страхового случая?");

        step("Проверка на соответствие текстов вопросов и ответов и на видимость текста ответа после закрытия вопроса", () -> {
            Assertions.assertEquals(insuranceFlatPage.getQuestionText().get(index), listFaq.get(index), "Вопросы не соответствуют ожидаемым");
            List<String> contents = insuranceFlatPage.getContentSection();
            Assertions.assertEquals(contents.get(0), SectionForInsuranceFlatPage.values()[index].getContent(), "Содержания ответов не соответствуют ожидаемым");
            insuranceFlatPage.clickQuestion(index);
            Assertions.assertTrue(insuranceFlatPage.isContentNotPresent(), "Содержание ответа не отображается");
        });
    }

    @Description("Проверка соответствия текста в блоке ИНФОРМАЦИЯ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkInfoTest() {
        insuranceFlatPage.clickCarouselPositions(0);

        step("Проверка на соответствие текста в рубрике ИНФОРМАЦИЯ", () -> {
            Assertions.assertEquals(insuranceFlatPage.getContentInfo(), SectionForInsuranceFlatPage.ABOUT_INFO.getContent(), "Текст рубрики ИНФОРМАЦИЯ не соответствует ожидаемому");
        });
    }

    @Description("Проверка соответствия текста в блоке УСЛОВИЯ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkConditionTest() {
        insuranceFlatPage.clickCarouselPositions(1);

        step("Проверка на соответствие текста в рубрике УСЛОВИЯ", () -> {
            Assertions.assertEquals(insuranceFlatPage.getContentCondition().toString(), SectionForInsuranceFlatPage.ABOUT_CONDITION.getContent(), "Текст рубрики УСЛОВИЯ не соответствует ожидаемому");
        });
    }
}