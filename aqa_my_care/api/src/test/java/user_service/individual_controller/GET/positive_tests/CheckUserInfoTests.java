package user_service.individual_controller.GET.positive_tests;

import api.model.Individual;
import api.model.userservice.registration.Get;
import api.model.userservice.registration.AddInfoForUsers;
import api.utils.UserCreationJSON;
import base.BaseTests;
import com.google.gson.Gson;
import constants.models.GsonUser;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;


@DisplayName("Проверка на соответствие полей body при Get запросе")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CheckUserInfoTests extends BaseTests {

    private String getAnswer;
    Individual newUser;

    @BeforeAll
    public void createNewUser() {
        Response registrationStatus;
        newUser = new Individual.Create()
                .setIndividualId("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .setFirstName("Вадим")
                .setLastName("Андреев")
                .setMiddleName("Андреевич")
                .setNumber("1234567891")
                .setGender("MALE")
                .setEmail("Babajopa@mail.ru")
                .setSeries("1234567899")
                .setIssuedBy("Sevastopol")
                .build();
        new AddInfoForUsers().userRegistration(UserCreationJSON.invoke(newUser));
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Проверка на соответствие полей body при Get запросе")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void validRegistrationTest() {
        getAnswer = new Get().getUserInformation(newUser.getIndividualId());
        Gson gson = new Gson();
        GsonUser user = gson.fromJson(getAnswer, GsonUser.class);
        Assertions.assertEquals(newUser.getFirstName(), user.getFirstName(),"FirstName не соответствует ожидаемому");
        Assertions.assertEquals(newUser.getLastName(), user.getLastName(), "LastName не соответствует ожидаемому");
        Assertions.assertEquals(newUser.getGender(), user.getGender(),"Gender не соответствует ожидаемому");
    }
}