package user_service.authority_controller.POST.positive_tests;

import api.db.Query;
import api.specification.AddAuthorityDocumentSpec;
import api.utils.AuthorityDocumentCreationJson;
import base.BaseTests;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.LocalDate;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;

@DisplayName("Добавление документа-основания для юр.лиц.Негативные тесты")
public class AddCompanyFoundationDocumentNegativeTests extends BaseTests {

    public ValidatableResponse addCompanyDoc;

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: individualId - документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInValidIndividualId")
    public void addCompanyFoundationDocInvalidIndividualIdTest(String individualId) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidIndividualId(individualId))
            .then()
            .statusCode(400)
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"));
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "individualId - документ не добавляется");
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: позиция- документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"", "Слесарьслесарьслесарьслесарьслесарьслесарьслесарьсл", "1223", "@##$"})
    public void addCompanyFoundationDocInvalidPositionTest(String invalidJob) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidPosition(invalidJob))
            .then()
            .statusCode(400)
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"));
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "документ не добавляется");
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: тип документа - документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ValueSource(strings = {"", "Не устав", "Не доверенность"})
    @ParameterizedTest
    public void addCompanyFoundationDocInvalidTypeTest(String invalidTypeDocument) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidType(invalidTypeDocument))
            .then()
            .statusCode(400)
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"));
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "тип документа - документ не добавляется");
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: дата начала - документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInValidStartDate")
    public void addCompanyFoundationDocInvalidStartDateTest(String invalidDateStart) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentStartDate(invalidDateStart))
            .then()
            .statusCode(400)
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"));
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "дата начала - документ не добавляется");
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: дата окончания - документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getInValidEndDate")
    public void addCompanyFoundationDocInvalidExpirationDateTest(String invalidDateEnd) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidExpirationDate(invalidDateEnd))
            .then()
            .statusCode(400)
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"));
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "дата окончания - документ не добавляется");
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: дата окончания  раньше даты начала - документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void addCompanyFoundationDocInvalidExpirationDateBeforeStartDateTest() {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentStartDateExpirationDate(LocalDate.now().minusDays(2).toString(), LocalDate.now().minusDays(1).toString()))
            .then()
            .statusCode(400)
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"));
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "дата окончания  раньше даты начала - документ не добавляется");
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: невалидные данные: номер - документ не добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"", "123412341234123412341234123412341234123412341234123", "абвгабвгабвгабвгабвгабвгабвгабвгабвгабвгабвгабвгабв", "@##$"})
    public void addCompanyFoundationDocInvalidNumberTest(String invalidNumberDocument) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidNumber(invalidNumberDocument))
            .then()
            .body("title", containsString("Некорректные параметры"))
            .body(matchesJsonSchemaInClasspath("FoundationDocumentNotPosted.json"))
            .statusCode(405);
        Assertions.assertNull(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), "номер - документ не добавляется");
    }
}
