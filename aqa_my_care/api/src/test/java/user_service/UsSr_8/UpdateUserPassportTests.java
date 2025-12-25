package user_service.UsSr_8;

import api.db.queries.UserServiceQueries;
import api.model.userservice.PassportData;
import api.model.userservice.PassportUpdate;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.UserService.UserServiceApi;
import io.qameta.allure.*;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.*;
import user_service.UsSr_26.Registration;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static dictionary.MyCareAnnotation.POSITIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_8)
@TypeOfTest(POSITIVE)
@Feature(value = "User Service")
@DisplayName("UsSr - 8 Изменение паспортных/личных данных физического лица")
@Owner("Кононович Александр")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3661")
@Severity(SeverityLevel.NORMAL)

public class UpdateUserPassportTests {
    UUID userId;
    @BeforeEach
    public void prepareData() {
        userId = UUID.fromString(Registration.successfulRegistration().jsonPath().getString("userId"));
        UserServiceQueries.createPassportData(
                new PassportUpdate(
                    userId,
                    new PassportData(
                        "BMW",
                        "87654321",
                        LocalDate.now().format(DateTimeFormatter.ISO_DATE),
                        LocalDate.now().format(DateTimeFormatter.ISO_DATE),
                        "department"
                    )
                )
        );
    }

    @AfterEach
    public void cleanUp() {
        new UserServiceApi().deleteUser(userId);
    }

    @Test
    @DisplayName("Изменение паспортных данных физического лица")
    public void patchPassportDataTest() {
        PassportData data = new PassportData(
                "aaaa",
                "12345678",
                LocalDate.now().format(DateTimeFormatter.ISO_DATE),
                LocalDate.now().minusDays(1).format(DateTimeFormatter.ISO_DATE),
                "departmentPatch");
        var response = new UserServiceApi().patchUserPassportData( new PassportUpdate(userId, data));
        assertEquals(HttpStatus.SC_OK, response.statusCode());
        assertEquals(userId.toString(), response.jsonPath().getString("id"));
        assertEquals(data.getSeries(), response.jsonPath().getString("series"));
        assertEquals(data.getNumber(),response.jsonPath().getString("number"));
        assertEquals(data.getValidityDate(), response.jsonPath().getString("validityDate"));
        assertEquals(data.getIssueDate(), response.jsonPath().getString("issueDate"));
        assertEquals(data.getDepartment(), response.jsonPath().getString("department"));
    }
}
