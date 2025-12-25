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

@DisplayName("Добавление документа-основания для юр.лиц.Позитивные тесты")
public class AddCompanyFoundationDocumentPositiveTests extends BaseTests {

    public ValidatableResponse addCompanyDoc;

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void addCompanyFoundationDocValidTest() {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentAllInputs())
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").toString(), addCompanyDoc.toString());
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные: позиция - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"Слесарь", "Cлесарь23", "Слесарь-каменщик", "Слесарь чистельщик"})
    public void addCompanyFoundationDocInvalidPositionTest(String job) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidPosition(job))
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").get("position").toString(), job);
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные: тип документа - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ValueSource(strings = {"устав", "доверенность"})
    @ParameterizedTest
    public void addCompanyFoundationDocInvalidTypeTest(String document) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidType(document))
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").get("type").toString(), document);
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные: дата начала - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidStartDate")
    public void addCompanyFoundationDocInvalidStartDateTest(String dateStart) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentStartDate(dateStart))
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").get("start_date").toString(), dateStart);
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные: дата окончания - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @MethodSource("utils.DataGenerator#getValidEndDate")
    public void addCompanyFoundationDocValidExpirationDateTest(String dateEnd) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidExpirationDate(dateEnd))
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").get("expiration_date").toString(), dateEnd);
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные: дата окончания не раньше даты начала - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void addCompanyFoundationDocInvalidExpirationDateBeforeStartDateTest() {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentStartDateExpirationDate(LocalDate.now().toString(), LocalDate.now().plusDays(1).toString()))
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").get("expiration_date").toString(), LocalDate.now().minusDays(1).toString());
    }

    @Tag(AnnotationForTag.API)
    @Epic(AnnotationForEpic.EPIC_2)
    @Feature(value = "USER SERVICE")
    @DisplayName("При отправке данных документа-основания: валидные данные: номер - документ добавляется")
    @Owner("Болотникова Елена")
    @Severity(SeverityLevel.NORMAL)
    @ParameterizedTest
    @ValueSource(strings = {"1", "12341234123412341234123412341234123412341234123412", "абвгабвгабвгабвгабвгабвгабвгабвгабвгабвгабвгабвгаб", "1 1", "1-1"})
    public void addCompanyFoundationDocInvalidNumberTest(String numberDocument) {
        addCompanyDoc = AddAuthorityDocumentSpec.postAddAuthorityDocument(AuthorityDocumentCreationJson.createAuthorityDocumentInvalidNumber(numberDocument))
                .then()
                .statusCode(200)
                .body("title", containsString("Данные документа-основания успешно добавлены"))
                .body(matchesJsonSchemaInClasspath("FoundationDocumentPosted.json"));
        Assertions.assertEquals(Query.getAuthorityDocByIndividualId("e56b8b84-09b5-4ab4-9632-b6fca3f6cba5").get("number").toString(), numberDocument);
    }
}
