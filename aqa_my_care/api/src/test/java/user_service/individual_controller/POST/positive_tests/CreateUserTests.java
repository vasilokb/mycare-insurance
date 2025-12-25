package user_service.individual_controller.POST.positive_tests;

import api.db.Query;
import api.model.Individual;
import api.model.userservice.registration.AddInfoForUsers;
import api.utils.UserCreationJSON;
import base.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CreateUserTests extends BaseTests {

    private Response registrationStatus;

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @Owner(value = "Миргалеев Денис")
    @DisplayName("Регистрация с валидными данными")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void validRegistrationTest() {
        Individual newUser = new Individual.Create()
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
        registrationStatus = new AddInfoForUsers().userRegistration(UserCreationJSON.invoke(newUser));

        String forCheck = Query.simpleSelectQuery("first_name", "individual", "individual_id", newUser.getIndividualId());
        Assertions.assertEquals(newUser.getFirstName(), forCheck, "first_name не соответсвует ожидаемому");
        Assertions.assertEquals(HttpStatus.SC_CREATED, registrationStatus.getStatusCode(), "Статус-код не соответсвует ожидаемому");
    }

}