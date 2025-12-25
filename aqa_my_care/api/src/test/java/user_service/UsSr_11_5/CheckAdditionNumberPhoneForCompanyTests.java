package user_service.UsSr_11_5;

import api.db.queries.UserServiceQueries;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import api.model.userservice.AddPhoneForCompanyRequest;
import api.model.userservice.registration.AddInfoForUsers;
import base.BaseTests;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Story;
import io.qameta.allure.Description;
import io.qameta.allure.Link;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.UUID;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static dictionary.MyCareAnnotation.POSITIVE;
import static io.qameta.allure.Allure.step;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_2)
@Severity(SeverityLevel.NORMAL)
@Feature(value = "User SERVICE")
@Story(value = "UsSr - 11.5 Добавить телефон юридического лица")
@Owner(value = "Фигурина Наташа")
@Link(value = "MYCR-1463", url = "https://jira.astondevs.ru/browse/MYCR-1463")
@DisplayName("Проверка добавления номера телефона юр.лицу")
public class CheckAdditionNumberPhoneForCompanyTests extends BaseTests {

    private static AddPhoneForCompanyRequest addPhoneForCompanyRequest = new AddPhoneForCompanyRequest();
    private String individualId = "b8a4de83-eb76-4021-aa9e-124dcebb7f8f";
    private static List<String> types = List.of("WORK", "MOBILE", "HOME", "MAIN", "FAX", "PERSON");
    private static List<String> phones = List.of("(925) 758-16-88", "+7 925 7581699", "+7925 758 16 00", "+7 925758 16 00", "+7 (925)7581600", "7 (925)7581600");
    private static List<String> invalidTypes = List.of("WORKS", "MOBILES", "HOMES", "main", "FAXa", "individual");
    private static List<String> invalidPhones = List.of("(123) 758-16-8k", "-7 123 7581699", "+7123 123 16 O0", "+1O00000 925758 16 00", "+7 (925)758160!", "+7(925)758*16*00");

    @TypeOfTest(POSITIVE)
    @Description("Проверка добавления валидного номера телефона юридическому лицу")
    @ParameterizedTest()
    @ValueSource(ints = {0, 1, 2, 3, 4, 5})
    public void checkAddNumberPhoneForUserTest(int index) {
        addPhoneForCompanyRequest.setType(types.get(index));
        addPhoneForCompanyRequest.setPhone(phones.get(index));

        // Получение списка заявок через API
        Response response = new AddInfoForUsers().companyAddNumber(addPhoneForCompanyRequest);

        // Получаем список номеров телефонов из JSON тела ответа
        List<String> phoneNumbers = response.jsonPath().getList("phoneNumbers");
        // Определяем количество номеров телефонов
        var numberOfPhones = phoneNumbers.size();

        // Получение списка заявок напрямую из БД
        var count = UserServiceQueries.getUserServiceCount(UUID.fromString(individualId));

        step("Проверка на статус 200", () -> {
            Assertions.assertEquals(HttpStatus.SC_OK, response.getStatusCode(), "Статус код не соответвсвует ожидаемому");
        });

        step("Проверка на количество записей в БД", () -> {
            Assertions.assertEquals(count, numberOfPhones, "Количество записей соответсвует ожидаемому");
        });
    }

    @TypeOfTest(NEGATIVE)
    @Description("Проверка добавления невалидного номера телефона юридическому лицу")
    @ParameterizedTest()
    @ValueSource(ints = {0, 1, 2, 3, 4, 5})
    public void checkAddInvalidNumberPhoneForUserTest(int index) {
        addPhoneForCompanyRequest.setType(invalidTypes.get(index));
        addPhoneForCompanyRequest.setPhone(phones.get(index));

        Response responseStatus = new AddInfoForUsers().companyAddNumber(addPhoneForCompanyRequest);

        step("Проверка на статус 400", () -> {
            Assertions.assertEquals(HttpStatus.SC_BAD_REQUEST, responseStatus.getStatusCode(), "Статус код не соответвсвует ожидаемому");
        });
    }
}