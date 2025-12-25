package user_service.UsSr_3_4;

import api.db.Query;
import api.model.userservice.registration.AddInfoForUsers;
import base.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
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

import static dictionary.MyCareAnnotation.POSITIVE;
import static io.qameta.allure.Allure.step;

@DisplayName("Проверка добавления номера телефона юзеру")
public class CheckAdditionNumberPhoneForUserTests extends BaseTests {

    private Response responseStatus;
    private static List<String> types = List.of("WORK", "MOBILE", "HOME", "MAIN", "FAX");
    private static List<String> phones = List.of("(925) 658-16-88", "+7 925 6581699", "+7925 658 16 00", "+7 925658 16 00", "+7 (925)6581600");

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @TypeOfTest(POSITIVE)
    @Feature(value = "User SERVICE")
    @Story(value = "UsSr - 3.4 Добавление телефона физического лица из ЛК пользователя физического лица")
    @Owner(value = "Фигурина Наташа")
    @Description("Проверка добавления номера телефона юзеру")
    @DisplayName("Проверка добавления номера телефона юзеру")
    @Link(value = "MYCR-1044", url = "https://jira.astondevs.ru/browse/MYCR-1044")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest()
    @ValueSource(ints = {0, 1, 2, 3, 4})
    public void checkAddNumberPhoneForUserTest(int index) {
        String individualId = "b8a4de83-eb76-4021-aa9e-124dcebb7f8f";
        AddInfoForUsers post = new AddInfoForUsers();
        ///*реализация отложена до настройки конфигов*
//        var countOfNumberPhones = Query.getCountOfRecordInDB(individualId, phones.get(index));
        String expectResult = Query.simpleSelectQuery("phone", "public.phone", "individual_id", individualId);
        responseStatus = post.userAddNumber(types.get(index), phones.get(index));

        step("проверка на статус", () -> {
            Assertions.assertEquals(HttpStatus.SC_CREATED, responseStatus.getStatusCode(), "Статус код не соответвсвует ожидаемому");
        });
///*реализация отложена до настройки конфигов*
//        step("идем  в БД и проверям, что количество записей по individualId  увеличилось", () -> {
//            //Assertions.assertTrue(countBefore > countAfter, "количество записей phone не увеличилось");
//            Assertions.assertEquals(1, countOfNumberPhones, "номер телефона в БД не добавлен");
//        });
    }
}
