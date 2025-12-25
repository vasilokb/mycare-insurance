package user_service.UsSr_8;

import api.model.userservice.PassportData;
import api.model.userservice.PassportUpdate;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.UserService.UserServiceApi;
import io.qameta.allure.*;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import static dictionary.MyCareAnnotation.NEGATIVE;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_8)
@TypeOfTest(NEGATIVE)
@Feature(value = "User Service")
@DisplayName("UsSr - 8 Изменение паспортных/личных данных физического лица")
@Owner("Кононович Александр")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3663")
@Severity(SeverityLevel.NORMAL)

public class UpdateUserPassportNegativeTests {

    @Test
    @DisplayName("Изменение паспортных данных физического лица с невалидным userId")
    public void patchPassportData404Test() {
        PassportData data = new PassportData(
                "aaaa",
                "12345678",
                LocalDate.now().format(DateTimeFormatter.ISO_DATE),
                LocalDate.now().minusDays(1).format(DateTimeFormatter.ISO_DATE),
                "departmentPatch");
        var response = new UserServiceApi().patchUserPassportData( new PassportUpdate(UUID.randomUUID(), data));
        assertEquals(HttpStatus.SC_NOT_FOUND, response.statusCode());
        assertEquals("Не найден пользователь", response.jsonPath().getString("message"));
        assertEquals(String.valueOf(HttpStatus.SC_NOT_FOUND), response.jsonPath().getString("status"));
    }
}