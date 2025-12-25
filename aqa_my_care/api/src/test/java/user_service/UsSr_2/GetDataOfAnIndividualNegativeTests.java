package user_service.UsSr_2;
import dictionary.AnnotationForEpic;
import dictionary.AnnotationForTag;
import dictionary.TypeOfTest;
import http.client.UserService.GetDataOfAnIndividual;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static dictionary.MyCareAnnotation.NEGATIVE;

@Tag(AnnotationForTag.API)
@Epic(AnnotationForEpic.EPIC_2)
@TypeOfTest(NEGATIVE)
@Feature(value = "User Service")
@DisplayName("UsSr - 2 Получение данных физического лица(негативные тесты)")
@Owner("Бабкин Андрей")
@TmsLink(value = "https://jira.astondevs.ru/browse/MYCR-3159")
@Severity(SeverityLevel.NORMAL)

public class GetDataOfAnIndividualNegativeTests {

    @Test
    @DisplayName("Получение данных физического лица с невалидным userId")
    public void getDataOfAnIndividualInvalidUserIdCheck() {
        new GetDataOfAnIndividual().getDataOfAnIndividualInvalidId().negativeCheckInvalidUserId();
    }
}
